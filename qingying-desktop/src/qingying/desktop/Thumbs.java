package qingying.desktop;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

/** 用系统 ffmpeg / ffprobe 生成缩略图与读取时长，结果缓存在 ~/.cache/qingying。 */
final class Thumbs {

    private static final ExecutorService POOL = Executors.newFixedThreadPool(3, runnable -> {
        Thread thread = new Thread(runnable, "qingying-thumb");
        thread.setDaemon(true);
        return thread;
    });

    private static final Map<String, ImageIcon> MEMORY = new ConcurrentHashMap<>();
    private static final java.util.Set<String> PENDING = ConcurrentHashMap.newKeySet();
    private static final Properties DURATIONS = new Properties();
    private static final Path CACHE_DIR;
    private static final Path DURATION_FILE;

    private static Boolean ffmpegAvailable;

    static {
        String home = System.getProperty("user.home", ".");
        CACHE_DIR = Paths.get(home, ".cache", "qingying", "thumbs");
        DURATION_FILE = Paths.get(home, ".cache", "qingying", "durations.properties");
        try {
            Files.createDirectories(CACHE_DIR);
            if (Files.exists(DURATION_FILE)) {
                try (InputStream in = Files.newInputStream(DURATION_FILE)) {
                    DURATIONS.load(in);
                }
            }
        } catch (IOException ignored) {
        }
    }

    private Thumbs() { }

    static boolean available() {
        if (ffmpegAvailable == null) {
            ffmpegAvailable = commandExists("ffmpeg") && commandExists("ffprobe");
        }
        return ffmpegAvailable;
    }

    private static boolean commandExists(String command) {
        try {
            Process process = new ProcessBuilder("sh", "-c", "command -v " + command).start();
            return process.waitFor() == 0;
        } catch (Exception e) {
            return false;
        }
    }

    /** 缓存里有就立即返回，否则返回 null 并在后台生成后回调（EDT 上执行）。 */
    static ImageIcon cached(String videoPath, int width) {
        return MEMORY.get(videoPath + "@" + width);
    }

    static void loadAsync(String videoPath, int width, Consumer<ImageIcon> callback) {
        String key = videoPath + "@" + width;
        ImageIcon ready = MEMORY.get(key);
        if (ready != null) {
            callback.accept(ready);
            return;
        }
        if (!available()) return;
        if (!PENDING.add(key)) return;
        POOL.execute(() -> {
            ImageIcon icon = build(videoPath, width);
            PENDING.remove(key);
            if (icon == null) return;
            MEMORY.put(key, icon);
            javax.swing.SwingUtilities.invokeLater(() -> callback.accept(icon));
        });
    }

    private static ImageIcon build(String videoPath, int width) {
        Path cache = CACHE_DIR.resolve(hash(videoPath) + "_" + width + ".jpg");
        try {
            if (!Files.exists(cache) || Files.size(cache) == 0) {
                ProcessBuilder builder = new ProcessBuilder("ffmpeg", "-y", "-loglevel", "error",
                        "-ss", "1", "-i", videoPath, "-frames:v", "1",
                        "-vf", "scale=" + width + ":-2", "-q:v", "5", cache.toString());
                builder.redirectErrorStream(true);
                Process process = builder.start();
                if (!process.waitFor(12, java.util.concurrent.TimeUnit.SECONDS)) {
                    process.destroyForcibly();
                    return null;
                }
                if (!Files.exists(cache) || Files.size(cache) == 0) {
                    // 视频不足 1 秒时从头截一帧
                    new ProcessBuilder("ffmpeg", "-y", "-loglevel", "error", "-i", videoPath,
                            "-frames:v", "1", "-vf", "scale=" + width + ":-2", "-q:v", "5",
                            cache.toString()).start().waitFor();
                }
            }
            if (Files.exists(cache) && Files.size(cache) > 0) {
                BufferedImage image = ImageIO.read(cache.toFile());
                if (image != null) return new ImageIcon(image);
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    /** 视频时长文本，例如 12:34 或 1:02:33；读不到返回空串。 */
    static String duration(String videoPath) {
        String cached = DURATIONS.getProperty(videoPath);
        if (cached != null) return cached;
        if (!available()) return "";
        try {
            Process process = new ProcessBuilder("ffprobe", "-v", "error",
                    "-show_entries", "format=duration", "-of", "csv=p=0", videoPath).start();
            // 逐块读取输出，兼容 Java 8 运行时
            java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
            InputStream stream = process.getInputStream();
            byte[] chunk = new byte[4096];
            int count;
            while ((count = stream.read(chunk)) > 0) {
                buffer.write(chunk, 0, count);
            }
            String text = new String(buffer.toByteArray(), StandardCharsets.UTF_8).trim();
            process.waitFor();
            int dot = text.indexOf('.');
            double seconds = Double.parseDouble(dot > 0 ? text.substring(0, dot) : text);
            String formatted = format((long) seconds);
            DURATIONS.setProperty(videoPath, formatted);
            persist();
            return formatted;
        } catch (Exception e) {
            return "";
        }
    }

    static String cachedDuration(String videoPath) {
        return DURATIONS.getProperty(videoPath, "");
    }

    /** 时长也是异步读取，避免列表滚动时每条都卡在 ffprobe 上。 */
    static void durationAsync(String videoPath, Consumer<String> callback) {
        String cached = DURATIONS.getProperty(videoPath);
        if (cached != null) {
            callback.accept(cached);
            return;
        }
        if (!available()) return;
        String key = "dur:" + videoPath;
        if (!PENDING.add(key)) return;
        POOL.execute(() -> {
            String value = duration(videoPath);
            PENDING.remove(key);
            if (value != null && !value.isEmpty()) {
                javax.swing.SwingUtilities.invokeLater(() -> callback.accept(value));
            }
        });
    }

    static String format(long seconds) {
        long hours = seconds / 3600;
        long minutes = (seconds % 3600) / 60;
        long secs = seconds % 60;
        return hours > 0
                ? String.format("%d:%02d:%02d", hours, minutes, secs)
                : String.format("%d:%02d", minutes, secs);
    }

    static String size(long bytes) {
        if (bytes <= 0) return "";
        String[] units = {"B", "KB", "MB", "GB", "TB"};
        int index = 0;
        double value = bytes;
        while (value >= 1024 && index < units.length - 1) {
            value /= 1024;
            index++;
        }
        return (value >= 100 || index == 0)
                ? String.format("%.0f %s", value, units[index])
                : String.format("%.1f %s", value, units[index]);
    }

    private static synchronized void persist() {
        try (OutputStream out = Files.newOutputStream(DURATION_FILE)) {
            DURATIONS.store(out, "qingying durations");
        } catch (IOException ignored) {
        }
    }

    private static String hash(String text) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            byte[] bytes = digest.digest(text.getBytes(StandardCharsets.UTF_8));
            StringBuilder builder = new StringBuilder();
            for (byte b : bytes) builder.append(String.format("%02x", b));
            return builder.substring(0, 20);
        } catch (Exception e) {
            return Integer.toHexString(text.hashCode());
        }
    }
}
