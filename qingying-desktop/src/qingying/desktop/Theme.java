package qingying.desktop;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** 浅色主题：与手机版轻影一致的青绿色点缀。 */
final class Theme {

    static final Color BG = new Color(0xF5F7FA);
    static final Color CARD = Color.WHITE;
    static final Color CARD2 = new Color(0xEEF3F6);
    static final Color TEXT = new Color(0x182631);
    static final Color SUB = new Color(0x72838F);
    static final Color ACCENT = new Color(0x14B8A6);
    static final Color ACCENT_DARK = new Color(0x0D9488);
    static final Color ACCENT_SOFT = new Color(0xD6F2EE);
    static final Color LINE = new Color(0xE4EAF0);

    private Theme() { }

    static Font font(int size, boolean bold) {
        return new Font(Font.SANS_SERIF, bold ? Font.BOLD : Font.PLAIN, Ui.px(size));
    }

    static void install() {
        Font base = font(13, false);
        UIManager.put("defaultFont", base);
        UIManager.put("Label.font", base);
        UIManager.put("Button.font", base);
        UIManager.put("Menu.font", base);
        UIManager.put("MenuItem.font", base);
        UIManager.put("PopupMenu.font", base);
        UIManager.put("ToolTip.font", font(12, false));
        UIManager.put("OptionPane.messageFont", base);
        UIManager.put("OptionPane.buttonFont", base);
        UIManager.put("TextField.font", base);
        UIManager.put("Panel.background", BG);
        UIManager.put("OptionPane.background", BG);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("List.background", BG);
        UIManager.put("List.selectionBackground", ACCENT_SOFT);
        UIManager.put("List.selectionForeground", TEXT);
        UIManager.put("TextField.background", CARD2);
        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("TextArea.background", CARD2);
        UIManager.put("ScrollPane.background", BG);
        UIManager.put("Viewport.background", BG);
        UIManager.put("Menu.background", CARD);
        UIManager.put("MenuItem.background", CARD);
        UIManager.put("MenuItem.foreground", TEXT);
        UIManager.put("PopupMenu.background", CARD);
        UIManager.put("ToolTip.background", CARD);
        UIManager.put("ToolTip.foreground", TEXT);
        UIManager.put("SplitPane.background", BG);
        UIManager.put("Separator.foreground", LINE);
    }

    /** 圆角胶囊按钮（主按钮用青色实心，次按钮用白底描边）。 */
    static JButton pill(String text, boolean primary) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int width = getWidth();
                int height = getHeight();
                g2.setColor(primary ? ACCENT : CARD);
                g2.fillRoundRect(0, 0, width - 1, height - 1, height, height);
                if (!primary) {
                    g2.setColor(LINE);
                    g2.drawRoundRect(0, 0, width - 1, height - 1, height, height);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setForeground(primary ? Color.WHITE : TEXT);
        button.setFont(font(13, primary));
        button.setBorder(new EmptyBorder(Ui.px(8), Ui.px(16), Ui.px(8), Ui.px(16)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    static void pad(JComponent component, int top, int left, int bottom, int right) {
        component.setBorder(BorderFactory.createEmptyBorder(top, left, bottom, right));
    }
}
