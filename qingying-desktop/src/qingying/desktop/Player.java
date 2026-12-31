package qingying.desktop;

import java.awt.Desktop;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** 调用系统默认播放器打开视频，并记录播放历史。 */
final class Player {

    private Player() { }

    static boolean open(Path file) {
        if (file == null || !java.nio.file.Files.isRegularFile(file)) return false;
        boolean opened = openWithDesktop(file);
        if (!opened) opened = openWithCommand(file);
        if (opened) Store.get().recordPlay(file.toString());
        return opened;
    }

    private static boolean openWithDesktop(Path file) {
        try {
            if (!Desktop.isDesktopSupported()) return false;
            Desktop desktop = Desktop.getDesktop();
            if (!desktop.isSupported(Desktop.Action.OPEN)) return false;
            desktop.open(file.toFile());
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean openWithCommand(Path file) {
        List<String[]> commands = new ArrayList<>();
        commands.add(new String[]{"xdg-open", file.toString()});
        commands.add(new String[]{"gio", "open", file.toString()});
        commands.add(new String[]{"mpv", "--force-window=yes", file.toString()});
        commands.add(new String[]{"vlc", file.toString()});
        commands.add(new String[]{"totem", file.toString()});
        commands.add(new String[]{"celluloid", file.toString()});
        for (String[] command : commands) {
            try {
                new ProcessBuilder(command).redirectErrorStream(true).start();
                return true;
            } catch (Exception ignored) {
            }
        }
        return false;
    }

    /** 在文件管理器中显示该文件。 */
    static void reveal(Path file) {
        try {
            if (Desktop.isDesktopSupported()
                    && Desktop.getDesktop().isSupported(Desktop.Action.OPEN)) {
                Desktop.getDesktop().open(file.getParent().toFile());
                return;
            }
        } catch (Exception ignored) {
        }
        try {
            new ProcessBuilder("xdg-open", file.getParent().toString()).start();
        } catch (Exception ignored) {
        }
    }

    static File file(Path path) {
        return path.toFile();
    }
}
