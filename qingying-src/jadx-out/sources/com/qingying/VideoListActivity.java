package com.qingying;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.qingying.CustomFolders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.ToIntFunction;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public class VideoListActivity extends Activity {
    private VideoAdapter adapter;
    private TextView addBtn;
    private String bucketId;
    private LinearLayout childrenHeader;
    private TextView countView;
    private boolean customMode;
    private TextView emptyText;
    private String folderTitle;
    private final List<Video> videos = new ArrayList();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private String customId = "";

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public class VideoAdapter extends BaseAdapter {
        private VideoAdapter() {
        }

        public /* synthetic */ void lambda$getView$0(Video video, TextView textView, View view) {
            updateStar(textView, FavoritesStore.toggle(VideoListActivity.this, video.id));
        }

        private void updateStar(TextView textView, boolean z) {
            String str;
            int i;
            if (z) {
                str = "★";
            } else {
                str = "☆";
            }
            textView.setText(str);
            if (z) {
                i = -15419226;
            } else {
                i = -4602161;
            }
            textView.setTextColor(i);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return VideoListActivity.this.videos.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return VideoListActivity.this.videos.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int i2;
            if (view == null) {
                view = VideoListActivity.this.getLayoutInflater().inflate(R.layout.row_video, viewGroup, false);
            }
            Video video = (Video) VideoListActivity.this.videos.get(i);
            ((TextView) view.findViewById(R.id.name)).setText(video.name);
            TextView textView = (TextView) view.findViewById(R.id.duration);
            if (video.durationMs > 0) {
                textView.setVisibility(0);
                textView.setText(Fmt.duration(video.durationMs));
            } else {
                textView.setVisibility(8);
            }
            if ("__history__".equals(VideoListActivity.this.bucketId)) {
                long[] info = PlayHistoryStore.info(VideoListActivity.this, video.id);
                if (info != null) {
                    long j = info[1];
                    if (j > 0) {
                        i2 = (int) ((info[0] * 100) / j);
                    } else {
                        i2 = 0;
                    }
                    ((TextView) view.findViewById(R.id.meta)).setText("观看到 " + Fmt.duration(info[0]) + " · 已看 " + i2 + "%");
                } else {
                    ((TextView) view.findViewById(R.id.meta)).setText(Fmt.size(video.size));
                }
            } else {
                String size = Fmt.size(video.size);
                if (VideoFolders.targetOf(VideoListActivity.this, video.id) != null) {
                    size = size + " · 已移动";
                }
                ((TextView) view.findViewById(R.id.meta)).setText(size);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.star);
            updateStar(textView2, FavoritesStore.isFavorite(VideoListActivity.this, video.id));
            textView2.setOnClickListener(new k(this, video, textView2, 1));
            ThumbLoader.load(VideoListActivity.this, (ImageView) view.findViewById(R.id.thumb), video.id);
            return view;
        }

        public /* synthetic */ VideoAdapter(VideoListActivity videoListActivity, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private List<Folder> childFoldersOf(String str) {
        boolean z;
        Folder folder;
        Map<String, String> map = FolderParents.map(this);
        Iterator<String> it = map.values().iterator();
        while (true) {
            if (it.hasNext()) {
                String next = it.next();
                if (str != null && str.equals(next)) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (!z) {
            return arrayList;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Folder folder2 : VideoStore.effectiveFolders(this)) {
            Folder folder3 = new Folder();
            folder3.bucketId = folder2.bucketId;
            folder3.defaultName = folder2.defaultName;
            String str2 = FolderNames.get(this, folder2.bucketId);
            if (str2.isEmpty()) {
                str2 = folder2.defaultName;
            }
            folder3.name = str2;
            folder3.count = folder2.count;
            folder3.totalMs = folder2.totalMs;
            folder3.coverId = folder2.coverId;
            linkedHashMap.put(folder3.bucketId, folder3);
        }
        for (CustomFolders.CustomFolder customFolder : CustomFolders.list(this)) {
            Folder folder4 = new Folder();
            String bucketId = customFolder.bucketId();
            folder4.bucketId = bucketId;
            folder4.defaultName = customFolder.name;
            String str3 = FolderNames.get(this, bucketId);
            if (str3.isEmpty()) {
                str3 = customFolder.name;
            }
            folder4.name = str3;
            folder4.custom = true;
            folder4.coverId = -1L;
            Iterator<String> it2 = customFolder.videoIds.iterator();
            while (it2.hasNext()) {
                try {
                    long parseLong = Long.parseLong(it2.next());
                    String targetOf = VideoFolders.targetOf(this, parseLong);
                    if (targetOf == null || targetOf.equals(folder4.bucketId)) {
                        folder4.count++;
                        if (folder4.coverId <= 0) {
                            folder4.coverId = parseLong;
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
            linkedHashMap.put(folder4.bucketId, folder4);
        }
        for (Folder folder5 : linkedHashMap.values()) {
            String str4 = map.get(folder5.bucketId);
            if (str != null && str.equals(str4)) {
                arrayList.add(folder5);
            }
        }
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            String str5 = map.get(((Folder) it3.next()).bucketId);
            if (str5 != null && (folder = (Folder) linkedHashMap.get(str5)) != null) {
                folder.subfolders++;
            }
        }
        final List<String> list = FolderOrder.get(this);
        arrayList.sort(Comparator.comparingInt(new ToIntFunction() { // from class: com.qingying.r0
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                int lambda$childFoldersOf$6;
                lambda$childFoldersOf$6 = VideoListActivity.lambda$childFoldersOf$6(list, (Folder) obj);
                return lambda$childFoldersOf$6;
            }
        }));
        return arrayList;
    }

    private void confirmDeleteChildFolder(final Folder folder) {
        new AlertDialog.Builder(this).setTitle("删除文件夹").setMessage("确定删除自建文件夹「" + folder.name + "」吗？其中的子文件夹会移到顶层，不会删除手机里的视频。").setPositiveButton("删除", new DialogInterface.OnClickListener() { // from class: com.qingying.u0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                VideoListActivity.this.lambda$confirmDeleteChildFolder$11(folder, dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    private int dp(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    public static /* synthetic */ int lambda$childFoldersOf$6(List list, Folder folder) {
        int indexOf = list.indexOf(folder.bucketId);
        if (indexOf < 0) {
            return Integer.MAX_VALUE;
        }
        return indexOf;
    }

    public /* synthetic */ void lambda$confirmDeleteChildFolder$11(Folder folder, DialogInterface dialogInterface, int i) {
        CustomFolders.delete(this, CustomFolders.idOf(folder.bucketId));
        FolderOrder.remove(this, folder.bucketId);
        FolderParents.deleteFolder(this, folder.bucketId);
        FolderNames.set(this, folder.bucketId, null);
        Toast.makeText(this, "已删除文件夹「" + folder.name + "」", 0).show();
        loadVideos();
    }

    public /* synthetic */ void lambda$loadVideos$4(List list, List list2) {
        String str;
        int i;
        this.videos.clear();
        renderChildren(list);
        this.videos.addAll(list2);
        this.adapter.notifyDataSetChanged();
        TextView textView = this.countView;
        StringBuilder sb = new StringBuilder();
        sb.append(this.videos.size());
        sb.append(" 个视频");
        if (list.isEmpty()) {
            str = "";
        } else {
            str = " · " + list.size() + " 个子文件夹";
        }
        sb.append(str);
        textView.setText(sb.toString());
        TextView textView2 = this.emptyText;
        if (this.videos.isEmpty() && list.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        textView2.setVisibility(i);
    }

    public /* synthetic */ void lambda$loadVideos$5() {
        runOnUiThread(new j0(this, childFoldersOf(this.bucketId), VideoStore.queryVideos(this, this.bucketId), 2));
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        showAddVideosDialog();
    }

    public /* synthetic */ void lambda$onCreate$2(ListView listView, AdapterView adapterView, View view, int i, long j) {
        int headerViewsCount = i - listView.getHeaderViewsCount();
        if (headerViewsCount >= 0 && headerViewsCount < this.videos.size()) {
            Video video = this.videos.get(headerViewsCount);
            Intent intent = new Intent(this, (Class<?>) PlayerActivity.class);
            intent.putExtra("id", video.id);
            intent.putExtra("name", video.name);
            intent.putExtra("bucketId", this.bucketId);
            if ("__history__".equals(this.bucketId)) {
                intent.putExtra("startMs", PlayHistoryStore.position(this, video.id));
            }
            startActivity(intent);
        }
    }

    public /* synthetic */ boolean lambda$onCreate$3(ListView listView, AdapterView adapterView, View view, int i, long j) {
        int headerViewsCount = i - listView.getHeaderViewsCount();
        if (headerViewsCount >= 0 && headerViewsCount < this.videos.size()) {
            showVideoActions(this.videos.get(headerViewsCount));
            return true;
        }
        return false;
    }

    public /* synthetic */ void lambda$renderChildren$7(Folder folder, View view) {
        Intent intent = new Intent(this, (Class<?>) VideoListActivity.class);
        intent.putExtra("bucketId", folder.bucketId);
        intent.putExtra("bucketName", folder.name);
        startActivity(intent);
    }

    public /* synthetic */ boolean lambda$renderChildren$8(Folder folder, View view) {
        showChildFolderMenu(folder);
        return true;
    }

    public static /* synthetic */ void lambda$showAddVideosDialog$12(boolean[] zArr, DialogInterface dialogInterface, int i, boolean z) {
        zArr[i] = z;
    }

    public /* synthetic */ void lambda$showAddVideosDialog$13(boolean[] zArr, List list, DialogInterface dialogInterface, int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                arrayList.add(String.valueOf(((Video) list.get(i2)).id));
            }
        }
        if (arrayList.isEmpty()) {
            Toast.makeText(this, "还没有选择视频", 0).show();
            return;
        }
        if (CustomFolders.addVideos(this, this.customId, arrayList)) {
            Toast.makeText(this, "已添加 " + arrayList.size() + " 个视频", 0).show();
            loadVideos();
            return;
        }
        Toast.makeText(this, "所选视频已在文件夹中", 0).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean[], java.io.Serializable] */
    public /* synthetic */ void lambda$showAddVideosDialog$14(List list) {
        String str;
        if (isFinishing()) {
            return;
        }
        if (list.isEmpty()) {
            new AlertDialog.Builder(this).setTitle("没有可添加的视频").setMessage("手机里的视频都已经在这个文件夹中，或暂未找到本地视频。").setPositiveButton("知道了", (DialogInterface.OnClickListener) null).show();
            return;
        }
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            Video video = (Video) list.get(i);
            String str2 = video.folderName;
            if (str2 != null && !str2.isEmpty()) {
                str = "[" + video.folderName + "] ";
            } else {
                str = "";
            }
            strArr[i] = str + video.name;
        }
        final ?? r2 = new boolean[list.size()];
        new AlertDialog.Builder(this).setTitle("添加视频到「" + this.folderTitle + "」").setMultiChoiceItems(strArr, (boolean[]) r2, new DialogInterface.OnMultiChoiceClickListener() { // from class: com.qingying.t0
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public final void onClick(DialogInterface dialogInterface, int i2, boolean z) {
                VideoListActivity.lambda$showAddVideosDialog$12(r2, dialogInterface, i2, z);
            }
        }).setPositiveButton("添加", new d(this, r2, list, 5)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    public /* synthetic */ void lambda$showAddVideosDialog$15() {
        List<Video> queryAllVideos = VideoStore.queryAllVideos(this);
        HashSet hashSet = new HashSet();
        CustomFolders.CustomFolder find = CustomFolders.find(this, this.bucketId);
        if (find != null) {
            hashSet.addAll(find.videoIds);
        }
        ArrayList arrayList = new ArrayList();
        for (Video video : queryAllVideos) {
            if (!hashSet.contains(String.valueOf(video.id))) {
                arrayList.add(video);
            }
        }
        runOnUiThread(new p0(this, arrayList, 2));
    }

    public /* synthetic */ void lambda$showChildFolderMenu$9(List list, Folder folder, DialogInterface dialogInterface, int i) {
        int intValue = ((Integer) list.get(i)).intValue();
        if (intValue == 0) {
            FolderParents.clear(this, folder.bucketId);
            Toast.makeText(this, "已把「" + folder.name + "」移出到顶层", 0).show();
            loadVideos();
            return;
        }
        if (intValue == 1) {
            showChildRenameDialog(folder);
            return;
        }
        if (intValue == 2) {
            FolderNames.set(this, folder.bucketId, null);
            Toast.makeText(this, "已恢复原文件夹名", 0).show();
            loadVideos();
        } else if (intValue == 3) {
            confirmDeleteChildFolder(folder);
        }
    }

    public /* synthetic */ void lambda$showChildRenameDialog$10(EditText editText, Folder folder, AlertDialog alertDialog, View view) {
        String trim = editText.getText().toString().replaceAll("\\s+", " ").trim();
        if (trim.isEmpty()) {
            editText.setError("名称不能为空");
            return;
        }
        if (trim.length() > 24) {
            editText.setError("名称最多 24 个字");
            return;
        }
        FolderNames.set(this, folder.bucketId, trim);
        alertDialog.dismiss();
        Toast.makeText(this, "已重命名为「" + trim + "」", 0).show();
        loadVideos();
    }

    public /* synthetic */ void lambda$showMoveDialog$17(List list, Video video, List list2, DialogInterface dialogInterface, int i) {
        if (i == list.size() - 1) {
            showNewFolderThenMove(video);
        } else {
            moveVideo(video, (Folder) list2.get(i));
        }
    }

    public /* synthetic */ void lambda$showMoveDialog$18(List list, final Video video, final List list2) {
        if (isFinishing()) {
            return;
        }
        final ArrayList arrayList = new ArrayList(list);
        arrayList.add("＋ 新建文件夹…");
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(this).setTitle("移动「" + video.name + "」到").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.qingying.s0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                VideoListActivity.this.lambda$showMoveDialog$17(arrayList, video, list2, dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null);
        if (list2.isEmpty()) {
            negativeButton.setMessage("暂时没有其他文件夹可选，可以新建一个文件夹，视频会立即移过去。");
        }
        negativeButton.show();
    }

    public /* synthetic */ void lambda$showMoveDialog$19(final Video video) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        String targetOf = VideoFolders.targetOf(this, video.id);
        if (targetOf == null) {
            targetOf = video.bucketId;
        }
        for (Folder folder : VideoStore.effectiveFolders(this)) {
            if (!folder.bucketId.equals(targetOf) && !folder.bucketId.equals(this.bucketId)) {
                String str = FolderNames.get(this, folder.bucketId);
                if (str.isEmpty()) {
                    str = folder.defaultName;
                }
                folder.name = str;
                arrayList.add(folder);
                arrayList2.add(folder.name + " · " + folder.count + " 个视频");
            }
        }
        for (CustomFolders.CustomFolder customFolder : CustomFolders.list(this)) {
            if (!customFolder.bucketId().equals(targetOf) && !customFolder.bucketId().equals(this.bucketId)) {
                Folder folder2 = new Folder();
                String bucketId = customFolder.bucketId();
                folder2.bucketId = bucketId;
                folder2.defaultName = customFolder.name;
                String str2 = FolderNames.get(this, bucketId);
                if (str2.isEmpty()) {
                    str2 = customFolder.name;
                }
                folder2.name = str2;
                folder2.custom = true;
                arrayList.add(folder2);
                arrayList2.add("自建 · " + folder2.name + " · " + customFolder.videoIds.size() + " 个视频");
            }
        }
        runOnUiThread(new Runnable() { // from class: com.qingying.k0
            @Override // java.lang.Runnable
            public final void run() {
                VideoListActivity.this.lambda$showMoveDialog$18(arrayList2, video, arrayList);
            }
        });
    }

    public /* synthetic */ void lambda$showNewFolderThenMove$20(DialogInterface dialogInterface, int i) {
        startActivity(new Intent(this, (Class<?>) MemberActivity.class));
    }

    public /* synthetic */ void lambda$showNewFolderThenMove$21(EditText editText, AlertDialog alertDialog, Video video, View view) {
        String trim = editText.getText().toString().replaceAll("\\s+", " ").trim();
        if (trim.isEmpty()) {
            editText.setError("名称不能为空");
            return;
        }
        if (trim.length() > 24) {
            editText.setError("名称最多 24 个字");
            return;
        }
        CustomFolders.CustomFolder create = CustomFolders.create(this, trim);
        FolderOrder.moveToFront(this, create.bucketId());
        Folder folder = new Folder();
        folder.bucketId = create.bucketId();
        String str = create.name;
        folder.defaultName = str;
        folder.name = str;
        folder.custom = true;
        alertDialog.dismiss();
        moveVideo(video, folder);
    }

    public /* synthetic */ void lambda$showVideoActions$16(List list, Video video, DialogInterface dialogInterface, int i) {
        int intValue = ((Integer) list.get(i)).intValue();
        if (intValue == 0) {
            if (!MemberStore.isActive(this)) {
                MemberGate.show(this, "把视频移动到其他文件夹");
                return;
            } else {
                showMoveDialog(video);
                return;
            }
        }
        if (intValue == 1) {
            CustomFolders.removeVideo(this, this.customId, String.valueOf(video.id));
            String targetOf = VideoFolders.targetOf(this, video.id);
            String str = this.bucketId;
            if (str != null && str.equals(targetOf)) {
                VideoFolders.clearOverride(this, video.id);
            }
            Toast.makeText(this, "已移出「" + video.name + "」", 0).show();
            loadVideos();
            return;
        }
        if (intValue == 2) {
            String targetOf2 = VideoFolders.targetOf(this, video.id);
            if (targetOf2 != null && targetOf2.startsWith("__custom__")) {
                CustomFolders.removeVideo(this, CustomFolders.idOf(targetOf2), String.valueOf(video.id));
            }
            VideoFolders.clearOverride(this, video.id);
            Toast.makeText(this, "已恢复到原文件夹", 0).show();
            loadVideos();
        }
    }

    private void loadVideos() {
        this.executor.execute(new l0(this, 1));
    }

    private void moveVideo(Video video, Folder folder) {
        String valueOf = String.valueOf(video.id);
        String str = folder.bucketId;
        boolean startsWith = str.startsWith("__custom__");
        VideoFolders.setOverride(this, video.id, str, folder.defaultName);
        for (CustomFolders.CustomFolder customFolder : CustomFolders.list(this)) {
            if (!startsWith || !customFolder.bucketId().equals(str)) {
                CustomFolders.removeVideo(this, customFolder.id, valueOf);
            }
        }
        if (startsWith) {
            CustomFolders.addVideos(this, CustomFolders.idOf(str), Collections.singletonList(valueOf));
        }
        String str2 = folder.name;
        String str3 = FolderNames.get(this, str);
        if (!str3.isEmpty()) {
            str2 = str3;
        }
        Toast.makeText(this, "已移动到「" + str2 + "」", 0).show();
        loadVideos();
    }

    private void renderChildren(List<Folder> list) {
        String str;
        this.childrenHeader.removeAllViews();
        if (!list.isEmpty()) {
            TextView textView = new TextView(this);
            textView.setText("子文件夹 · " + list.size() + " 个");
            textView.setTextSize(12.0f);
            textView.setTextColor(-7695194);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = dp(6);
            layoutParams.topMargin = dp(4);
            layoutParams.bottomMargin = dp(6);
            this.childrenHeader.addView(textView, layoutParams);
            for (final Folder folder : list) {
                View inflate = getLayoutInflater().inflate(R.layout.row_folder, (ViewGroup) this.childrenHeader, false);
                ((TextView) inflate.findViewById(R.id.name)).setText(folder.name);
                StringBuilder sb = new StringBuilder();
                if (folder.custom) {
                    str = "自建文件夹 · ";
                } else {
                    str = "";
                }
                sb.append(str);
                sb.append(folder.count);
                sb.append(" 个视频");
                String sb2 = sb.toString();
                if (folder.subfolders > 0) {
                    sb2 = sb2 + " · " + folder.subfolders + " 个子文件夹";
                }
                if (folder.totalMs > 0) {
                    sb2 = sb2 + " · " + Fmt.duration(folder.totalMs);
                }
                ((TextView) inflate.findViewById(R.id.meta)).setText(sb2);
                inflate.findViewById(R.id.pin).setVisibility(8);
                inflate.findViewById(R.id.more).setVisibility(8);
                if (folder.coverId > 0) {
                    ThumbLoader.load(this, (ImageView) inflate.findViewById(R.id.thumb), folder.coverId);
                } else {
                    inflate.findViewById(R.id.thumb).setTag(null);
                    ((ImageView) inflate.findViewById(R.id.thumb)).setImageResource(R.drawable.ic_video);
                }
                inflate.setOnClickListener(new p(this, folder, 2));
                inflate.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.qingying.q0
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        boolean lambda$renderChildren$8;
                        lambda$renderChildren$8 = VideoListActivity.this.lambda$renderChildren$8(folder, view);
                        return lambda$renderChildren$8;
                    }
                });
                this.childrenHeader.addView(inflate);
            }
        }
    }

    private void showAddVideosDialog() {
        Toast.makeText(this, "正在读取视频列表…", 0).show();
        this.executor.execute(new l0(this, 0));
    }

    private void showChildFolderMenu(Folder folder) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add("移出到顶层");
        arrayList2.add(0);
        arrayList.add("重命名文件夹");
        arrayList2.add(1);
        if (FolderNames.has(this, folder.bucketId)) {
            arrayList.add("恢复原文件夹名");
            arrayList2.add(2);
        }
        if (folder.custom) {
            arrayList.add("删除文件夹");
            arrayList2.add(3);
        }
        new AlertDialog.Builder(this).setTitle(folder.name).setItems((CharSequence[]) arrayList.toArray(new String[0]), new d(this, arrayList2, folder, 3)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    private void showChildRenameDialog(Folder folder) {
        EditText editText = new EditText(this);
        editText.setSingleLine(true);
        editText.setInputType(1);
        editText.setHint("输入文件夹显示名称");
        String str = FolderNames.get(this, folder.bucketId);
        if (str.isEmpty()) {
            str = folder.name;
        }
        editText.setText(str);
        editText.setSelection(editText.getText().length());
        FrameLayout frameLayout = new FrameLayout(this);
        int dp = dp(20);
        frameLayout.setPadding(dp, dp / 3, dp, 0);
        frameLayout.addView(editText, new FrameLayout.LayoutParams(-1, -2));
        AlertDialog create = new AlertDialog.Builder(this).setTitle("重命名文件夹").setMessage("仅修改轻影内的显示名称，不会改动手机里的真实文件夹。").setView(frameLayout).setPositiveButton("保存", (DialogInterface.OnClickListener) null).setNegativeButton("取消", (DialogInterface.OnClickListener) null).create();
        create.show();
        create.getButton(-1).setOnClickListener(new i(this, editText, folder, create, 2));
    }

    private void showMoveDialog(Video video) {
        this.executor.execute(new p0(this, video, 0));
    }

    private void showNewFolderThenMove(Video video) {
        if (MemberStore.customFolderLimitReached(this)) {
            new AlertDialog.Builder(this).setTitle("自建文件夹已满").setMessage(MemberStore.limitMessage()).setPositiveButton("了解会员", new s(this, 1)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
            return;
        }
        EditText editText = new EditText(this);
        editText.setSingleLine(true);
        editText.setInputType(1);
        editText.setHint("输入文件夹名称");
        FrameLayout frameLayout = new FrameLayout(this);
        int dp = dp(20);
        frameLayout.setPadding(dp, dp / 3, dp, 0);
        frameLayout.addView(editText, new FrameLayout.LayoutParams(-1, -2));
        AlertDialog create = new AlertDialog.Builder(this).setTitle("新建文件夹并移动").setMessage("新建一个自建文件夹，「" + video.name + "」会立即移动进去。").setView(frameLayout).setPositiveButton("创建并移动", (DialogInterface.OnClickListener) null).setNegativeButton("取消", (DialogInterface.OnClickListener) null).create();
        create.show();
        create.getButton(-1).setOnClickListener(new i(this, editText, create, video));
    }

    private void showVideoActions(Video video) {
        String targetOf = VideoFolders.targetOf(this, video.id);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add("移动到文件夹…");
        arrayList2.add(0);
        if (this.customMode) {
            arrayList.add("移出当前文件夹");
            arrayList2.add(1);
        }
        if (targetOf != null) {
            arrayList.add("恢复到原文件夹");
            arrayList2.add(2);
        }
        new AlertDialog.Builder(this).setTitle(video.name).setItems((CharSequence[]) arrayList.toArray(new String[0]), new d(this, arrayList2, video, 4)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        setContentView(R.layout.activity_video_list);
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setSystemUiVisibility(16);
        }
        this.bucketId = getIntent().getStringExtra("bucketId");
        String stringExtra = getIntent().getStringExtra("bucketName");
        if (stringExtra == null) {
            stringExtra = "视频";
        }
        this.folderTitle = stringExtra;
        String str = this.bucketId;
        if (str != null && str.startsWith("__custom__")) {
            z = true;
        } else {
            z = false;
        }
        this.customMode = z;
        if (z) {
            this.customId = CustomFolders.idOf(this.bucketId);
        }
        ((TextView) findViewById(R.id.title)).setText(stringExtra);
        this.countView = (TextView) findViewById(R.id.count);
        this.emptyText = (TextView) findViewById(R.id.emptyText);
        this.addBtn = (TextView) findViewById(R.id.addBtn);
        final int i = 0;
        findViewById(R.id.back).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.m0
            public final /* synthetic */ VideoListActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.b.lambda$onCreate$0(view);
                        return;
                    default:
                        this.b.lambda$onCreate$1(view);
                        return;
                }
            }
        });
        if (this.customMode) {
            this.addBtn.setVisibility(0);
            final int i2 = 1;
            this.addBtn.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.m0
                public final /* synthetic */ VideoListActivity b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i2) {
                        case 0:
                            this.b.lambda$onCreate$0(view);
                            return;
                        default:
                            this.b.lambda$onCreate$1(view);
                            return;
                    }
                }
            });
            this.emptyText.setText("还没有视频，点右上角「添加」加入本地视频");
        } else {
            this.addBtn.setVisibility(8);
        }
        final ListView listView = (ListView) findViewById(R.id.list);
        this.adapter = new VideoAdapter();
        LinearLayout linearLayout = new LinearLayout(this);
        this.childrenHeader = linearLayout;
        linearLayout.setOrientation(1);
        listView.addHeaderView(this.childrenHeader, null, false);
        listView.setAdapter((ListAdapter) this.adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.qingying.n0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i3, long j) {
                VideoListActivity.this.lambda$onCreate$2(listView, adapterView, view, i3, j);
            }
        });
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: com.qingying.o0
            @Override // android.widget.AdapterView.OnItemLongClickListener
            public final boolean onItemLongClick(AdapterView adapterView, View view, int i3, long j) {
                boolean lambda$onCreate$3;
                lambda$onCreate$3 = VideoListActivity.this.lambda$onCreate$3(listView, adapterView, view, i3, j);
                return lambda$onCreate$3;
            }
        });
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        loadVideos();
    }
}
