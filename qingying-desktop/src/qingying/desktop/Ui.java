package qingying.desktop;

import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** 界面缩放：按系统缩放比例放大字体与间距，避免高分屏（HiDPI）上文字过小。 */
final class Ui {

    static final double MIN = 1.0;
    static final double MAX = 2.5;

    private static final Pattern NUMBER = Pattern.compile("(\\d+(?:\\.\\d+)?)");

    private static double scale = compute();

    private Ui() { }

    static double scale() {
        return scale;
    }

    /** 用户改了缩放比例后重新计算，调用方负责重建窗口。 */
    static void refresh() {
        scale = compute();
    }

    static int px(int value) {
        return Math.max(1, (int) Math.round(value * scale));
    }

    /** 自动检测：手动设置 > 启动参数 > 桌面环境缩放 > 屏幕 DPI。 */
    private static double compute() {
        double manual = Store.get().uiScale();
        if (manual > 0) return clamp(manual);

        String property = System.getProperty("qingying.scale", "");
        if (!property.isEmpty()) {
            try {
                return clamp(Double.parseDouble(property));
            } catch (NumberFormatException ignored) {
            }
        }

        // JVM 自己已经按 -Dsun.java2d.uiScale 放大时不再重复放大
        String jvm = System.getProperty("sun.java2d.uiScale", "");
        if (!jvm.isEmpty() && !"1".equals(jvm) && !"1.0".equals(jvm)) {
            try {
                if (Double.parseDouble(jvm) > 1.01) return 1.0;
            } catch (NumberFormatException ignored) {
            }
        }

        double detected = Math.max(gdkScale(), screenScale());
        // 屏幕 DPI 已能说明缩放时不再调用外部命令，避免拖慢启动
        if (detected < 1.25) detected = Math.max(detected, gnomeScale());
        if (detected < 1.25) detected = Math.max(detected, kdeScale());
        return clamp(round(detected));
    }

    private static double gdkScale() {
        String value = System.getenv("GDK_SCALE");
        if (value == null || value.isEmpty()) return 1.0;
        return lastNumber(value, 1.0);
    }

    private static double gnomeScale() {
        String tool = commandExists("gsettings") ? "gsettings" : null;
        if (tool == null) return 1.0;
        double text = lastNumber(run("gsettings", "get", "org.gnome.desktop.interface",
                "text-scaling-factor"), 1.0);
        double factor = lastNumber(run("gsettings", "get", "org.gnome.desktop.interface",
                "scaling-factor"), 1.0);
        return Math.max(text, factor);
    }

    private static double kdeScale() {
        String tool = commandExists("kreadconfig6") ? "kreadconfig6"
                : commandExists("kreadconfig5") ? "kreadconfig5" : null;
        if (tool == null) return 1.0;
        return lastNumber(run(tool, "--file", "kdeglobals", "--group", "KScreen",
                "--key", "ScaleFactor"), 1.0);
    }

    /** X11 上 Xft.dpi 反映真实缩放（例如 192 = 200%）；100 左右是常见默认值，不算缩放。 */
    private static double screenScale() {
        if (GraphicsEnvironment.isHeadless()) return 1.0;
        try {
            int dpi = Toolkit.getDefaultToolkit().getScreenResolution();
            if (dpi < 120) return 1.0;
            return dpi / 96.0;
        } catch (Throwable ignored) {
            return 1.0;
        }
    }

    private static boolean commandExists(String name) {
        String path = System.getenv("PATH");
        if (path == null) return false;
        for (String dir : path.split(":")) {
            if (dir.isEmpty()) continue;
            if (new java.io.File(dir, name).canExecute()) return true;
        }
        return false;
    }

    private static String run(String... command) {
        Process process = null;
        try {
            process = new ProcessBuilder(command).redirectErrorStream(true).start();
            InputStream in = process.getInputStream();
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] chunk = new byte[256];
            long deadline = System.currentTimeMillis() + 600;
            int count;
            while ((count = in.read(chunk)) > 0) {
                buffer.write(chunk, 0, count);
                if (System.currentTimeMillis() > deadline) break;
            }
            process.waitFor(300, TimeUnit.MILLISECONDS);
            return new String(buffer.toByteArray(), "UTF-8").trim();
        } catch (Exception e) {
            return "";
        } finally {
            if (process != null) process.destroy();
        }
    }

    private static double lastNumber(String raw, double fallback) {
        if (raw == null || raw.isEmpty()) return fallback;
        Matcher matcher = NUMBER.matcher(raw);
        String last = null;
        while (matcher.find()) last = matcher.group(1);
        if (last == null) return fallback;
        try {
            return Double.parseDouble(last);
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private static double round(double value) {
        return Math.round(value * 20.0) / 20.0;
    }

    private static double clamp(double value) {
        if (value < MIN) return MIN;
        if (value > MAX) return MAX;
        return value;
    }
}
