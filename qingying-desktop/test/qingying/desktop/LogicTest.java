package qingying.desktop;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

/** 无界面逻辑自测：扫描、嵌套、排序、移动、恢复。用临时 HOME 运行，不碰真实数据。 */
public final class LogicTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) throws Exception {
        Path home = Paths.get(System.getProperty("user.home"));
        Path root = home.resolve("Videos");
        Files.createDirectories(root.resolve("旅行"));
        Files.createDirectories(root.resolve("工作"));
        Files.write(root.resolve("a.mp4"), new byte[]{1});
        Files.write(root.resolve("b.mkv"), new byte[]{1});
        Files.write(root.resolve("旅行").resolve("海边.mp4"), new byte[]{1});
        Files.write(root.resolve("工作").resolve("会议.mp4"), new byte[]{1});
        Files.write(root.resolve("笔记.txt"), new byte[]{1});

        Store store = Store.get();
        store.addRoot(root);
        Library library = Library.get();
        library.refresh();

        String rootId = Store.FS_PREFIX + root;
        String travelId = Store.FS_PREFIX + root.resolve("旅行");
        String workId = Store.FS_PREFIX + root.resolve("工作");

        check("扫描到根文件夹", library.folder(rootId) != null);
        check("根文件夹含 2 个视频", library.folder(rootId).count == 2);
        check("旅行文件夹含 1 个视频", library.folder(travelId).count == 1);
        check("txt 不算视频", library.videos(rootId).stream().noneMatch(v -> v.name.endsWith(".txt")));
        check("顶层包含三个文件夹", library.topFolders().size() == 5); // 最近播放 + 收藏 + 3

        // 嵌套：旅行 → 工作
        check("可以嵌套", !store.wouldCycle(workId, travelId));
        store.setParent(travelId, workId);
        library.refresh();
        check("嵌套后不在顶层", library.topFolders().stream().noneMatch(f -> f.id.equals(travelId)));
        check("子文件夹能列出", library.childFolders(workId).size() == 1);
        check("父文件夹统计到子文件夹", library.folder(workId).subfolders == 1);
        check("不能循环嵌套", store.wouldCycle(travelId, workId));

        // 重命名与恢复
        store.rename(travelId, "我的旅行");
        library.refresh();
        check("重命名生效", "我的旅行".equals(library.folder(travelId).name));
        store.resetName(travelId);
        library.refresh();
        check("恢复原名", "旅行".equals(library.folder(travelId).name));

        // 视频移动：根目录的 a.mp4 移动到工作
        String a = root.resolve("a.mp4").toString();
        store.setOverride(a, workId);
        library.refresh();
        check("原文件夹不再显示被移走的视频",
                library.videos(rootId).stream().noneMatch(v -> v.path.equals(a)));
        check("目标文件夹能读到覆盖的视频", library.videos(workId).stream().anyMatch(v -> v.path.equals(a)));
        store.clearOverride(a);
        library.refresh();
        check("恢复后回到原文件夹", library.videos(rootId).stream().anyMatch(v -> v.path.equals(a)));

        // 自建文件夹
        Store.CustomFolder custom = store.createCustom("稍后看");
        store.addCustomVideos(custom.id, Arrays.asList(a));
        library.refresh();
        check("自建文件夹统计到视频", library.folder(custom.bucketId()).count == 1);
        store.deleteCustom(custom.id);
        library.refresh();
        check("删除自建文件夹", library.folder(custom.bucketId()) == null);

        // 排序
        store.saveOrder(Arrays.asList(workId, rootId));
        List<String> order = store.order();
        check("排序保存成功", order.size() == 2 && order.get(0).equals(workId));

        // 收藏与历史
        store.toggleFavorite(a);
        check("收藏生效", store.isFavorite(a));
        store.toggleFavorite(a);
        check("取消收藏生效", !store.isFavorite(a));
        store.recordPlay(a);
        check("播放记录生效", store.history().size() == 1);

        // 清理层级改名，避免影响后续手工测试
        store.clearParent(travelId);
        store.removeFromOrder(workId);
        store.removeFromOrder(rootId);

        System.out.println("PASS=" + passed + " FAIL=" + failed);
        if (failed > 0) System.exit(1);
    }

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("OK   " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }
}
