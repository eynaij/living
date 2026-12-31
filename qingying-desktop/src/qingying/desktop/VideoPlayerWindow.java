package qingying.desktop;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsDevice;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * 轻影内置播放器：把 mpv 的画面渲染进窗口里的画布，底部提供播放控制。
 * 与 mpv 的通信走命令文件 + 状态文件（由加载的 Lua 脚本轮询），不依赖 socket，
 * 因此 Java 8 与新版 Java 都能用。
 */
final class VideoPlayerWindow extends JFrame {

    private static final Color DARK = new Color(0x0E141D);
    private static final Color BAR = new Color(0x131C27);
    private static final Color TEXT = new Color(0xE6EEF7);
    private static final Color SUB = new Color(0x8FA0B3);
    private static final Color HOVER = new Color(0x1E2B3A);
    private static final Color BUTTON = new Color(0x18232F);

    private static VideoPlayerWindow current;
    /** 从外部（文件管理器 / 命令行）直接播放时，关掉播放器就退出程序。 */
    static boolean exitOnClose;

    private final Path video;
    private final Path workDir;
    private final Path cmdFile;
    private final Path statusFile;
    private final Path scriptFile;
    private final Queue<String> pending = new ConcurrentLinkedQueue<>();

    private final Canvas canvas = new Canvas();
    private final JSlider progress = new JSlider(0, 1000, 0);
    private final JLabel timeLabel = new JLabel("00:00 / 00:00");
    private final JLabel titleLabel = new JLabel();
    private final JLabel hintLabel = new JLabel(" ");
    private final JButton playButton = controlButton("暂停");
    private final JButton backButton = controlButton("‹ 返回");
    private final JButton fullButton = controlButton("全屏");
    private final JButton minusButton = controlButton("− 10 秒");
    private final JButton plusButton = controlButton("+ 10 秒");
    private final JButton frameBackButton = controlButton("逐帧 ‹");
    private final JButton frameNextButton = controlButton("逐帧 ›");
    private final JButton speedButton = controlButton("1×");
    private final JButton speedDownButton = controlButton("减速");
    private final JButton speedUpButton = controlButton("加速");
    private final JButton captureButton = controlButton("截屏");
    private final JButton favoriteButton = controlButton("收藏");
    private final JButton prevButton = controlButton("‹ 上一集");
    private final JButton nextButton = controlButton("下一集 ›");
    private final JSlider volume = new JSlider(0, 100, 100);

    /** 倍速档位，最高 5 倍。 */
    private static final double[] SPEEDS =
            {0.25, 0.5, 0.75, 1.0, 1.25, 1.5, 2.0, 2.5, 3.0, 4.0, 5.0};

    private final List<Path> playlist;
    private final int index;

    private Process process;
    private Timer pollTimer;
    private Timer hintTimer;
    private double duration;
    private double position;
    private boolean paused;
    private boolean dragging;
    private boolean fullScreen;
    private Rectangle normalBounds;
    private boolean volumeSynced = true;
    private boolean speedSynced;
    private boolean playerStarted;
    private boolean rewound;
    private boolean pauseAtStart;
    private int restartCount;
    private long lastPauseAt;
    private double startAt;
    private double speed = 1.0;
    private volatile boolean closing;

    private VideoPlayerWindow(Path video, List<Path> playlist, int index, Path workDir) {
        super("轻影播放 · " + video.getFileName());
        this.video = video;
        this.playlist = playlist;
        this.index = index;
        this.workDir = workDir;
        this.cmdFile = workDir.resolve("cmd");
        this.statusFile = workDir.resolve("status");
        this.scriptFile = workDir.resolve("qyplay.lua");
        this.speed = Store.get().playerSpeed();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBackground(DARK);
        applyWindowSize();

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(DARK);
        setContentPane(root);

        canvas.setBackground(Color.BLACK);
        canvas.setPreferredSize(new Dimension(Ui.px(960), Ui.px(540)));
        canvas.addMouseWheelListener(event -> {
            int delta = event.getWheelRotation() < 0 ? 5 : -5;
            volume.setValue(Math.max(0, Math.min(100, volume.getValue() + delta)));
        });
        root.add(buildTopBar(), BorderLayout.NORTH);
        root.add(canvas, BorderLayout.CENTER);
        root.add(buildControls(), BorderLayout.SOUTH);

        bindKeys();
        // 鼠标侧键（后退键）关闭播放器回到列表
        BackKey.bind(this, this::closePlayer);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent event) {
                startPlayer();
            }

            @Override
            public void windowClosing(WindowEvent event) {
                closing = true;
            }

            @Override
            public void windowClosed(WindowEvent event) {
                BackKey.unbind(VideoPlayerWindow.this);
                if (!exitOnClose) return;
                // 全屏切换、切换上一集都会先 dispose 再重建窗口，
                // 延后一拍判断：确实没有播放器窗口了才退出程序
                SwingUtilities.invokeLater(() -> {
                    if (current == null && !isDisplayable()) System.exit(0);
                });
            }
        });
    }

    /** mpv 是否可用；没有它就无法内嵌播放。 */
    static boolean available() {
        String path = System.getenv("PATH");
        if (path == null) return false;
        for (String dir : path.split(":")) {
            if (dir.isEmpty()) continue;
            if (new java.io.File(dir, "mpv").canExecute()) return true;
        }
        return false;
    }

    /** 打开内置播放器；重复调用会先关掉上一个。 */
    static VideoPlayerWindow play(final Path video) {
        return play(java.util.Collections.singletonList(video), 0);
    }

    /** 按播放列表打开，支持上一集 / 下一集。 */
    static VideoPlayerWindow play(final List<Path> playlist, final int index) {
        if (playlist == null || playlist.isEmpty()) return null;
        final int safeIndex = Math.max(0, Math.min(index, playlist.size() - 1));
        final VideoPlayerWindow previous = current;
        if (previous != null) previous.closePlayer();
        final Path workDir = playerDir();
        if (workDir == null) return null;
        final VideoPlayerWindow[] holder = new VideoPlayerWindow[1];
        Runnable task = () -> {
            VideoPlayerWindow window = new VideoPlayerWindow(
                    playlist.get(safeIndex), playlist, safeIndex, workDir);
            current = window;
            holder[0] = window;
            window.setVisible(true);
            window.toFront();
        };
        if (SwingUtilities.isEventDispatchThread()) {
            task.run();
        } else {
            try {
                SwingUtilities.invokeAndWait(task);
            } catch (Exception e) {
                return null;
            }
        }
        return holder[0];
    }

    private static Path playerDir() {
        try {
            String home = System.getProperty("user.home", ".");
            Path dir = Paths.get(home, ".cache", "qingying", "player");
            Files.createDirectories(dir);
            return dir;
        } catch (IOException e) {
            return null;
        }
    }

    private void applyWindowSize() {
        int width = Ui.px(1000);
        int height = Ui.px(640);
        try {
            java.awt.Toolkit toolkit = java.awt.Toolkit.getDefaultToolkit();
            Dimension screen = toolkit.getScreenSize();
            width = Math.min(width, (int) (screen.width * 0.92));
            height = Math.min(height, (int) (screen.height * 0.90));
        } catch (Throwable ignored) {
        }
        setSize(width, height);
        setMinimumSize(new Dimension(Ui.px(560), Ui.px(360)));
        setLocationRelativeTo(null);
    }

    private JPanel buildControls() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(BAR);
        bar.setBorder(BorderFactory.createEmptyBorder(
                Ui.px(8), Ui.px(16), Ui.px(10), Ui.px(16)));

        progress.setOpaque(false);
        progress.setForeground(Theme.ACCENT);
        progress.setValue(0);
        progress.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        progress.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent event) {
                dragging = true;
                seekTo(event.getX(), progress.getWidth());
            }

            @Override
            public void mouseReleased(MouseEvent event) {
                seekTo(event.getX(), progress.getWidth());
                dragging = false;
            }
        });
        progress.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent event) {
                seekTo(event.getX(), progress.getWidth());
            }
        });
        bar.add(progress, BorderLayout.NORTH);

        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setBorder(BorderFactory.createEmptyBorder(Ui.px(6), 0, 0, 0));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, Ui.px(8), 0));
        left.setOpaque(false);
        playButton.addActionListener(e -> togglePause());
        minusButton.addActionListener(e -> send("seek -10"));
        plusButton.addActionListener(e -> send("seek 10"));
        frameBackButton.addActionListener(e -> send("frameback"));
        frameNextButton.addActionListener(e -> send("framestep"));
        speedButton.addActionListener(e -> cycleSpeed());
        speedDownButton.addActionListener(e -> speedDown());
        speedUpButton.addActionListener(e -> speedUp());
        left.add(playButton);
        left.add(minusButton);
        left.add(plusButton);
        left.add(frameBackButton);
        left.add(frameNextButton);
        left.add(speedDownButton);
        left.add(speedButton);
        left.add(speedUpButton);

        timeLabel.setFont(Theme.font(12, false));
        timeLabel.setForeground(SUB);
        timeLabel.setBorder(BorderFactory.createEmptyBorder(0, Ui.px(14), 0, 0));
        left.add(timeLabel);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, Ui.px(8), 0));
        right.setOpaque(false);
        JLabel volumeLabel = new JLabel("音量");
        volumeLabel.setFont(Theme.font(12, false));
        volumeLabel.setForeground(SUB);
        volume.setOpaque(false);
        volume.setForeground(Theme.ACCENT);
        volume.setPreferredSize(new Dimension(Ui.px(96), Ui.px(24)));
        volume.addChangeListener(e -> {
            if (volumeSynced) send("volume " + volume.getValue());
        });
        right.add(volumeLabel);
        right.add(volume);

        row.add(left, BorderLayout.WEST);
        row.add(right, BorderLayout.EAST);
        bar.add(row, BorderLayout.CENTER);
        return bar;
    }

    /** 顶部条：返回、文件名、收藏、截屏、上一集 / 下一集、全屏。 */
    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(BAR);
        bar.setBorder(BorderFactory.createEmptyBorder(
                Ui.px(8), Ui.px(16), Ui.px(8), Ui.px(16)));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, Ui.px(8), 0));
        left.setOpaque(false);
        backButton.addActionListener(e -> closePlayer());
        titleLabel.setText(video.getFileName().toString());
        titleLabel.setFont(Theme.font(13, true));
        titleLabel.setForeground(TEXT);
        hintLabel.setFont(Theme.font(11, false));
        hintLabel.setForeground(Theme.ACCENT);
        left.add(backButton);
        left.add(titleLabel);
        left.add(hintLabel);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, Ui.px(8), 0));
        right.setOpaque(false);
        favoriteButton.addActionListener(e -> toggleFavorite());
        captureButton.addActionListener(e -> captureFrame());
        prevButton.addActionListener(e -> step(-1));
        nextButton.addActionListener(e -> step(1));
        fullButton.addActionListener(e -> toggleFullScreen());
        right.add(favoriteButton);
        right.add(captureButton);
        right.add(prevButton);
        right.add(nextButton);
        right.add(fullButton);

        updateFavorite();
        updateNav();
        updateSpeedLabel();

        bar.add(left, BorderLayout.CENTER);
        bar.add(right, BorderLayout.EAST);
        return bar;
    }

    private void toggleFavorite() {
        Store.get().toggleFavorite(video.toString());
        updateFavorite();
        hint(Store.get().isFavorite(video.toString()) ? "已加入收藏" : "已取消收藏");
    }

    private void updateFavorite() {
        boolean favorite = Store.get().isFavorite(video.toString());
        favoriteButton.setText(favorite ? "已收藏" : "收藏");
    }

    private void updateNav() {
        prevButton.setEnabled(playlist != null && index > 0);
        nextButton.setEnabled(playlist != null && index < playlist.size() - 1);
        prevButton.setForeground(prevButton.isEnabled() ? TEXT : SUB);
        nextButton.setForeground(nextButton.isEnabled() ? TEXT : SUB);
    }

    /** 切换到播放列表里的上一条 / 下一条。 */
    private void step(int delta) {
        if (playlist == null) return;
        int target = index + delta;
        if (target < 0 || target >= playlist.size()) return;
        double resumeSpeed = speed;
        closePlayer();
        Store.get().setPlayerSpeed(resumeSpeed);
        VideoPlayerWindow.play(playlist, target);
    }

    private void cycleSpeed() {
        int next = 0;
        for (int i = 0; i < SPEEDS.length; i++) {
            if (Math.abs(SPEEDS[i] - speed) < 0.01) {
                next = (i + 1) % SPEEDS.length;
                break;
            }
        }
        setSpeed(SPEEDS[next]);
    }

    private void speedUp() {
        for (double value : SPEEDS) {
            if (value > speed + 0.01) {
                setSpeed(value);
                return;
            }
        }
    }

    private void speedDown() {
        for (int i = SPEEDS.length - 1; i >= 0; i--) {
            if (SPEEDS[i] < speed - 0.01) {
                setSpeed(SPEEDS[i]);
                return;
            }
        }
    }

    private void setSpeed(double value) {
        speed = value;
        Store.get().setPlayerSpeed(value);
        send("speed " + String.format(java.util.Locale.US, "%.2f", value));
        updateSpeedLabel();
        hint("倍速 " + labelOf(value));
    }

    private void updateSpeedLabel() {
        speedButton.setText(labelOf(speed));
    }

    private static String labelOf(double value) {
        return String.format(java.util.Locale.US, "%.2f", value).replaceAll("0+$", "")
                .replaceAll("\\.$", "") + "×";
    }

    /** 截取当前画面到 ~/图片/轻影截图。 */
    private void captureFrame() {
        Path dir = pictureDir();
        if (dir == null) {
            hint("找不到图片目录");
            return;
        }
        String base = video.getFileName().toString();
        int dot = base.lastIndexOf('.');
        if (dot > 0) base = base.substring(0, dot);
        String name = base + "-" + new java.text.SimpleDateFormat("yyyyMMdd-HHmmss")
                .format(new java.util.Date()) + ".png";
        Path target = dir.resolve(name);
        try {
            Files.createDirectories(dir);
        } catch (IOException e) {
            hint("无法创建截图目录");
            return;
        }
        send("screenshot " + target.toString());
        hint("已截屏：" + name);
    }

    private static Path pictureDir() {
        String home = System.getProperty("user.home", ".");
        String[][] candidates = {{"图片", "轻影截图"}, {"Pictures", "qingying"}};
        for (String[] pair : candidates) {
            Path dir = Paths.get(home, pair[0], pair[1]);
            if (Files.isDirectory(dir.getParent()) || "图片".equals(pair[0])) {
                return dir;
            }
        }
        return Paths.get(home, "轻影截图");
    }

    private void hint(String message) {
        hintLabel.setText(message);
        if (hintTimer != null) hintTimer.stop();
        hintTimer = new Timer(2400, e -> hintLabel.setText(" "));
        hintTimer.setRepeats(false);
        hintTimer.start();
    }

    private static JButton controlButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? HOVER : BUTTON);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), Ui.px(10), Ui.px(10));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setForeground(TEXT);
        button.setFont(Theme.font(13, false));
        button.setBorder(BorderFactory.createEmptyBorder(
                Ui.px(7), Ui.px(13), Ui.px(7), Ui.px(13)));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // 按钮不抢焦点，避免空格既触发按钮又触发窗格快捷键，导致暂停被切换两次
        button.setFocusable(false);
        return button;
    }

    /** 暂停 / 继续：短时间内的重复触发只执行一次。 */
    private void togglePause() {
        long now = System.currentTimeMillis();
        if (now - lastPauseAt < 260) return;
        lastPauseAt = now;
        send("pause");
    }

    private void bindKeys() {
        bind(KeyEvent.VK_SPACE, 0, e -> togglePause());
        bind(KeyEvent.VK_LEFT, 0, e -> send("seek -5"));
        bind(KeyEvent.VK_RIGHT, 0, e -> send("seek 5"));
        bind(KeyEvent.VK_LEFT, java.awt.event.InputEvent.SHIFT_DOWN_MASK, e -> send("frameback"));
        bind(KeyEvent.VK_RIGHT, java.awt.event.InputEvent.SHIFT_DOWN_MASK, e -> send("framestep"));
        bind(KeyEvent.VK_F, 0, e -> toggleFullScreen());
        bind(KeyEvent.VK_S, 0, e -> captureFrame());
        bind(KeyEvent.VK_OPEN_BRACKET, 0, e -> speedDown());
        bind(KeyEvent.VK_CLOSE_BRACKET, 0, e -> speedUp());
        bind(KeyEvent.VK_ESCAPE, 0, e -> {
            if (fullScreen) toggleFullScreen();
            else closePlayer();
        });
    }

    private void bind(int key, int modifiers, java.awt.event.ActionListener action) {
        JComponent root = getRootPane();
        root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke(key, modifiers), "key-" + key);
        root.getActionMap().put("key-" + key, new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                action.actionPerformed(event);
            }
        });
    }

    // ---- 启动与关闭 ----
    private void startPlayer() {
        if (playerStarted) return;
        playerStarted = true;
        closing = false;
        startWithRetry(0);
    }

    /** 窗口刚显示时画布的 X11 句柄可能还没建好，这里重试几次再放弃。 */
    private void startWithRetry(final int attempt) {
        if (closing) return;
        long xid = windowId(canvas);
        if (xid > 0) {
            launch(xid);
            return;
        }
        if (attempt < 5) {
            Timer timer = new Timer(150, e -> startWithRetry(attempt + 1));
            timer.setRepeats(false);
            timer.start();
            return;
        }
        // 拿不到窗口句柄时退回系统播放器，避免只剩一个黑窗口
        closing = true;
        dispose();
        Player.open(video);
    }

    private void launch(long xid) {
        if (process != null) return;
        writeScript();
        writeInputConf();
        try {
            Files.deleteIfExists(cmdFile);
            Files.deleteIfExists(statusFile);
            Files.deleteIfExists(java.nio.file.Paths.get(statusFile.toString() + ".back"));
        } catch (IOException ignored) {
        }
        List<String> command = new ArrayList<>();
        command.add("mpv");
        command.add("--wid=" + xid);
        command.add("--no-config");
        command.add("--no-osc");
        command.add("--no-osd-bar");
        command.add("--osd-level=0");
        command.add("--really-quiet");
        command.add("--no-border");
        command.add("--keep-open=yes");
        command.add("--speed=" + String.format(java.util.Locale.US, "%.2f", speed));
        command.add("--script=" + scriptFile);
        command.add("--input-conf=" + workDir.resolve("input.conf"));
        if (startAt > 0.5) {
            command.add("--start=" + String.format(java.util.Locale.US, "%.2f", startAt));
        }
        if (pauseAtStart) {
            command.add("--pause=yes");
        }
        String vo = System.getProperty("qingying.mpv.vo", "");
        if (!vo.isEmpty()) command.add("--vo=" + vo);
        String ao = System.getProperty("qingying.mpv.ao", "");
        if (!ao.isEmpty()) command.add("--ao=" + ao);
        command.add(video.toString());

        try {
            ProcessBuilder builder = new ProcessBuilder(command);
            builder.environment().put("QINGYING_CMD", cmdFile.toString());
            builder.environment().put("QINGYING_STAT", statusFile.toString());
            builder.redirectErrorStream(true);
            process = builder.start();
            drainOutput(process);
        } catch (IOException e) {
            closePlayer();
            javax.swing.JOptionPane.showMessageDialog(null,
                    "无法启动 mpv，请先安装：sudo apt install mpv",
                    "轻影播放", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        Store.get().recordPlay(video.toString());
        pollTimer = new Timer(120, e -> pollStatus());
        pollTimer.start();
    }

    /** mpv 的输出直接丢掉，但必须读走，避免管道写满导致卡住。 */
    private void drainOutput(final Process target) {
        Thread thread = new Thread(() -> {
            byte[] buffer = new byte[4096];
            try {
                java.io.InputStream stream = target.getInputStream();
                while (stream.read(buffer) >= 0) {
                    // 忽略输出
                }
            } catch (IOException ignored) {
            }
        }, "qingying-mpv");
        thread.setDaemon(true);
        thread.start();
    }

    private void writeScript() {
        String lua = "-- 轻影内置播放器的控制桥：轮询命令文件，回写播放状态\n"
                + "local cmd_path = os.getenv(\"QINGYING_CMD\")\n"
                + "local status_path = os.getenv(\"QINGYING_STAT\")\n"
                + "local last = \"\"\n"
                + "local function read_commands()\n"
                + "    if not cmd_path then return end\n"
                + "    local file = io.open(cmd_path, \"r\")\n"
                + "    if not file then return end\n"
                + "    local lines = {}\n"
                + "    for line in file:lines() do lines[#lines + 1] = line end\n"
                + "    file:close()\n"
                + "    os.remove(cmd_path)\n"
                + "    for _, line in ipairs(lines) do\n"
                + "        local name, arg = line:match(\"^(%S+)%s*(.*)$\")\n"
                + "        if name == \"pause\" then\n"
                + "            mp.set_property_bool(\"pause\", not mp.get_property_bool(\"pause\"))\n"
                + "        elseif name == \"seek\" then\n"
                + "            mp.commandv(\"seek\", arg, \"relative\")\n"
                + "        elseif name == \"seekabs\" then\n"
                + "            mp.commandv(\"seek\", arg, \"absolute\")\n"
                + "        elseif name == \"volume\" then\n"
                + "            mp.set_property_number(\"volume\", tonumber(arg) or 100)\n"
                + "        elseif name == \"speed\" then\n"
                + "            mp.set_property_number(\"speed\", tonumber(arg) or 1)\n"
                + "        elseif name == \"framestep\" then\n"
                + "            mp.commandv(\"frame-step\")\n"
                + "        elseif name == \"frameback\" then\n"
                + "            mp.commandv(\"frame-back-step\")\n"
                + "        elseif name == \"screenshot\" then\n"
                + "            mp.commandv(\"screenshot-to-file\", arg, \"video\")\n"
                + "        elseif name == \"quit\" then\n"
                + "            mp.commandv(\"quit\")\n"
                + "        end\n"
                + "    end\n"
                + "end\n"
                + "local function write_status()\n"
                + "    if not status_path then return end\n"
                + "    local pos = mp.get_property_number(\"time-pos\") or 0\n"
                + "    local dur = mp.get_property_number(\"duration\") or 0\n"
                + "    local paused = mp.get_property_bool(\"pause\") and 1 or 0\n"
                + "    local vol = mp.get_property_number(\"volume\") or 100\n"
                + "    local spd = mp.get_property_number(\"speed\") or 1\n"
                + "    local eof = mp.get_property_bool(\"eof-reached\") and 1 or 0\n"
                + "    local text = string.format(\"S %.2f %.2f %d %.1f %.2f %d\", pos, dur, paused, vol, spd, eof)\n"
                + "    if text == last then return end\n"
                + "    last = text\n"
                + "    local out = io.open(status_path, \"w\")\n"
                + "    if out then out:write(text) out:close() end\n"
                + "end\n"
                + "mp.register_script_message(\"qy-back\", function()\n"
                + "    if not status_path then return end\n"
                + "    local out = io.open(status_path .. \".back\", \"w\")\n"
                + "    if out then out:write(\"1\") out:close() end\n"
                + "end)\n"
                + "mp.register_event(\"end-file\", function(event)\n"
                + "    if event.reason == \"eof\" then\n"
                + "        mp.set_property_bool(\"pause\", true)\n"
                + "    end\n"
                + "end)\n"
                + "mp.add_periodic_timer(0.1, function()\n"
                + "    read_commands()\n"
                + "    write_status()\n"
                + "end)\n";
        try {
            Files.write(scriptFile, lua.getBytes(StandardCharsets.UTF_8));
        } catch (IOException ignored) {
        }
    }

    /**
     * 画面上的鼠标手势交给 mpv 处理：双击暂停，滚轮调音量。
     * 后退/前进侧键让 mpv 通知 Lua 脚本落一个标记文件，主程序轮询到后关闭播放器。
     */
    private void writeInputConf() {
        String conf = "MBTN_LEFT_DBL cycle pause\n"
                + "SPACE ignore\n"
                + "WHEEL_UP add volume 5\n"
                + "WHEEL_DOWN add volume -5\n"
                + "MBTN_BACK script-message qy-back\n"
                + "MBTN_FORWARD script-message qy-back\n";
        try {
            Files.write(workDir.resolve("input.conf"), conf.getBytes(StandardCharsets.UTF_8));
        } catch (IOException ignored) {
        }
    }

    private void pollStatus() {
        if (closing) return;
        // 画面上按鼠标侧键（后退/前进）时，mpv 通过脚本落标记，这里关闭播放器回到列表
        Path backFlag = java.nio.file.Paths.get(statusFile.toString() + ".back");
        if (Files.exists(backFlag)) {
            try {
                Files.deleteIfExists(backFlag);
            } catch (IOException ignored) {
            }
            closePlayer();
            return;
        }
        try {
            if (Files.isReadable(statusFile)) {
                String text = new String(Files.readAllBytes(statusFile), StandardCharsets.UTF_8).trim();
                String[] parts = text.split("\\s+");
                if (parts.length >= 4 && "S".equals(parts[0])) {
                    position = Double.parseDouble(parts[1]);
                    duration = Double.parseDouble(parts[2]);
                    paused = "1".equals(parts[3]);
                    if (parts.length >= 5) {
                        int playerVolume = (int) Math.round(Double.parseDouble(parts[4]));
                        if (!volume.getValueIsAdjusting()
                                && Math.abs(volume.getValue() - playerVolume) >= 1) {
                            volumeSynced = false;
                            volume.setValue(playerVolume);
                            volumeSynced = true;
                        }
                    }
                    if (parts.length >= 6 && !speedSynced) {
                        speed = Double.parseDouble(parts[5]);
                        speedSynced = true;
                        updateSpeedLabel();
                    }
                    // 播放到结尾时回到开头并暂停，窗口保留
                    boolean eof = parts.length >= 7 && "1".equals(parts[6]);
                    if (eof && !rewound) {
                        rewound = true;
                        send("seekabs 0");
                    } else if (!eof) {
                        rewound = false;
                    }
                    updateControls();
                }
            }
        } catch (Exception ignored) {
        }
        if (process != null && !process.isAlive() && !closing) {
            // 画面进程意外退出时先尝试原地重启一次，避免窗口直接消失
            if (restartCount < 1) {
                restartCount++;
                process = null;
                if (pollTimer != null) pollTimer.stop();
                playerStarted = false;
                pauseAtStart = paused;
                startAt = Math.max(0, position);
                startWithRetry(0);
            } else {
                closing = true;
                if (current == this) current = null;
                if (pollTimer != null) pollTimer.stop();
                dispose();
            }
        }
    }

    private void updateControls() {
        if (!dragging) {
            int value = duration > 0 ? (int) Math.round(position / duration * 1000) : 0;
            progress.setValue(Math.max(0, Math.min(1000, value)));
        }
        timeLabel.setText(format(position) + " / " + format(duration));
        playButton.setText(paused ? "播放" : "暂停");
    }

    private void seekTo(int x, int width) {
        if (duration <= 0 || width <= 0) return;
        double ratio = Math.max(0, Math.min(1, x / (double) width));
        position = ratio * duration;
        timeLabel.setText(format(position) + " / " + format(duration));
        progress.setValue((int) Math.round(ratio * 1000));
        send("seekabs " + String.format(java.util.Locale.US, "%.2f", position));
    }

    private void toggleFullScreen() {
        double resume = position;
        boolean target = !fullScreen;
        if (target) normalBounds = getBounds();
        // 切换装饰会让窗口重建、画布的窗口句柄失效，需要在新窗口上重新嵌入 mpv
        stopProcess();
        if (pollTimer != null) pollTimer.stop();
        playerStarted = false;
        startAt = resume;
        fullScreen = target;

        dispose();
        setUndecorated(target);
        current = this;
        if (target) {
            // 直接铺满屏幕，不依赖窗口管理器的全屏状态
            Rectangle screen = getGraphicsConfiguration().getBounds();
            setBounds(screen);
            setVisible(true);
            toFront();
            fullButton.setText("退出全屏");
        } else {
            if (normalBounds != null) setBounds(normalBounds);
            setVisible(true);
            toFront();
            fullButton.setText("全屏");
        }
        // 有些窗口管理器重建后不会补发 windowOpened，这里主动触发一次
        Timer starter = new Timer(250, e -> {
            closing = false;
            playerStarted = false;
            startPlayer();
        });
        starter.setRepeats(false);
        starter.start();
    }

    /** 只关掉 mpv 进程，窗口保留。 */
    private void stopProcess() {
        final Process target = process;
        process = null;
        if (target == null || !target.isAlive()) return;
        try {
            Files.write(cmdFile, "quit\n".getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException ignored) {
        }
        Thread thread = new Thread(() -> {
            try {
                if (!target.waitFor(500, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                    target.destroy();
                }
            } catch (InterruptedException ignored) {
                target.destroy();
            }
        }, "qingying-mpv-stop");
        thread.setDaemon(true);
        thread.start();
    }

    private void send(String command) {
        pending.add(command);
        flushCommands();
    }

    private synchronized void flushCommands() {
        if (pending.isEmpty()) return;
        StringBuilder builder = new StringBuilder();
        String line;
        while ((line = pending.poll()) != null) {
            builder.append(line).append('\n');
        }
        try {
            Files.write(cmdFile, builder.toString().getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException ignored) {
        }
    }

    private void closePlayer() {
        closing = true;
        if (pollTimer != null) pollTimer.stop();
        if (current == this) current = null;
        stopProcess();
        dispose();
    }

    @Override
    public void dispose() {
        closing = true;
        if (pollTimer != null) pollTimer.stop();
        if (current == this) current = null;
        try {
            Files.deleteIfExists(cmdFile);
            Files.deleteIfExists(statusFile);
            Files.deleteIfExists(java.nio.file.Paths.get(statusFile.toString() + ".back"));
        } catch (IOException ignored) {
        }
        super.dispose();
    }

    private static String format(double seconds) {
        long total = Math.max(0, Math.round(seconds));
        long hours = total / 3600;
        long minutes = (total % 3600) / 60;
        long secs = total % 60;
        if (hours > 0) {
            return String.format("%d:%02d:%02d", hours, minutes, secs);
        }
        return String.format("%02d:%02d", minutes, secs);
    }

    /** 取 AWT 画布对应的 X11 窗口号，供 mpv 嵌入渲染。 */
    private static long windowId(Component component) {
        try {
            Class<?> toolkitClass = Class.forName("sun.awt.X11.XToolkit");
            java.lang.reflect.Method targetToPeer =
                    toolkitClass.getDeclaredMethod("targetToPeer", Object.class);
            targetToPeer.setAccessible(true);
            Object peer = targetToPeer.invoke(null, component);
            if (peer == null) return -1;
            java.lang.reflect.Method getWindow =
                    Class.forName("sun.awt.X11.XBaseWindow").getMethod("getWindow");
            return (Long) getWindow.invoke(peer);
        } catch (Throwable ignored) {
            return -1;
        }
    }
}
