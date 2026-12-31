package qingying.desktop;

import javax.imageio.ImageIO;
import javax.swing.SwingUtilities;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.image.BufferedImage;
import java.io.File;
import java.lang.reflect.Method;

/** 仅用于无显示器环境的冒烟测试：启动窗口、截图、进入文件夹再截图，然后退出。 */
public final class Capture {

    public static void main(String[] args) throws Exception {
        Theme.install();
        Library.get().refresh();
        final MainWindow[] holder = new MainWindow[1];
        SwingUtilities.invokeAndWait(() -> {
            holder[0] = new MainWindow();
            holder[0].setSize(Ui.px(1000), Ui.px(720));
            holder[0].setVisible(true);
        });
        Thread.sleep(2200);
        shoot(holder[0], args[0]);
        System.out.println("HOME_OK");

        final String target = pickFolder();
        if (target != null) {
            final Method showFolder = MainWindow.class.getDeclaredMethod("showFolder", String.class);
            showFolder.setAccessible(true);
            SwingUtilities.invokeAndWait(() -> {
                try {
                    showFolder.invoke(holder[0], target);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            Thread.sleep(2200);
            shoot(holder[0], args[1]);
            System.out.println("DETAIL_OK " + target);
        }

        SwingUtilities.invokeAndWait(holder[0]::dispose);
        System.exit(0);
    }

    private static String pickFolder() {
        for (Library.Folder folder : Library.get().topFolders()) {
            if (Store.HISTORY.equals(folder.id) || Store.FAVORITES.equals(folder.id)) continue;
            if (folder.count > 0) return folder.id;
        }
        return null;
    }

    private static void shoot(MainWindow window, String path) throws Exception {
        Robot robot = new Robot();
        Rectangle bounds = window.getBounds();
        BufferedImage shot = robot.createScreenCapture(bounds);
        ImageIO.write(shot, "png", new File(path));
        System.out.println("SHOT " + path + " " + shot.getWidth() + "x" + shot.getHeight());
    }
}
