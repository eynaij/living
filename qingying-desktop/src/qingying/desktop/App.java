package qingying.desktop;

import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/** 轻影桌面版入口（Ubuntu / Linux）。 */
public final class App {

    public static void main(String[] args) {
        // 未捕获异常写到日志，方便排查问题（终端里看不到时也有记录）
        Thread.setDefaultUncaughtExceptionHandler((thread, error) -> {
            try {
                Path log = Paths.get(System.getProperty("user.home", "."),
                        ".cache", "qingying", "error.log");
                Files.createDirectories(log.getParent());
                try (Writer writer = Files.newBufferedWriter(log, StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                    writer.write("[" + new java.util.Date() + "] " + thread.getName() + ": " + error + "\n");
                    for (StackTraceElement element : error.getStackTrace()) {
                        writer.write("    at " + element + "\n");
                    }
                }
            } catch (Exception ignored) {
            }
        });
        MainWindow.start();
    }
}
