package qingying.desktop;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;

/** 主窗口：文件夹页与文件夹详情页两张卡片切换。 */
final class MainWindow extends JFrame {

    private final Store store = Store.get();
    private final Library library = Library.get();

    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final FolderListPanel folderPanel = new FolderListPanel();
    private final VideoListPanel videoPanel = new VideoListPanel();

    private final JLabel titleLabel = new JLabel("轻影");
    private final JLabel subLabel = new JLabel();
    private final JLabel status = new JLabel(" ");
    private final JButton backButton = Theme.pill("‹ 返回", false);
    private final JButton newFolderButton = Theme.pill("＋ 新建", true);
    /** 当前详情页所属文件夹，用于返回上一级。 */
    private String currentFolderId;

    private final JPanel detailPage = new JPanel(new BorderLayout());
    private final JLabel detailTitle = new JLabel();
    private final JLabel detailMeta = new JLabel();
    private final JPanel childBox = new JPanel(new FlowLayout(FlowLayout.LEFT, Ui.px(8), 0));
    private final JPanel childWrap = new JPanel(new BorderLayout());

    private Timer statusTimer;

    MainWindow() {
        super("轻影 · 本地视频");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        applyWindowSize();
        setLocationRelativeTo(null);
        setIconImage(buildIcon());

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Theme.BG);
        setContentPane(root);

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildBody(), BorderLayout.CENTER);
        root.add(buildStatusBar(), BorderLayout.SOUTH);

        folderPanel.setListener(new FolderListPanel.Listener() {
            @Override
            public void openFolder(Library.Folder folder) {
                showFolder(folder.id);
            }

            @Override
            public void toast(String message) {
                MainWindow.this.toast(message);
            }
        });
        videoPanel.setListener(new VideoListPanel.Listener() {
            @Override
            public void toast(String message) {
                MainWindow.this.toast(message);
            }

            @Override
            public void changed() {
                refreshAll();
            }
        });

        getRootPane().registerKeyboardAction(e -> goBack(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW);

        // 鼠标侧键（后退键）逐级返回上一级
        BackKey.bind(this, this::goBack);

        showHome();
    }

    /** 返回上一级：详情页逐级回父文件夹，已是顶层则回列表。 */
    private void goBack() {
        if (!backButton.isVisible()) return;
        String parent = currentFolderId == null ? null : library.parentOf(currentFolderId);
        if (parent != null) {
            showFolder(parent);
        } else {
            showHome();
        }
    }

    /** 按界面缩放设置窗口尺寸，并限制在屏幕可用区域内（高分屏下不会超出屏幕）。 */
    private void applyWindowSize() {
        int width = Ui.px(980);
        int height = Ui.px(740);
        int minWidth = Ui.px(720);
        int minHeight = Ui.px(520);
        try {
            java.awt.Toolkit toolkit = java.awt.Toolkit.getDefaultToolkit();
            Dimension screen = toolkit.getScreenSize();
            Insets insets = toolkit.getScreenInsets(getGraphicsConfiguration());
            int maxWidth = screen.width - insets.left - insets.right;
            int maxHeight = screen.height - insets.top - insets.bottom;
            width = Math.min(width, maxWidth);
            height = Math.min(height, maxHeight);
            minWidth = Math.min(minWidth, maxWidth);
            minHeight = Math.min(minHeight, maxHeight);
        } catch (Throwable ignored) {
        }
        setMinimumSize(new Dimension(minWidth, minHeight));
        setSize(width, height);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.BG);
        header.setBorder(BorderFactory.createEmptyBorder(
                Ui.px(16), Ui.px(22), Ui.px(8), Ui.px(22)));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        JPanel titleRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        titleRow.setOpaque(false);
        titleLabel.setFont(Theme.font(24, true));
        titleLabel.setForeground(Theme.TEXT);
        backButton.setVisible(false);
        backButton.addActionListener(e -> showHome());
        titleRow.add(backButton);
        titleRow.add(Box.createHorizontalStrut(Ui.px(8)));
        titleRow.add(titleLabel);
        left.add(titleRow);

        subLabel.setFont(Theme.font(12, false));
        subLabel.setForeground(Theme.SUB);
        subLabel.setBorder(BorderFactory.createEmptyBorder(Ui.px(4), 0, 0, 0));
        left.add(subLabel);
        header.add(left, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, Ui.px(8), 0));
        right.setOpaque(false);
        newFolderButton.addActionListener(e -> createCustomFolder());
        JButton addRoot = Theme.pill("＋ 目录", false);
        addRoot.addActionListener(e -> chooseRoot());
        JButton refresh = Theme.pill("刷新", false);
        refresh.addActionListener(e -> {
            toast("正在扫描…");
            rescanAsync(this, null);
            toast("已刷新");
        });
        JButton scaleButton = Theme.pill("A±", false);
        scaleButton.setToolTipText("界面缩放");
        scaleButton.addActionListener(e -> showScaleMenu(scaleButton));
        right.add(addRoot);
        right.add(refresh);
        right.add(scaleButton);
        right.add(newFolderButton);
        header.add(right, BorderLayout.EAST);

        return header;
    }

    /** 界面缩放：跟随系统或手动指定，立即重建窗口生效。 */
    private void showScaleMenu(JButton anchor) {
        JPopupMenu menu = new JPopupMenu();
        ButtonGroup group = new ButtonGroup();
        double current = store.uiScale();
        double[] values = {0, 1.0, 1.25, 1.5, 1.75, 2.0};
        String[] labels = {"跟随系统（当前 " + Math.round(Ui.scale() * 100) + "%）",
                "100%", "125%", "150%", "175%", "200%"};
        for (int i = 0; i < values.length; i++) {
            final double value = values[i];
            JRadioButtonMenuItem item = new JRadioButtonMenuItem(labels[i],
                    Double.compare(current, value) == 0);
            item.addActionListener(e -> applyScale(value));
            group.add(item);
            menu.add(item);
        }
        menu.show(anchor, 0, anchor.getHeight() + Ui.px(4));
    }

    private void applyScale(double value) {
        store.setUiScale(value);
        Ui.refresh();
        Theme.install();
        MainWindow next = new MainWindow();
        next.setVisible(true);
        dispose();
    }

    private JPanel buildBody() {
        JPanel homePage = new JPanel(new BorderLayout());
        homePage.setOpaque(false);
        homePage.add(folderPanel, BorderLayout.CENTER);
        content.setOpaque(false);
        content.add(homePage, "home");
        content.add(buildDetailPage(), "detail");
        return content;
    }

    private JPanel buildDetailPage() {
        detailPage.setOpaque(false);
        detailPage.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        childBox.setOpaque(false);
        childWrap.setOpaque(false);
        childWrap.setBorder(BorderFactory.createEmptyBorder(
                0, Ui.px(22), Ui.px(10), Ui.px(22)));
        childWrap.setVisible(false);
        detailPage.add(childWrap, BorderLayout.NORTH);
        detailPage.add(videoPanel, BorderLayout.CENTER);
        return detailPage;
    }

    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Theme.BG);
        bar.setBorder(BorderFactory.createEmptyBorder(
                Ui.px(4), Ui.px(24), Ui.px(10), Ui.px(24)));
        status.setFont(Theme.font(12, false));
        status.setForeground(Theme.SUB);
        bar.add(status, BorderLayout.WEST);
        return bar;
    }

    // ---- 页面切换 ----
    private void showHome() {
        currentFolderId = null;
        cards.show(content, "home");
        titleLabel.setText("轻影");
        backButton.setVisible(false);
        newFolderButton.setVisible(true);
        folderPanel.reload();
        subLabel.setText("本地视频 · " + (folderPanelCount()) + " 个文件夹 · 拖动排序，叠放成子文件夹");
    }

    private int folderPanelCount() {
        int count = 0;
        for (Library.Folder folder : library.topFolders()) {
            if (!Store.HISTORY.equals(folder.id) && !Store.FAVORITES.equals(folder.id)) count++;
        }
        return count;
    }

    private void showFolder(String bucketId) {
        Library.Folder folder = library.folder(bucketId);
        if (folder == null) {
            toast("这个文件夹已经不存在了");
            showHome();
            return;
        }
        List<Library.Folder> children = library.childFolders(bucketId);
        videoPanel.setBucket(bucketId);
        currentFolderId = bucketId;

        cards.show(content, "detail");
        backButton.setVisible(true);
        newFolderButton.setVisible(false);
        titleLabel.setText(folder.name);

        StringBuilder meta = new StringBuilder(library.videos(bucketId).size() + " 个视频");
        if (!children.isEmpty()) meta.append(" · ").append(children.size()).append(" 个子文件夹");
        if (folder.path != null) meta.append(" · ").append(folder.path);
        subLabel.setText(meta.toString());

        childBox.removeAll();
        for (final Library.Folder child : children) {
            childBox.add(childChip(child));
        }
        childWrap.removeAll();
        if (!children.isEmpty()) {
            JPanel column = new JPanel();
            column.setOpaque(false);
            column.setLayout(new BoxLayout(column, BoxLayout.Y_AXIS));

            JLabel label = new JLabel("子文件夹 · " + children.size() + " 个");
            label.setFont(Theme.font(11, false));
            label.setForeground(Theme.SUB);
            label.setBorder(BorderFactory.createEmptyBorder(0, Ui.px(2), Ui.px(6), 0));
            label.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
            childBox.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
            column.add(label);
            column.add(childBox);
            childWrap.add(column, BorderLayout.CENTER);
            childWrap.setVisible(true);
        } else {
            childWrap.setVisible(false);
        }
        childWrap.revalidate();
        childWrap.repaint();
        videoPanel.reload();
    }

    private JPanel childChip(final Library.Folder child) {
        JPanel chip = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.CARD);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, Ui.px(16), Ui.px(16));
                g2.setColor(Theme.LINE);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, Ui.px(16), Ui.px(16));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        chip.setOpaque(false);
        chip.setBorder(BorderFactory.createEmptyBorder(
                Ui.px(8), Ui.px(14), Ui.px(8), Ui.px(14)));
        chip.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel name = new JLabel(child.name);
        name.setFont(Theme.font(13, true));
        name.setForeground(Theme.TEXT);
        JLabel meta = new JLabel(child.count + " 个视频");
        meta.setFont(Theme.font(11, false));
        meta.setForeground(Theme.SUB);
        meta.setBorder(BorderFactory.createEmptyBorder(Ui.px(2), 0, 0, 0));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(name);
        text.add(meta);
        chip.add(text, BorderLayout.CENTER);
        chip.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                showFolder(child.id);
            }
        });
        return chip;
    }

    // ---- 操作 ----
    private void createCustomFolder() {
        String name = JOptionPane.showInputDialog(this,
                "在轻影里新建一个自建文件夹，可自由添加本地视频，不会改动真实文件夹。",
                "新建文件夹", JOptionPane.PLAIN_MESSAGE);
        if (name == null) return;
        String value = name.trim().replaceAll("\\s+", " ");
        if (value.isEmpty()) return;
        if (value.length() > 24) {
            toast("名称最多 24 个字");
            return;
        }
        Store.CustomFolder created = store.createCustom(value);
        List<String> order = store.order();
        order.add(0, created.bucketId());
        store.saveOrder(order);
        folderPanel.reload();
        showFolder(created.bucketId());
        toast("已新建文件夹「" + value + "」");
    }

    private void chooseRoot() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setDialogTitle("选择要扫描的视频目录");
        chooser.setCurrentDirectory(new File(System.getProperty("user.home", ".")));
        if (chooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        File selected = chooser.getSelectedFile();
        if (selected == null) return;
        store.addRoot(selected.toPath());
        toast("已添加扫描目录：" + selected.getAbsolutePath());
        rescanAsync(this, null);
    }

    private void refreshAll() {
        folderPanel.reload();
        if (backButton.isVisible()) {
            videoPanel.reload();
        }
        subLabel.setText(backButton.isVisible()
                ? library.videos(videoPanel.bucketId()).size() + " 个视频"
                : "本地视频 · " + folderPanelCount() + " 个文件夹 · 拖动排序，叠放成子文件夹");
    }

    private void toast(String message) {
        status.setText(message);
        if (statusTimer != null) statusTimer.stop();
        statusTimer = new Timer(2600, e -> status.setText(" "));
        statusTimer.setRepeats(false);
        statusTimer.start();
    }

    private static BufferedImage buildIcon() {
        BufferedImage image = new BufferedImage(128, 128, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Theme.ACCENT);
        g2.fillRoundRect(0, 0, 128, 128, 30, 30);
        g2.setColor(Color.WHITE);
        int[] xs = {48, 48, 92};
        int[] ys = {36, 92, 64};
        g2.fillPolygon(xs, ys, 3);
        g2.dispose();
        return image;
    }

    static void start(String[] args) {
        Theme.install();
        final List<Path> externalVideos = new ArrayList<>();
        final Path[] externalFolder = new Path[1];
        if (args != null) {
            for (String arg : args) {
                Path path = toPath(arg);
                if (path == null) continue;
                if (Files.isDirectory(path)) {
                    if (externalFolder[0] == null) externalFolder[0] = path.toAbsolutePath();
                } else if (Files.isRegularFile(path) && Library.isVideo(path)) {
                    externalVideos.add(path.toAbsolutePath());
                }
            }
        }

        if (!externalVideos.isEmpty()) {
            // 文件管理器或命令行直接打开视频：跳过文件夹列表，直接进播放界面
            final List<Path> playlist = playlistFor(externalVideos);
            final int index = Math.max(0, playlist.indexOf(externalVideos.get(0)));
            VideoPlayerWindow.exitOnClose = true;
            SwingUtilities.invokeLater(() -> VideoPlayerWindow.play(playlist, index));
            return;
        }

        final Path folder = externalFolder[0];
        SwingUtilities.invokeLater(() -> {
            final MainWindow window = new MainWindow();
            window.setVisible(true);
            // 主目录下文件夹较多，放到后台扫描，窗口先出来
            rescanAsync(window, () -> {
                if (folder != null) window.openFolderPath(folder);
            });
        });
    }

    /** 外部传入的参数可能是本地路径，也可能是 file:// URI。 */
    private static Path toPath(String arg) {
        if (arg == null) return null;
        String value = arg.trim();
        if (value.isEmpty() || value.startsWith("-")) return null;
        try {
            if (value.startsWith("file:")) return Paths.get(java.net.URI.create(value));
            return Paths.get(value);
        } catch (Exception e) {
            return null;
        }
    }

    /** 外部打开单个视频时，把同目录的其它视频一起带上，方便上一集 / 下一集。 */
    private static List<Path> playlistFor(List<Path> opened) {
        if (opened.size() > 1) return new ArrayList<>(new LinkedHashSet<>(opened));
        Path first = opened.get(0);
        Path dir = first.getParent();
        if (dir == null) return opened;
        List<Path> list = new ArrayList<>();
        try (java.nio.file.DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path child : stream) {
                if (Files.isRegularFile(child) && Library.isVideo(child)) list.add(child);
            }
        } catch (IOException ignored) {
        }
        list.sort(Comparator.comparing(path -> path.getFileName().toString().toLowerCase(java.util.Locale.ROOT)));
        if (!list.contains(first)) list.add(0, first);
        return list;
    }

    /** 外部传入目录时，切换到该目录的详情页；不在扫描范围内则先加入扫描范围。 */
    void openFolderPath(Path dir) {
        String bucketId = Store.FS_PREFIX + dir;
        if (library.folder(bucketId) == null) {
            Store.get().addRoot(dir);
            library.refresh();
            reloadAll();
        }
        if (library.folder(bucketId) != null) showFolder(bucketId);
    }

    private static void rescanAsync(final MainWindow window, final Runnable after) {
        Thread scanner = new Thread(() -> {
            Library.get().refresh();
            SwingUtilities.invokeLater(() -> {
                window.reloadAll();
                if (after != null) after.run();
            });
        }, "qingying-scan");
        scanner.setDaemon(true);
        scanner.start();
    }

    void reloadAll() {
        refreshAll();
    }

    static Font font(int size, boolean bold) {
        return Theme.font(size, bold);
    }
}
