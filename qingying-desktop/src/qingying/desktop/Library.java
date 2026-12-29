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
    /** 磁盘上的目录父子关系：子目录 → 父目录（扫描时记录，用于还原层级）。 */
    private final Map<String, String> dirParents = new LinkedHashMap<>();
    /** 按磁盘层级推出的文件夹父子关系：folderId → 父 folderId。 */
    private Map<String, String> autoParents = new LinkedHashMap<>();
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
        dirParents.clear();
        autoParents = new LinkedHashMap<>();
        scannedFiles = 0;

        List<String> roots = store.roots();
        for (String root : roots) {
            Path path = Paths.get(root);
            if (Files.isDirectory(path)) walk(path, 0);
        }

        Map<String, String> manualParents = store.parents();
        // 需要显示的目录：含视频的目录，以及它到扫描根之间的所有上级目录（保证层级完整）
        Set<String> keep = new LinkedHashSet<>();
        for (Map.Entry<String, List<VideoItem>> entry : videosByDir.entrySet()) {
            if (entry.getValue().isEmpty()) continue;
            String cursor = entry.getKey();
            while (cursor != null && keep.add(cursor)) {
                cursor = dirParents.get(cursor);
            }
        }
        // 用户手动叠放时把空目录也当作父级保留
        for (Map.Entry<String, List<VideoItem>> entry : videosByDir.entrySet()) {
            if (entry.getValue().isEmpty()
                    && manualParents.containsValue(Store.FS_PREFIX + entry.getKey())) {
                keep.add(entry.getKey());
            }
        }

        for (String dir : keep) {
            List<VideoItem> videos = videosByDir.get(dir);
            if (videos == null) videos = new ArrayList<>();
            Folder folder = new Folder();
            folder.id = Store.FS_PREFIX + dir;
            folder.path = Paths.get(dir);
            folder.defaultName = folder.path.getFileName() == null
                    ? dir : folder.path.getFileName().toString();
            folder.name = store.displayName(folder.id, folder.defaultName);
            folder.count = videos.size();
            if (!videos.isEmpty()) folder.cover = videos.get(0).path;
            for (VideoItem item : videos) folder.bytes += item.size;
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

        // 按磁盘层级还原父子关系：取最近的、同样会被显示的上级目录
        for (String dir : keep) {
            String cursor = dirParents.get(dir);
            while (cursor != null) {
                if (keep.contains(cursor)) {
                    autoParents.put(Store.FS_PREFIX + dir, Store.FS_PREFIX + cursor);
                    break;
                }
                cursor = dirParents.get(cursor);
            }
        }

        // 子文件夹数量
        for (Folder folder : folders.values()) {
            String parentId = parentOf(folder.id);
            Folder parent = parentId == null ? null : folders.get(parentId);
            if (parent != null) parent.subfolders++;
        }
    }

    private void walk(Path dir, int depth) {
        if (depth > MAX_DEPTH || scannedFiles > MAX_FILES) return;
        String name = dir.getFileName() == null ? "" : dir.getFileName().toString();
        if (isSkipped(name)) return;

        List<VideoItem> videos = new ArrayList<>();
        List<Path> subdirs = new ArrayList<>();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path child : stream) {
                String childName = child.getFileName() == null ? "" : child.getFileName().toString();
                if (isSkipped(childName)) continue;
                if (Files.isDirectory(child)) {
                    subdirs.add(child);
                    dirParents.put(child.toString(), dir.toString());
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

    /** 隐藏目录、各种 *.dir 缓存目录、依赖目录都不扫描。 */
    private static boolean isSkipped(String name) {
        if (name.isEmpty()) return true;
        if (name.startsWith(".")) return true;
        if (name.toLowerCase(Locale.ROOT).endsWith(".dir")) return true;
        return name.equals("node_modules") || name.equals("lost+found");
    }

    /** 文件夹的实际父级：手动叠放优先，其次尊重「移出到顶层」，最后按磁盘层级。 */
    synchronized String parentOf(String id) {
        String manual = store.parentOf(id);
        if (manual != null && !manual.isEmpty()) return manual;
        if (store.forcedTop(id)) return null;
        return autoParents.get(id);
    }

    /** 判断把 child 移入 parent 会不会成环（包含磁盘层级与手动层级）。 */
    synchronized boolean wouldCycle(String child, String parent) {
        String cursor = parent;
        int guard = 0;
        while (cursor != null && guard++ < 64) {
            if (cursor.equals(child)) return true;
            cursor = parentOf(cursor);
        }
        return false;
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

        Folder history = folder(Store.HISTORY);
        history.subfolders = 0;
        result.add(history);

        Folder favorites = folder(Store.FAVORITES);
        favorites.subfolders = 0;
        result.add(favorites);

        Set<String> added = new LinkedHashSet<>();
        for (String id : store.order()) {
            Folder folder = folders.get(id);
            if (folder != null && parentOf(id) == null && added.add(id)) result.add(folder);
        }
        for (Map.Entry<String, Folder> entry : folders.entrySet()) {
            String id = entry.getKey();
            if (store.pinned(id) && parentOf(id) == null && added.add(id)) {
                result.add(entry.getValue());
            }
        }
        for (Map.Entry<String, Folder> entry : folders.entrySet()) {
            String id = entry.getKey();
            if (parentOf(id) == null && added.add(id)) result.add(entry.getValue());
        }
        return result;
    }

    /** 某个文件夹下的子文件夹。 */
    synchronized List<Folder> childFolders(String parentId) {
        List<Folder> result = new ArrayList<>();
        List<String> order = store.order();
        for (Map.Entry<String, Folder> entry : folders.entrySet()) {
            String parent = parentOf(entry.getKey());
            if (parent != null && parent.equals(parentId)) result.add(entry.getValue());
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
