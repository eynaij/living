package qingying.desktop;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;

/** 所有本地数据：扫描目录、文件夹重命名/排序/置顶/层级、自建文件夹、收藏、播放记录、视频移动记录。 */
final class Store {

    static final String HISTORY = "history";
    static final String FAVORITES = "favorites";
    static final String FS_PREFIX = "fs:";
    static final String CUSTOM_PREFIX = "custom:";

    static final class CustomFolder {
        String id;
        String name;
        final List<String> videos = new ArrayList<>();

        String bucketId() {
            return CUSTOM_PREFIX + id;
        }
    }

    static final class HistoryItem {
        final String path;
        final long time;

        HistoryItem(String path, long time) {
            this.path = path;
            this.time = time;
        }
    }

    private static Store instance;

    private final Path file;
    private final Properties props = new Properties();

    static synchronized Store get() {
        if (instance == null) instance = new Store();
        return instance;
    }

    private Store() {
        String home = System.getProperty("user.home", ".");
        Path dir = Paths.get(home, ".config", "qingying");
        file = dir.resolve("qingying.properties");
        try {
            Files.createDirectories(dir);
            if (Files.exists(file)) {
                try (InputStream in = Files.newInputStream(file)) {
                    props.load(in);
                }
            }
        } catch (IOException ignored) {
        }
        if (props.isEmpty()) {
            seedRoots();
        }
        ensureHomeRoots();
    }

    /**
     * 每次启动增量补齐主目录下的可见文件夹。
     * 旧版本只登记了桌面、下载等少数目录，升级后用于把文档、图片等一并纳入；
     * 用户主动移出的目录记在 roots.removed 里，不再被加回来。
     */
    private void ensureHomeRoots() {
        String home = System.getProperty("user.home", ".");
        Path homePath = Paths.get(home);
        List<String> roots = list("roots");
        List<String> removed = list("roots.removed");
        boolean changed = false;
        try (java.nio.file.DirectoryStream<Path> stream = Files.newDirectoryStream(homePath)) {
            for (Path child : stream) {
                String name = child.getFileName() == null ? "" : child.getFileName().toString();
                if (name.isEmpty() || name.startsWith(".")) continue;
                if (!Files.isDirectory(child)) continue;
                String value = child.toAbsolutePath().toString();
                if (roots.contains(value) || removed.contains(value)) continue;
                roots.add(value);
                changed = true;
            }
        } catch (IOException ignored) {
        }
        if (changed) {
            Collections.sort(roots);
            setList("roots", roots);
            save();
        }
    }

    /** 首次运行把主目录下所有可见文件夹加入扫描范围（文档、下载、图片等一并包含）。 */
    private void seedRoots() {
        String home = System.getProperty("user.home", ".");
        Path homePath = Paths.get(home);
        List<String> roots = new ArrayList<>();
        try (java.nio.file.DirectoryStream<Path> stream = Files.newDirectoryStream(homePath)) {
            for (Path child : stream) {
                String name = child.getFileName() == null ? "" : child.getFileName().toString();
                if (name.isEmpty() || name.startsWith(".")) continue;
                if (!Files.isDirectory(child)) continue;
                roots.add(child.toAbsolutePath().toString());
            }
        } catch (IOException ignored) {
        }
        Collections.sort(roots);
        if (roots.isEmpty()) roots.add(home);
        setList("roots", roots);
        save();
    }

    // ---- 扫描根目录 ----
    List<String> roots() {
        return list("roots");
    }

    void addRoot(Path path) {
        List<String> roots = roots();
        String value = path.toString();
        List<String> removed = list("roots.removed");
        if (removed.remove(value)) {
            setList("roots.removed", removed);
        }
        if (!roots.contains(value)) {
            roots.add(value);
            setList("roots", roots);
            save();
        }
    }

    void removeRoot(String root) {
        List<String> roots = roots();
        if (roots.remove(root)) {
            setList("roots", roots);
            // 记下用户主动移出的目录，避免下次启动又被加回扫描范围
            List<String> removed = list("roots.removed");
            if (!removed.contains(root)) {
                removed.add(root);
                setList("roots.removed", removed);
            }
            save();
        }
    }

    // ---- 文件夹显示名 ----
    String displayName(String id, String fallback) {
        String custom = props.getProperty("name." + key(id));
        return custom == null || custom.isEmpty() ? fallback : custom;
    }

    boolean hasCustomName(String id) {
        String custom = props.getProperty("name." + key(id));
        return custom != null && !custom.isEmpty();
    }

    void rename(String id, String name) {
        if (name == null || name.trim().isEmpty()) return;
        props.setProperty("name." + key(id), name.trim());
        save();
    }

    void resetName(String id) {
        props.remove("name." + key(id));
        save();
    }

    // ---- 排序 ----
    List<String> order() {
        return list("order");
    }

    void saveOrder(List<String> ids) {
        setList("order", ids);
        save();
    }

    void removeFromOrder(String id) {
        List<String> ids = order();
        if (ids.remove(id)) {
            setList("order", ids);
            save();
        }
    }

    // ---- 置顶 ----
    boolean pinned(String id) {
        return "true".equals(props.getProperty("pin." + key(id)));
    }

    void togglePin(String id) {
        if (pinned(id)) props.remove("pin." + key(id));
        else props.setProperty("pin." + key(id), "true");
        save();
    }

    // ---- 层级 ----
    String parentOf(String id) {
        return props.getProperty("parent." + key(id));
    }

    Map<String, String> parents() {
        Map<String, String> result = new LinkedHashMap<>();
        for (String name : props.stringPropertyNames()) {
            if (!name.startsWith("parent.")) continue;
            String child = unkey(name.substring("parent.".length()));
            String parent = props.getProperty(name);
            if (child != null && parent != null && !parent.isEmpty()) result.put(child, parent);
        }
        return result;
    }

    boolean wouldCycle(String parent, String child) {
        if (parent == null || child == null || parent.equals(child)) return true;
        Map<String, String> parents = parents();
        String cursor = parent;
        int guard = 0;
        while (cursor != null && guard++ < 64) {
            if (cursor.equals(child)) return true;
            cursor = parents.get(cursor);
        }
        return false;
    }

    void setParent(String child, String parent) {
        props.setProperty("parent." + key(child), parent);
        save();
    }

    void clearParent(String child) {
        props.remove("parent." + key(child));
        save();
    }

    /** 删除文件夹时清掉它的层级、名称、排序与置顶，子文件夹自动回到顶层。 */
    void forgetFolder(String id) {
        props.remove("parent." + key(id));
        props.remove("name." + key(id));
        props.remove("pin." + key(id));
        removeFromOrder(id);
        for (Map.Entry<String, String> entry : new ArrayList<>(parents().entrySet())) {
            if (id.equals(entry.getValue())) props.remove("parent." + key(entry.getKey()));
        }
        save();
    }

    // ---- 自建文件夹 ----
    List<CustomFolder> customFolders() {
        List<CustomFolder> result = new ArrayList<>();
        List<String> ids = list("custom.ids");
        for (String id : ids) {
            CustomFolder folder = new CustomFolder();
            folder.id = id;
            folder.name = props.getProperty("custom." + id + ".name", "未命名");
            folder.videos.addAll(list("custom." + id + ".videos"));
            result.add(folder);
        }
        return result;
    }

    CustomFolder createCustom(String name) {
        CustomFolder folder = new CustomFolder();
        folder.id = "cf_" + UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        folder.name = name;
        List<String> ids = list("custom.ids");
        ids.add(folder.id);
        setList("custom.ids", ids);
        props.setProperty("custom." + folder.id + ".name", name);
        save();
        return folder;
    }

    void deleteCustom(String id) {
        List<String> ids = list("custom.ids");
        if (!ids.remove(id)) return;
        setList("custom.ids", ids);
        props.remove("custom." + id + ".name");
        props.remove("custom." + id + ".videos");
        forgetFolder(CUSTOM_PREFIX + id);
        save();
    }

    void addCustomVideos(String id, List<String> paths) {
        List<String> videos = list("custom." + id + ".videos");
        for (String path : paths) {
            if (!videos.contains(path)) videos.add(path);
        }
        setList("custom." + id + ".videos", videos);
        save();
    }

    void removeCustomVideo(String id, String path) {
        List<String> videos = list("custom." + id + ".videos");
        if (videos.remove(path)) {
            setList("custom." + id + ".videos", videos);
            save();
        }
    }

    CustomFolder findCustom(String bucketId) {
        if (bucketId == null || !bucketId.startsWith(CUSTOM_PREFIX)) return null;
        String id = bucketId.substring(CUSTOM_PREFIX.length());
        for (CustomFolder folder : customFolders()) {
            if (folder.id.equals(id)) return folder;
        }
        return null;
    }

    // ---- 视频移动记录 ----
    String overrideOf(String videoPath) {
        return props.getProperty("mv." + key(videoPath));
    }

    void setOverride(String videoPath, String targetId) {
        props.setProperty("mv." + key(videoPath), targetId);
        save();
    }

    void clearOverride(String videoPath) {
        props.remove("mv." + key(videoPath));
        save();
    }

    /** 所有被移动过的视频：视频路径 → 目标文件夹。 */
    Map<String, String> overrides() {
        Map<String, String> result = new LinkedHashMap<>();
        for (String name : props.stringPropertyNames()) {
            if (!name.startsWith("mv.")) continue;
            String path = unkey(name.substring("mv.".length()));
            String target = props.getProperty(name);
            if (path != null && target != null && !target.isEmpty()) result.put(path, target);
        }
        return result;
    }

    // ---- 收藏 ----
    List<String> favorites() {
        return list("favorites");
    }

    boolean isFavorite(String path) {
        return favorites().contains(path);
    }

    void toggleFavorite(String path) {
        List<String> list = favorites();
        if (!list.remove(path)) list.add(0, path);
        setList("favorites", list);
        save();
    }

    // ---- 播放记录 ----
    List<HistoryItem> history() {
        List<HistoryItem> result = new ArrayList<>();
        for (String raw : list("hist")) {
            int split = raw.lastIndexOf('\u0002');
            if (split <= 0) continue;
            try {
                result.add(new HistoryItem(raw.substring(0, split),
                        Long.parseLong(raw.substring(split + 1))));
            } catch (NumberFormatException ignored) {
            }
        }
        Collections.sort(result, (a, b) -> Long.compare(b.time, a.time));
        return result;
    }

    void recordPlay(String path) {
        List<String> raw = list("hist");
        raw.removeIf(item -> item.startsWith(path + "\u0002"));
        raw.add(0, path + "\u0002" + System.currentTimeMillis());
        while (raw.size() > 120) raw.remove(raw.size() - 1);
        setList("hist", raw);
        save();
    }

    void forgetPath(String path) {
        List<String> raw = list("hist");
        raw.removeIf(item -> item.startsWith(path + "\u0002"));
        setList("hist", raw);
        List<String> fav = favorites();
        if (fav.remove(path)) setList("favorites", fav);
        clearOverride(path);
        for (CustomFolder folder : customFolders()) {
            removeCustomVideo(folder.id, path);
        }
        save();
    }

    // ---- 底层读写 ----
    private List<String> list(String key) {
        String raw = props.getProperty(key, "");
        List<String> result = new ArrayList<>();
        if (raw.isEmpty()) return result;
        for (String item : raw.split("\u0001")) {
            if (!item.isEmpty()) result.add(item);
        }
        return result;
    }

    private void setList(String key, List<String> values) {
        props.setProperty(key, String.join("\u0001", values));
    }

    private String key(String value) {
        return Base64.getUrlEncoder().withoutPadding()
                .encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private String unkey(String value) {
        try {
            return new String(Base64.getUrlDecoder().decode(value), StandardCharsets.UTF_8);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /** 播放倍速，跨会话记住。 */
    double playerSpeed() {
        try {
            double value = Double.parseDouble(props.getProperty("player.speed", "1"));
            return value >= 0.25 && value <= 5 ? value : 1;
        } catch (NumberFormatException e) {
            return 1;
        }
    }

    void setPlayerSpeed(double value) {
        props.setProperty("player.speed", String.valueOf(value));
        save();
    }

    /** 界面缩放比例，0 表示跟随系统自动检测。 */
    double uiScale() {
        try {
            return Double.parseDouble(props.getProperty("ui.scale", "0"));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    void setUiScale(double value) {
        props.setProperty("ui.scale", value <= 0 ? "0" : String.valueOf(value));
        save();
    }

    synchronized void save() {
        try (OutputStream out = Files.newOutputStream(file)) {
            props.store(out, "qingying desktop");
        } catch (IOException ignored) {
        }
    }
}
