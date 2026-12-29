package qingying.desktop;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** 扫描本机视频目录，组装文件夹树与视频清单（只在内存里算，不改动真实文件）。 */
final class Library {

    private static final Set<String> EXTS = new HashSet<>(java.util.Arrays.asList(
            "mp4", "mkv", "avi", "mov", "wmv", "flv", "webm", "m4v", "ts", "m2ts",
            "mpg", "mpeg", "3gp", "rmvb", "rm", "asf", "ogv"));

    private static final int MAX_DEPTH = 6;
    private static final int MAX_FILES = 200000;

    static final class Folder {
        String id;
        Path path;
        String defaultName;
        String name;
        boolean custom;
        int count;
        int subfolders;
        String cover;
        long bytes;
        long modified;
    }

    static final class VideoItem {
        String path;
        String name;
        long size;
        long modified;

        String key() {
            return path;
        }
    }

    private static Library instance;

    private final Store store = Store.get();
    private Map<String, Folder> folders = new LinkedHashMap<>();
    private final Map<String, List<VideoItem>> videosByDir = new LinkedHashMap<>();
    private int scannedFiles = 0;

    static synchronized Library get() {
        if (instance == null) instance = new Library();
        return instance;
    }

    private Library() { }

    static boolean isVideo(Path path) {
        String name = path.getFileName().toString().toLowerCase(Locale.ROOT);
        int dot = name.lastIndexOf('.');
        return dot > 0 && EXTS.contains(name.substring(dot + 1));
    }

    static String title(String fileName) {
        int dot = fileName.lastIndexOf('.');
        return dot > 0 ? fileName.substring(0, dot) : fileName;
    }

    /** 重新扫描磁盘并重建文件夹索引，数据变化后调用。 */
    synchronized void refresh() {
        folders = new LinkedHashMap<>();
        videosByDir.clear();
        scannedFiles = 0;

        List<String> roots = store.roots();
        for (String root : roots) {
            Path path = Paths.get(root);
            if (Files.isDirectory(path)) walk(path, 0);
        }

        Map<String, String> parents = store.parents();
        // 真实文件夹：有直属视频，或被其它文件夹当作父级
        for (Map.Entry<String, List<VideoItem>> entry : videosByDir.entrySet()) {
            String dir = entry.getKey();
            if (entry.getValue().isEmpty() && !parents.containsValue(Store.FS_PREFIX + dir)) continue;
            Folder folder = new Folder();
            folder.id = Store.FS_PREFIX + dir;
            folder.path = Paths.get(dir);
            folder.defaultName = folder.path.getFileName() == null
                    ? dir : folder.path.getFileName().toString();
            folder.name = store.displayName(folder.id, folder.defaultName);
            folder.count = entry.getValue().size();
            if (!entry.getValue().isEmpty()) {
                folder.cover = entry.getValue().get(0).path;
            }
            for (VideoItem item : entry.getValue()) folder.bytes += item.size;
            folders.put(folder.id, folder);
        }

        // 自建文件夹
        for (Store.CustomFolder custom : store.customFolders()) {
            Folder folder = new Folder();
            folder.id = custom.bucketId();
            folder.custom = true;
            folder.defaultName = custom.name;
            folder.name = store.displayName(folder.id, custom.name);
            for (String path : custom.videos) {
                if (Files.isRegularFile(Paths.get(path))) {
                    folder.count++;
                    if (folder.cover == null) folder.cover = path;
                }
            }
            folders.put(folder.id, folder);
        }

        // 子文件夹数量
        for (Map.Entry<String, String> entry : parents.entrySet()) {
            Folder parent = folders.get(entry.getValue());
            if (parent != null) parent.subfolders++;
        }
    }

    private void walk(Path dir, int depth) {
        if (depth > MAX_DEPTH || scannedFiles > MAX_FILES) return;
        String name = dir.getFileName() == null ? "" : dir.getFileName().toString();
        if (name.startsWith(".") || name.equals("node_modules") || name.equals("lost+found")) return;

        List<VideoItem> videos = new ArrayList<>();
        List<Path> subdirs = new ArrayList<>();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path child : stream) {
                if (Files.isDirectory(child)) {
                    subdirs.add(child);
                } else if (isVideo(child)) {
                    VideoItem item = new VideoItem();
                    item.path = child.toString();
                    item.name = child.getFileName().toString();
                    try {
                        item.size = Files.size(child);
                        item.modified = Files.getLastModifiedTime(child).toMillis();
                    } catch (IOException ignored) {
                    }
                    videos.add(item);
                    scannedFiles++;
                }
            }
        } catch (IOException ignored) {
            return;
        }
        videos.sort(Comparator.comparing((VideoItem item) -> item.name.toLowerCase(Locale.ROOT)));
        videosByDir.put(dir.toString(), videos);
        for (Path child : subdirs) walk(child, depth + 1);
    }

    synchronized Map<String, Folder> folders() {
        return folders;
    }

    synchronized Folder folder(String id) {
        if (Store.HISTORY.equals(id)) {
            Folder folder = new Folder();
            folder.id = Store.HISTORY;
            folder.defaultName = "最近播放";
            folder.name = "最近播放";
            folder.count = store.history().size();
            if (!store.history().isEmpty()) folder.cover = store.history().get(0).path;
            return folder;
        }
        if (Store.FAVORITES.equals(id)) {
            Folder folder = new Folder();
            folder.id = Store.FAVORITES;
            folder.defaultName = "我的收藏";
            folder.name = "我的收藏";
            folder.count = store.favorites().size();
            if (!store.favorites().isEmpty()) folder.cover = store.favorites().get(0);
            return folder;
        }
        return folders.get(id);
    }

    /** 顶层文件夹：最近播放、收藏固定在最前，其余按拖动顺序、置顶优先。 */
    synchronized List<Folder> topFolders() {
        List<Folder> result = new ArrayList<>();
        Map<String, String> parents = store.parents();

        Folder history = folder(Store.HISTORY);
        history.subfolders = 0;
        result.add(history);

        Folder favorites = folder(Store.FAVORITES);
        favorites.subfolders = 0;
        result.add(favorites);

        Set<String> added = new LinkedHashSet<>();
        for (String id : store.order()) {
            Folder folder = folders.get(id);
            if (folder != null && !parents.containsKey(id) && added.add(id)) result.add(folder);
        }
        for (Map.Entry<String, Folder> entry : folders.entrySet()) {
            String id = entry.getKey();
            if (store.pinned(id) && !parents.containsKey(id) && added.add(id)) {
                result.add(entry.getValue());
            }
        }
        for (Map.Entry<String, Folder> entry : folders.entrySet()) {
            String id = entry.getKey();
            if (!parents.containsKey(id) && added.add(id)) result.add(entry.getValue());
        }
        return result;
    }

    /** 某个文件夹下的子文件夹。 */
    synchronized List<Folder> childFolders(String parentId) {
        List<Folder> result = new ArrayList<>();
        List<String> order = store.order();
        for (Map.Entry<String, String> entry : store.parents().entrySet()) {
            if (!entry.getValue().equals(parentId)) continue;
            Folder folder = folders.get(entry.getKey());
            if (folder != null) result.add(folder);
        }
        result.sort(Comparator.comparingInt(folder -> {
            int index = order.indexOf(folder.id);
            return index < 0 ? Integer.MAX_VALUE : index;
        }));
        return result;
    }

    /** 文件夹里的视频；被移动到别处的视频不会出现在原文件夹。 */
    synchronized List<VideoItem> videos(String bucketId) {
        List<VideoItem> result = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        if (Store.HISTORY.equals(bucketId)) {
            for (Store.HistoryItem item : store.history()) {
                if (seen.add(item.path)) result.add(item(item.path));
            }
            return result;
        }
        if (Store.FAVORITES.equals(bucketId)) {
            for (String path : store.favorites()) {
                if (seen.add(path)) result.add(item(path));
            }
            return result;
        }
        if (bucketId.startsWith(Store.CUSTOM_PREFIX)) {
            Store.CustomFolder custom = store.findCustom(bucketId);
            if (custom == null) return result;
            for (String path : custom.videos) {
                if (!Files.isRegularFile(Paths.get(path))) continue;
                String target = store.overrideOf(path);
                if (target != null && !target.equals(bucketId)) continue;
                if (seen.add(path)) result.add(item(path));
            }
            List<VideoItem> sorted = new ArrayList<>(result);
            sorted.sort(Comparator.comparing((VideoItem v) -> v.name.toLowerCase(Locale.ROOT)));
            return sorted;
        }
        if (!bucketId.startsWith(Store.FS_PREFIX)) return result;
        String dir = bucketId.substring(Store.FS_PREFIX.length());
        List<VideoItem> source = videosByDir.get(dir);
        if (source != null) {
            for (VideoItem video : source) {
                String target = store.overrideOf(video.path);
                if (target != null && !target.equals(bucketId)) continue;
                if (seen.add(video.path)) result.add(video);
            }
        }
        // 被从别的目录移动进来的视频也要出现在这里
        for (Map.Entry<String, String> entry : store.overrides().entrySet()) {
            if (!entry.getValue().equals(bucketId)) continue;
            String path = entry.getKey();
            if (seen.contains(path) || !Files.isRegularFile(Paths.get(path))) continue;
            if (seen.add(path)) result.add(item(path));
        }
        return result;
    }

    private VideoItem item(String path) {
        VideoItem item = new VideoItem();
        item.path = path;
        Path file = Paths.get(path);
        item.name = file.getFileName() == null ? path : file.getFileName().toString();
        try {
            item.size = Files.size(file);
            item.modified = Files.getLastModifiedTime(file).toMillis();
        } catch (IOException ignored) {
        }
        return item;
    }
}
