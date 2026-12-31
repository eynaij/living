package qingying.desktop;

import javax.imageio.ImageIO;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;

/** 生成应用图标 PNG（打包 .deb 时使用）。 */
public final class BuildIcon {

    public static void main(String[] args) throws Exception {
        int size = 256;
        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setPaint(new GradientPaint(0, 0, new Color(0x2DD4BF), size, size, new Color(0x0D9488)));
        g2.fillRoundRect(0, 0, size, size, 60, 60);

        g2.setColor(new Color(255, 255, 255, 40));
        g2.setStroke(new BasicStroke(3f));
        g2.drawRoundRect(6, 6, size - 13, size - 13, 54, 54);

        g2.setColor(Color.WHITE);
        Polygon triangle = new Polygon(
                new int[]{size * 38 / 100, size * 38 / 100, size * 74 / 100},
                new int[]{size * 28 / 100, size * 72 / 100, size * 50 / 100}, 3);
        g2.fillPolygon(triangle);

        g2.dispose();
        File out = new File(args[0]);
        if (out.getParentFile() != null) out.getParentFile().mkdirs();
        ImageIO.write(image, "png", out);
        System.out.println("ICON_OK " + out.getAbsolutePath());
    }
}
