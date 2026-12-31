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
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/** 文件夹详情里的视频列表：双击播放，右键移动 / 收藏 / 恢复原文件夹。 */
final class VideoListPanel extends JPanel {

    interface Listener {
        void toast(String message);

        void changed();
    }

    private static final int ROW_HEIGHT = 78;
    private static final int THUMB_WIDTH = 96;

    private static int rowHeight() {
        return Ui.px(ROW_HEIGHT);
    }

    private static int thumbWidth() {
        return Ui.px(THUMB_WIDTH);
    }

    private final DefaultListModel<Library.VideoItem> model = new DefaultListModel<>();
    private final JList<Library.VideoItem> list = new JList<>(model);
    private final Store store = Store.get();
    private final Library library = Library.get();

    private String bucketId = Store.HISTORY;
    private Listener listener;

    VideoListPanel() {
        super(new java.awt.BorderLayout());
        setOpaque(false);
        list.setOpaque(false);
        list.setCellRenderer(new VideoRenderer());
        list.setFixedCellHeight(rowHeight());
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                if (event.getClickCount() == 2) playSelected();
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

    void setBucket(String bucketId) {
        this.bucketId = bucketId;
        reload();
    }

    String bucketId() {
        return bucketId;
    }

    void reload() {
        model.clear();
        if (bucketId != null) {
            for (Library.VideoItem item : library.videos(bucketId)) model.addElement(item);
        }
        list.repaint();
    }

    void playSelected() {
        Library.VideoItem item = list.getSelectedValue();
        if (item == null) return;
        java.nio.file.Path path = Paths.get(item.path);
        if (VideoPlayerWindow.available()) {
            // 把当前列表一起传过去，播放器里可切上一集 / 下一集
            List<java.nio.file.Path> playlist = new ArrayList<>();
            int index = 0;
            for (int i = 0; i < model.size(); i++) {
                Library.VideoItem each = model.get(i);
                playlist.add(Paths.get(each.path));
                if (each.path.equals(item.path)) index = i;
            }
            VideoPlayerWindow window = VideoPlayerWindow.play(playlist, index);
            if (window != null) {
                if (listener != null) listener.changed();
                return;
            }
        }
        // 没装 mpv 时退回系统播放器
        boolean ok = Player.open(path);
        if (!ok) {
            JOptionPane.showMessageDialog(this,
                    "没有找到可用的视频播放器。\n轻影内置播放器需要 mpv，请安装：sudo apt install mpv",
                    "无法播放", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (listener != null) listener.changed();
    }

    private void maybeShowMenu(MouseEvent event) {
        if (!event.isPopupTrigger()) return;
        int index = list.locationToIndex(event.getPoint());
        if (index < 0 || index >= model.size()) return;
        java.awt.Rectangle bounds = list.getCellBounds(index, index);
        if (bounds == null || !bounds.contains(event.getPoint())) return;
        list.setSelectedIndex(index);
        buildMenu(model.get(index)).show(list, event.getX(), event.getY());
    }

    private JPopupMenu buildMenu(final Library.VideoItem video) {
        JPopupMenu menu = new JPopupMenu();

        JMenuItem play = new JMenuItem("播放");
        play.addActionListener(e -> playSelected());
        menu.add(play);

        boolean favorite = store.isFavorite(video.path);
        JMenuItem fav = new JMenuItem(favorite ? "取消收藏" : "加入收藏");
        fav.addActionListener(e -> {
            store.toggleFavorite(video.path);
            toast(favorite ? "已取消收藏" : "已加入收藏");
            if (listener != null) listener.changed();
        });
        menu.add(fav);

        JMenuItem move = new JMenuItem("移动到文件夹…");
        move.addActionListener(e -> showMoveDialog(video));
        menu.add(move);

        if (bucketId != null && bucketId.startsWith(Store.CUSTOM_PREFIX)) {
            JMenuItem remove = new JMenuItem("移出当前文件夹");
            remove.addActionListener(e -> {
                String path = video.path;
                store.removeCustomVideo(bucketId.substring(Store.CUSTOM_PREFIX.length()), path);
                String target = store.overrideOf(path);
                if (bucketId.equals(target)) store.clearOverride(path);
                toast("已移出「" + Library.title(video.name) + "」");
                if (listener != null) listener.changed();
            });
            menu.add(remove);
        }

        if (store.overrideOf(video.path) != null) {
            JMenuItem restore = new JMenuItem("恢复到原文件夹");
            restore.addActionListener(e -> {
                for (Store.CustomFolder folder : store.customFolders()) {
                    store.removeCustomVideo(folder.id, video.path);
                }
                store.clearOverride(video.path);
                toast("已恢复到原文件夹");
                if (listener != null) listener.changed();
            });
            menu.add(restore);
        }

        JMenuItem reveal = new JMenuItem("在文件管理器中显示");
        reveal.addActionListener(e -> Player.reveal(Paths.get(video.path)));
        menu.add(reveal);

        return menu;
    }

    private void showMoveDialog(final Library.VideoItem video) {
        final List<String> ids = new ArrayList<>();
        final List<String> labels = new ArrayList<>();
        String currentTarget = store.overrideOf(video.path);
        String effective = currentTarget != null ? currentTarget : realBucketOf(video.path);

        for (Library.Folder folder : library.topFolders()) {
            if (Store.HISTORY.equals(folder.id) || Store.FAVORITES.equals(folder.id)) continue;
            if (folder.id.equals(effective) || folder.id.equals(bucketId)) continue;
            ids.add(folder.id);
            labels.add(folder.name + " · " + folder.count + " 个视频");
        }
        for (java.util.Map.Entry<String, Library.Folder> entry : library.folders().entrySet()) {
            Library.Folder folder = entry.getValue();
            if (folder.id.equals(effective) || folder.id.equals(bucketId)) continue;
            if (ids.contains(folder.id)) continue;
            ids.add(folder.id);
            labels.add((folder.custom ? "自建 · " : "") + folder.name + " · " + folder.count + " 个视频");
        }

        labels.add("＋ 新建文件夹并移动…");
        String[] options = labels.toArray(new String[0]);
        int choice = JOptionPane.showOptionDialog(this,
                "把「" + Library.title(video.name) + "」移动到：",
                "移动到文件夹", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, options, options[0]);
        if (choice < 0) return;
        if (choice == options.length - 1) {
            String name = JOptionPane.showInputDialog(this, "输入新文件夹名称：", "新建文件夹");
            if (name == null) return;
            String value = name.trim().replaceAll("\\s+", " ");
            if (value.isEmpty()) return;
            Store.CustomFolder created = store.createCustom(value);
            store.saveOrder(prepend(store.order(), created.bucketId()));
            moveTo(video, created.bucketId());
            toast("已新建「" + value + "」并移入");
            if (listener != null) listener.changed();
            return;
        }

        moveTo(video, ids.get(choice));
        if (listener != null) listener.changed();
    }

    private boolean canCreateCustom() {
        return true;
    }

    private List<String> prepend(List<String> ids, String id) {        List<String> result = new ArrayList<>();
        result.add(id);
        result.addAll(ids);
        return result;
    }

    private void moveTo(Library.VideoItem video, String targetId) {
        store.setOverride(video.path, targetId);
        for (Store.CustomFolder folder : store.customFolders()) {
            boolean isTarget = folder.bucketId().equals(targetId);
            if (isTarget) {
                store.addCustomVideos(folder.id, java.util.Collections.singletonList(video.path));
            } else {
                store.removeCustomVideo(folder.id, video.path);
            }
        }
        Library.Folder target = library.folder(targetId);
        toast("已移动到「" + (target == null ? "文件夹" : target.name) + "」");
    }

    private String realBucketOf(String videoPath) {
        java.nio.file.Path parent = Paths.get(videoPath).getParent();
        return parent == null ? "" : Store.FS_PREFIX + parent;
    }

    private void toast(String message) {
        if (listener != null) listener.toast(message);
    }

    // ---- 卡片渲染 ----
    private final class VideoRenderer extends JPanel implements ListCellRenderer<Library.VideoItem> {

        private Library.VideoItem current;
        private boolean selected;

        VideoRenderer() {
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(Ui.px(4), Ui.px(12), Ui.px(4), Ui.px(12)));
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Library.VideoItem> list,
                                                      Library.VideoItem value, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            this.current = value;
            this.selected = isSelected;
            setToolTipText(value.path);
            if (Thumbs.cached(value.path, thumbWidth() * 2) == null) {
                Thumbs.loadAsync(value.path, thumbWidth() * 2, icon -> list.repaint());
            }
            if (Thumbs.cachedDuration(value.path).isEmpty()) {
                Thumbs.durationAsync(value.path, text -> list.repaint());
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
            int top = Ui.px(4);
            int width = getWidth() - Ui.px(32);
            int height = getHeight() - Ui.px(10);

            g2.setColor(selected ? Theme.ACCENT_SOFT : Theme.CARD);
            g2.fillRoundRect(left, top, width, height, Ui.px(16), Ui.px(16));
            g2.setColor(selected ? Theme.ACCENT : Theme.LINE);
            g2.setStroke(new BasicStroke(selected ? 2f : 1f));
            g2.drawRoundRect(left, top, width, height, Ui.px(16), Ui.px(16));

            int thumbHeight = height - Ui.px(16);
            int thumbWidth = (int) (thumbHeight * 16.0 / 9.0);
            ImageIcon icon = Thumbs.cached(current.path, thumbWidth() * 2);
            int thumbLeft = left + Ui.px(8);
            int thumbTop = top + Ui.px(8);
            if (icon != null) {
                g2.drawImage(icon.getImage(), thumbLeft, thumbTop, thumbWidth, thumbHeight, null);
            } else {
                g2.setColor(Theme.CARD2);
                g2.fillRoundRect(thumbLeft, thumbTop, thumbWidth, thumbHeight, Ui.px(10), Ui.px(10));
                g2.setColor(Theme.SUB);
                g2.setFont(Theme.font(Math.max(14, thumbHeight / 2), false));
                String symbol = "▶";
                int symbolWidth = g2.getFontMetrics().stringWidth(symbol);
                g2.drawString(symbol, thumbLeft + (thumbWidth - symbolWidth) / 2,
                        thumbTop + thumbHeight / 2 + g2.getFontMetrics().getAscent() / 3);
            }

            int textLeft = thumbLeft + thumbWidth + Ui.px(14);
            int textWidth = left + width - Ui.px(14) - textLeft;

            g2.setFont(Theme.font(14, true));
            g2.setColor(Theme.TEXT);
            drawClipped(g2, Library.title(current.name), textLeft, top + Ui.px(30), textWidth);

            g2.setFont(Theme.font(12, false));
            g2.setColor(Theme.SUB);
            String duration = Thumbs.cachedDuration(current.path);
            StringBuilder meta = new StringBuilder();
            if (!duration.isEmpty()) meta.append(duration);
            if (current.size > 0) {
                if (meta.length() > 0) meta.append(" · ");
                meta.append(Thumbs.size(current.size));
            }
            if (store.isFavorite(current.path)) {
                if (meta.length() > 0) meta.append(" · ");
                meta.append("已收藏");
            }
            drawClipped(g2, meta.toString(), textLeft, top + Ui.px(52), textWidth);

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
}
