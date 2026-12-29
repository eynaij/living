package qingying.desktop;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JList;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.ListCellRenderer;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.TransferHandler;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/** 文件夹列表：卡片式行、拖动排序、拖到另一个文件夹中间即嵌套。 */
final class FolderListPanel extends JPanel {

    interface Listener {
        void openFolder(Library.Folder folder);

        void toast(String message);
    }

    private static final int ROW_HEIGHT = 96;
    private static final int THUMB_WIDTH = 112;

    private static int rowHeight() {
        return Ui.px(ROW_HEIGHT);
    }

    private static int thumbWidth() {
        return Ui.px(THUMB_WIDTH);
    }

    private final DefaultListModel<Library.Folder> model = new DefaultListModel<>();
    private final JList<Library.Folder> list = new JList<>(model);
    private final Store store = Store.get();
    private final Library library = Library.get();

    private Listener listener;

    FolderListPanel() {
        super(new java.awt.BorderLayout());
        setOpaque(false);

        list.setOpaque(false);
        list.setCellRenderer(new FolderRenderer());
        list.setFixedCellHeight(rowHeight());
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setDragEnabled(true);
        list.setDropMode(javax.swing.DropMode.ON_OR_INSERT);
        list.setTransferHandler(new FolderTransferHandler());
        list.setLayoutOrientation(JList.VERTICAL);
        list.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                if (event.getClickCount() == 2) {
                    openSelected();
                }
            }

            @Override
            public void mousePressed(MouseEvent event) {
                maybeShowMenu(event);
            }

            @Override
            public void mouseReleased(MouseEvent event) {
                maybeShowMenu(event);
            }
        });

        JScrollPane scroll = new JScrollPane(list);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(Ui.px(24));
        add(scroll, java.awt.BorderLayout.CENTER);
    }

    void setListener(Listener listener) {
        this.listener = listener;
    }

    void reload() {
        Library.Folder selected = list.getSelectedValue();
        model.clear();
        for (Library.Folder folder : library.topFolders()) model.addElement(folder);
        if (selected != null) {
            for (int i = 0; i < model.size(); i++) {
                if (model.get(i).id.equals(selected.id)) {
                    list.setSelectedIndex(i);
                    break;
                }
            }
        }
        list.repaint();
    }

    private void openSelected() {
        Library.Folder folder = list.getSelectedValue();
        if (folder != null && listener != null) listener.openFolder(folder);
    }

    // ---- 右键菜单 ----
    private void maybeShowMenu(MouseEvent event) {
        if (!event.isPopupTrigger()) return;
        int index = list.locationToIndex(event.getPoint());
        if (index < 0 || index >= model.size()) return;
        java.awt.Rectangle bounds = list.getCellBounds(index, index);
        if (bounds == null || !bounds.contains(event.getPoint())) return;
        list.setSelectedIndex(index);
        Library.Folder folder = model.get(index);
        buildMenu(folder).show(list, event.getX(), event.getY());
    }

    private JPopupMenu buildMenu(Library.Folder folder) {
        JPopupMenu menu = new JPopupMenu();
        JMenuItem open = new JMenuItem("打开");
        open.addActionListener(e -> {
            if (listener != null) listener.openFolder(folder);
        });
        menu.add(open);

        boolean fixed = Store.HISTORY.equals(folder.id) || Store.FAVORITES.equals(folder.id);

        if (!fixed) {
            JMenuItem rename = new JMenuItem("重命名…");
            rename.addActionListener(e -> renameFolder(folder));
            menu.add(rename);

            if (store.hasCustomName(folder.id)) {
                JMenuItem reset = new JMenuItem("恢复原文件夹名");
                reset.addActionListener(e -> {
                    store.resetName(folder.id);
                    library.refresh();
                    reload();
                    toast("已恢复原文件夹名");
                });
                menu.add(reset);
            }

            JMenuItem pin = new JMenuItem(store.pinned(folder.id) ? "取消置顶" : "置顶");
            pin.addActionListener(e -> {
                store.togglePin(folder.id);
                reload();
            });
            menu.add(pin);

            if (library.parentOf(folder.id) != null) {
                JMenuItem up = new JMenuItem("移出到顶层");
                up.addActionListener(e -> {
                    store.clearParent(folder.id);
                    library.refresh();
                    reload();
                    toast("已把「" + folder.name + "」移出到顶层");
                });
                menu.add(up);
            }

            if (folder.custom) {
                JMenuItem delete = new JMenuItem("删除文件夹…");
                delete.addActionListener(e -> deleteCustom(folder));
                menu.add(delete);
            } else {
                JMenuItem reveal = new JMenuItem("在文件管理器中打开");
                reveal.addActionListener(e -> {
                    if (folder.path != null) Player.reveal(folder.path);
                });
                menu.add(reveal);
            }
        }
        return menu;
    }

    private void renameFolder(Library.Folder folder) {
        String value = JOptionPane.showInputDialog(this, "仅修改轻影内的显示名称，不会改动真实文件夹。",
                folder.name);
        if (value == null) return;
        String name = value.trim().replaceAll("\\s+", " ");
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "名称不能为空");
            return;
        }
        if (name.length() > 24) {
            JOptionPane.showMessageDialog(this, "名称最多 24 个字");
            return;
        }
        store.rename(folder.id, name);
        library.refresh();
        reload();
        toast("已重命名为「" + name + "」");
    }

    private void deleteCustom(Library.Folder folder) {
        int answer = JOptionPane.showConfirmDialog(this,
                "删除自建文件夹「" + folder.name + "」？其中的子文件夹会回到顶层，不会删除真实视频。",
                "删除文件夹", JOptionPane.OK_CANCEL_OPTION);
        if (answer != JOptionPane.OK_OPTION) return;
        store.deleteCustom(folder.id.substring(Store.CUSTOM_PREFIX.length()));
        library.refresh();
        reload();
        toast("已删除文件夹「" + folder.name + "」");
    }

    private void toast(String message) {
        if (listener != null) listener.toast(message);
    }

    // ---- 拖拽：行中间＝嵌套，行间＝排序 ----
    private final class FolderTransferHandler extends TransferHandler {

        @Override
        public int getSourceActions(javax.swing.JComponent component) {
            return MOVE;
        }

        @Override
        protected Transferable createTransferable(javax.swing.JComponent component) {
            Library.Folder folder = list.getSelectedValue();
            if (folder == null || Store.HISTORY.equals(folder.id) || Store.FAVORITES.equals(folder.id)) {
                return null;
            }
            return new java.awt.datatransfer.StringSelection(folder.id);
        }

        @Override
        public boolean canImport(TransferSupport support) {
            if (!support.isDrop() || !support.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                return false;
            }
            JList.DropLocation location = (JList.DropLocation) support.getDropLocation();
            int index = location.getIndex();
            if (index < 0) return false;
            if (index < model.size()) {
                Library.Folder target = model.get(index);
                if (Store.HISTORY.equals(target.id) || Store.FAVORITES.equals(target.id)) {
                    // 允许插到它们之前/之后，但不能"放进"这两个固定项
                    return location.isInsert() && index >= 2;
                }
            }
            return true;
        }

        @Override
        public boolean importData(TransferSupport support) {
            if (!canImport(support)) return false;
            String draggedId;
            try {
                draggedId = (String) support.getTransferable().getTransferData(DataFlavor.stringFlavor);
            } catch (Exception e) {
                return false;
            }
            if (draggedId == null || draggedId.isEmpty()) return false;

            JList.DropLocation location = (JList.DropLocation) support.getDropLocation();
            int index = location.getIndex();

            if (!location.isInsert() && index >= 0 && index < model.size()) {
                Library.Folder target = model.get(index);
                if (target.id.equals(draggedId)) return false;
                if (library.wouldCycle(draggedId, target.id)) {
                    toast("不能把文件夹移入它自己或它的子文件夹");
                    return false;
                }
                store.setParent(draggedId, target.id);
                store.removeFromOrder(draggedId);
                if (store.pinned(draggedId)) store.togglePin(draggedId);
                library.refresh();
                reload();
                Library.Folder child = library.folder(draggedId);
                toast("已把「" + (child == null ? "文件夹" : child.name) + "」移入「" + target.name + "」");
                return true;
            }

            // 排序：重建可见顺序（固定项始终在前）
            int insert = Math.max(2, Math.min(index, model.size()));
            List<String> ids = new ArrayList<>();
            for (int i = 2; i < model.size(); i++) {
                Library.Folder folder = model.get(i);
                if (!folder.id.equals(draggedId)) ids.add(folder.id);
            }
            int target = Math.max(0, insert - 2);
            ids.add(Math.min(target, ids.size()), draggedId);
            store.saveOrder(ids);
            reload();
            toast("已保存文件夹顺序");
            return true;
        }
    }

    // ---- 卡片渲染 ----
    private final class FolderRenderer extends JPanel implements ListCellRenderer<Library.Folder> {

        private Library.Folder current;
        private boolean selected;

        FolderRenderer() {
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(Ui.px(5), Ui.px(12), Ui.px(5), Ui.px(12)));
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Library.Folder> list,
                                                      Library.Folder value, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            this.current = value;
            this.selected = isSelected;
            setToolTipText(value.path == null ? null : value.path.toString());
            if (value.cover != null && Thumbs.cached(value.cover, thumbWidth() * 2) == null) {
                Thumbs.loadAsync(value.cover, thumbWidth() * 2, icon -> list.repaint());
            }
            return this;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (current == null) return;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int left = Ui.px(16);
            int top = Ui.px(5);
            int width = getWidth() - Ui.px(32);
            int height = getHeight() - Ui.px(12);

            g2.setColor(selected ? Theme.ACCENT_SOFT : Theme.CARD);
            g2.fillRoundRect(left, top, width, height, Ui.px(18), Ui.px(18));
            g2.setColor(selected ? Theme.ACCENT : Theme.LINE);
            g2.setStroke(new BasicStroke(selected ? 2f : 1f));
            g2.drawRoundRect(left, top, width, height, Ui.px(18), Ui.px(18));

            int thumbHeight = height - Ui.px(20);
            int thumbWidth = (int) (thumbHeight * 16.0 / 9.0);
            ImageIcon icon = current.cover == null ? null : Thumbs.cached(current.cover, thumbWidth() * 2);
            if (icon != null) {
                g2.drawImage(icon.getImage(), left + Ui.px(10), top + Ui.px(10), thumbWidth, thumbHeight, null);
            } else {
                g2.setColor(Theme.CARD2);
                g2.fillRoundRect(left + Ui.px(10), top + Ui.px(10), thumbWidth, thumbHeight,
                        Ui.px(12), Ui.px(12));
                g2.setColor(Theme.SUB);
                g2.setFont(Theme.font(Math.max(16, thumbHeight / 2), false));
                String symbol = "▶";
                int symbolWidth = g2.getFontMetrics().stringWidth(symbol);
                g2.drawString(symbol, left + Ui.px(10) + (thumbWidth - symbolWidth) / 2,
                        top + Ui.px(10) + thumbHeight / 2 + g2.getFontMetrics().getAscent() / 3);
            }

            int textLeft = left + Ui.px(10) + thumbWidth + Ui.px(14);
            int textWidth = left + width - Ui.px(12) - textLeft;

            g2.setFont(Theme.font(15, true));
            g2.setColor(Theme.TEXT);
            drawClipped(g2, current.name, textLeft, top + Ui.px(34), textWidth);

            g2.setFont(Theme.font(12, false));
            g2.setColor(Theme.SUB);
            StringBuilder meta = new StringBuilder();
            if (Store.HISTORY.equals(current.id)) {
                meta.append(current.count == 0 ? "暂无记录，播放后自动保存" : current.count + " 个视频");
            } else if (Store.FAVORITES.equals(current.id)) {
                meta.append(current.count + " 个视频");
            } else {
                if (current.custom) meta.append("自建文件夹 · ");
                meta.append(current.count).append(" 个视频");
                if (current.subfolders > 0) meta.append(" · ").append(current.subfolders).append(" 个子文件夹");
                if (current.bytes > 0) meta.append(" · ").append(Thumbs.size(current.bytes));
            }
            drawClipped(g2, meta.toString(), textLeft, top + Ui.px(56), textWidth);

            g2.setFont(Theme.font(16, false));
            g2.setColor(Theme.SUB);
            String arrow = "›";
            int arrowWidth = g2.getFontMetrics().stringWidth(arrow);
            g2.drawString(arrow, left + width - Ui.px(16) - arrowWidth, top + height / 2 + Ui.px(6));

            g2.dispose();
        }

        private void drawClipped(Graphics2D g2, String text, int x, int y, int width) {
            java.awt.FontMetrics metrics = g2.getFontMetrics();
            String value = text;
            if (metrics.stringWidth(value) > width) {
                while (value.length() > 1 && metrics.stringWidth(value + "…") > width) {
                    value = value.substring(0, value.length() - 1);
                }
                value = value + "…";
            }
            g2.drawString(value, x, y);
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(Ui.px(320), rowHeight());
        }
    }

    static Path pathOf(String id) {
        if (id == null || !id.startsWith(Store.FS_PREFIX)) return null;
        return Paths.get(id.substring(Store.FS_PREFIX.length()));
    }
}
