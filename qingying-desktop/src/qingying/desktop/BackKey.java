package qingying.desktop;

import java.awt.AWTEvent;
import java.awt.Component;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.MouseEvent;
import java.util.IdentityHashMap;
import java.util.Map;
import javax.swing.SwingUtilities;

/**
 * 鼠标侧键（后退/前进）映射为「返回上一级」。
 * X11 上这两个键是 button 8 / 9，Java 里表现为 button 6 / 7 的按下事件。
 */
final class BackKey {

    private static final Map<Window, Runnable> HANDLERS = new IdentityHashMap<>();
    private static boolean installed;

    private BackKey() { }

    static synchronized void bind(Window window, Runnable action) {
        install();
        if (window != null && action != null) HANDLERS.put(window, action);
    }

    static synchronized void unbind(Window window) {
        HANDLERS.remove(window);
    }

    private static void install() {
        if (installed) return;
        installed = true;
        Toolkit.getDefaultToolkit().addAWTEventListener(event -> {
            if (!(event instanceof MouseEvent)) return;
            MouseEvent press = (MouseEvent) event;
            if (press.getID() != MouseEvent.MOUSE_PRESSED) return;
            if (press.getButton() != 6 && press.getButton() != 7) return;
            Object source = press.getSource();
            if (!(source instanceof Component)) return;
            Window window = SwingUtilities.getWindowAncestor((Component) source);
            Runnable action;
            synchronized (BackKey.class) {
                action = window == null ? null : HANDLERS.get(window);
            }
            if (action == null) return;
            press.consume();
            SwingUtilities.invokeLater(action);
        }, AWTEvent.MOUSE_EVENT_MASK);
    }
}
