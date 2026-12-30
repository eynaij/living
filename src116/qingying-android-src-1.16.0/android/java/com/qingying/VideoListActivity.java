package com.qingying;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VideoListActivity extends Activity {

    private final List<Video> videos = new ArrayList<>();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private VideoAdapter adapter;
    private TextView countView;
    private TextView emptyText;
    private TextView addBtn;
    private LinearLayout childrenHeader;
    private String bucketId;
    private String folderTitle;
    private boolean customMode;
    private String customId = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_list);
        // 浅色主题下导航栏按钮用深色
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        }

        bucketId = getIntent().getStringExtra("bucketId");
        String bucketName = getIntent().getStringExtra("bucketName");
        if (bucketName == null) bucketName = "视频";
        folderTitle = bucketName;
        customMode = bucketId != null && bucketId.startsWith(VideoStore.CUSTOM_PREFIX);
        if (customMode) customId = CustomFolders.idOf(bucketId);

        ((TextView) findViewById(R.id.title)).setText(bucketName);
        countView = findViewById(R.id.count);
        emptyText = findViewById(R.id.emptyText);
        addBtn = findViewById(R.id.addBtn);
        findViewById(R.id.back).setOnClickListener(v -> finish());

        if (customMode) {
            addBtn.setVisibility(View.VISIBLE);
            addBtn.setOnClickListener(v -> showAddVideosDialog());
            emptyText.setText("还没有视频，点右上角「添加」加入本地视频");
        } else {
            addBtn.setVisibility(View.GONE);
        }

        ListView list = findViewById(R.id.list);
        adapter = new VideoAdapter();
        childrenHeader = new LinearLayout(this);
        childrenHeader.setOrientation(LinearLayout.VERTICAL);
        list.addHeaderView(childrenHeader, null, false);
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) -> {
            int index = position - list.getHeaderViewsCount();
            if (index < 0 || index >= videos.size()) return;
            Video video = videos.get(index);
            Intent intent = new Intent(this, PlayerActivity.class);
            intent.putExtra("id", video.id);
            intent.putExtra("name", video.name);
            intent.putExtra("bucketId", bucketId);
            if (VideoStore.HISTORY_BUCKET.equals(bucketId)) {
                // 从播放记录进入时，带上次观看位置续播
                intent.putExtra("startMs", PlayHistoryStore.position(this, video.id));
            }
            startActivity(intent);
        });
        list.setOnItemLongClickListener((parent, view, position, id) -> {
            int index = position - list.getHeaderViewsCount();
            if (index < 0 || index >= videos.size()) return false;
            showVideoActions(videos.get(index));
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadVideos();
    }

    private void loadVideos() {
        executor.execute(() -> {
            List<Video> result = VideoStore.queryVideos(this, bucketId);
            List<Folder> children = childFoldersOf(bucketId);
            runOnUiThread(() -> {
                videos.clear();
                renderChildren(children);
                videos.addAll(result);
                adapter.notifyDataSetChanged();
                countView.setText(videos.size() + " 个视频"
                        + (children.isEmpty() ? "" : " · " + children.size() + " 个子文件夹"));
                emptyText.setVisibility(videos.isEmpty() && children.isEmpty() ? View.VISIBLE : View.GONE);
            });
        });
    }

    /** 当前文件夹的子文件夹（真实与自建均支持嵌套，顺序沿用首页的排序记录）。 */
    private List<Folder> childFoldersOf(String parentBucket) {
        Map<String, String> parents = FolderParents.map(this);
        boolean hasChildren = false;
        for (String p : parents.values()) {
            if (parentBucket != null && parentBucket.equals(p)) {
                hasChildren = true;
                break;
            }
        }
        List<Folder> out = new ArrayList<>();
        if (!hasChildren) return out;

        Map<String, Folder> all = new LinkedHashMap<>();
        for (Folder source : VideoStore.effectiveFolders(this)) {
            Folder folder = new Folder();
            folder.bucketId = source.bucketId;
            folder.defaultName = source.defaultName;
            String customName = FolderNames.get(this, source.bucketId);
            folder.name = customName.isEmpty() ? source.defaultName : customName;
            folder.count = source.count;
            folder.totalMs = source.totalMs;
            folder.coverId = source.coverId;
            all.put(folder.bucketId, folder);
        }
        for (CustomFolders.CustomFolder cf : CustomFolders.list(this)) {
            Folder folder = new Folder();
            folder.bucketId = cf.bucketId();
            folder.defaultName = cf.name;
            String customName = FolderNames.get(this, folder.bucketId);
            folder.name = customName.isEmpty() ? cf.name : customName;
            folder.custom = true;
            folder.coverId = -1;
            for (String id : cf.videoIds) {
                try {
                    long videoId = Long.parseLong(id);
                    String target = VideoFolders.targetOf(this, videoId);
                    if (target != null && !target.equals(folder.bucketId)) continue;
                    folder.count++;
                    if (folder.coverId <= 0) folder.coverId = videoId;
                } catch (NumberFormatException ignored) {
                }
            }
            all.put(folder.bucketId, folder);
        }
        for (Folder f : all.values()) {
            String p = parents.get(f.bucketId);
            if (parentBucket != null && parentBucket.equals(p)) out.add(f);
        }
        // 子文件夹的子文件夹数量
        for (Folder f : all.values()) {
            String p = parents.get(f.bucketId);
            if (p != null) {
                Folder holder = all.get(p);
                if (holder != null) holder.subfolders++;
            }
        }
        List<String> order = FolderOrder.get(this);
        out.sort(Comparator.comparingInt(f -> {
            int i = order.indexOf(f.bucketId);
            return i < 0 ? Integer.MAX_VALUE : i;
        }));
        return out;
    }

    private void renderChildren(List<Folder> children) {
        childrenHeader.removeAllViews();
        if (children.isEmpty()) return;

        TextView label = new TextView(this);
        label.setText("子文件夹 · " + children.size() + " 个");
        label.setTextSize(12);
        label.setTextColor(0xFF8A94A6);
        LinearLayout.LayoutParams labelLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        labelLp.leftMargin = dp(6);
        labelLp.topMargin = dp(4);
        labelLp.bottomMargin = dp(6);
        childrenHeader.addView(label, labelLp);

        for (final Folder child : children) {
            View row = getLayoutInflater().inflate(R.layout.row_folder, childrenHeader, false);
            ((TextView) row.findViewById(R.id.name)).setText(child.name);
            String meta = (child.custom ? "自建文件夹 · " : "") + child.count + " 个视频";
            if (child.subfolders > 0) meta += " · " + child.subfolders + " 个子文件夹";
            if (child.totalMs > 0) meta += " · " + Fmt.duration(child.totalMs);
            ((TextView) row.findViewById(R.id.meta)).setText(meta);
            row.findViewById(R.id.pin).setVisibility(View.GONE);
            row.findViewById(R.id.more).setVisibility(View.GONE);
            if (child.coverId > 0) {
                ThumbLoader.load(this, row.findViewById(R.id.thumb), child.coverId);
            } else {
                row.findViewById(R.id.thumb).setTag(null);
                ((ImageView) row.findViewById(R.id.thumb)).setImageResource(R.drawable.ic_video);
            }
            row.setOnClickListener(v -> {
                Intent intent = new Intent(this, VideoListActivity.class);
                intent.putExtra("bucketId", child.bucketId);
                intent.putExtra("bucketName", child.name);
                startActivity(intent);
            });
            row.setOnLongClickListener(v -> {
                showChildFolderMenu(child);
                return true;
            });
            childrenHeader.addView(row);
        }
    }

    private void showChildFolderMenu(final Folder child) {
        List<String> options = new ArrayList<>();
        final List<Integer> actions = new ArrayList<>();
        options.add("移出到顶层");
        actions.add(0);
        options.add("重命名文件夹");
        actions.add(1);
        if (FolderNames.has(this, child.bucketId)) {
            options.add("恢复原文件夹名");
            actions.add(2);
        }
        if (child.custom) {
            options.add("删除文件夹");
            actions.add(3);
        }
        new AlertDialog.Builder(this)
                .setTitle(child.name)
                .setItems(options.toArray(new String[0]), (dialog, which) -> {
                    int action = actions.get(which);
                    if (action == 0) {
                        FolderParents.clear(this, child.bucketId);
                        Toast.makeText(this, "已把「" + child.name + "」移出到顶层",
                                Toast.LENGTH_SHORT).show();
                        loadVideos();
                    } else if (action == 1) {
                        showChildRenameDialog(child);
                    } else if (action == 2) {
                        FolderNames.set(this, child.bucketId, null);
                        Toast.makeText(this, "已恢复原文件夹名", Toast.LENGTH_SHORT).show();
                        loadVideos();
                    } else if (action == 3) {
                        confirmDeleteChildFolder(child);
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void showChildRenameDialog(final Folder child) {
        final EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setHint("输入文件夹显示名称");
        String current = FolderNames.get(this, child.bucketId);
        input.setText(current.isEmpty() ? child.name : current);
        input.setSelection(input.getText().length());

        FrameLayout container = new FrameLayout(this);
        int padding = dp(20);
        container.setPadding(padding, padding / 3, padding, 0);
        container.addView(input, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("重命名文件夹")
                .setMessage("仅修改轻影内的显示名称，不会改动手机里的真实文件夹。")
                .setView(container)
                .setPositiveButton("保存", null)
                .setNegativeButton("取消", null)
                .create();
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String value = input.getText().toString().replaceAll("\\s+", " ").trim();
            if (value.isEmpty()) {
                input.setError("名称不能为空");
                return;
            }
            if (value.length() > 24) {
                input.setError("名称最多 24 个字");
                return;
            }
            FolderNames.set(this, child.bucketId, value);
            dialog.dismiss();
            Toast.makeText(this, "已重命名为「" + value + "」", Toast.LENGTH_SHORT).show();
            loadVideos();
        });
    }

    private void confirmDeleteChildFolder(final Folder child) {
        new AlertDialog.Builder(this)
                .setTitle("删除文件夹")
                .setMessage("确定删除自建文件夹「" + child.name + "」吗？其中的子文件夹会移到顶层，"
                        + "不会删除手机里的视频。")
                .setPositiveButton("删除", (dialog, which) -> {
                    CustomFolders.delete(this, CustomFolders.idOf(child.bucketId));
                    FolderOrder.remove(this, child.bucketId);
                    FolderParents.deleteFolder(this, child.bucketId);
                    FolderNames.set(this, child.bucketId, null);
                    Toast.makeText(this, "已删除文件夹「" + child.name + "」", Toast.LENGTH_SHORT).show();
                    loadVideos();
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void showAddVideosDialog() {
        Toast.makeText(this, "正在读取视频列表…", Toast.LENGTH_SHORT).show();
        executor.execute(() -> {
            List<Video> all = VideoStore.queryAllVideos(this);
            Set<String> existing = new HashSet<>();
            CustomFolders.CustomFolder folder = CustomFolders.find(this, bucketId);
            if (folder != null) existing.addAll(folder.videoIds);
            final List<Video> candidates = new ArrayList<>();
            for (Video video : all) {
                if (!existing.contains(String.valueOf(video.id))) candidates.add(video);
            }
            runOnUiThread(() -> {
                if (isFinishing()) return;
                if (candidates.isEmpty()) {
                    new AlertDialog.Builder(this)
                            .setTitle("没有可添加的视频")
                            .setMessage("手机里的视频都已经在这个文件夹中，或暂未找到本地视频。")
                            .setPositiveButton("知道了", null)
                            .show();
                    return;
                }
                String[] labels = new String[candidates.size()];
                for (int i = 0; i < candidates.size(); i++) {
                    Video video = candidates.get(i);
                    String prefix = video.folderName == null || video.folderName.isEmpty()
                            ? "" : "[" + video.folderName + "] ";
                    labels[i] = prefix + video.name;
                }
                final boolean[] checked = new boolean[candidates.size()];
                new AlertDialog.Builder(this)
                        .setTitle("添加视频到「" + folderTitle + "」")
                        .setMultiChoiceItems(labels, checked, (dialog, which, isChecked) -> checked[which] = isChecked)
                        .setPositiveButton("添加", (dialog, which) -> {
                            List<String> ids = new ArrayList<>();
                            for (int i = 0; i < checked.length; i++) {
                                if (checked[i]) ids.add(String.valueOf(candidates.get(i).id));
                            }
                            if (ids.isEmpty()) {
                                Toast.makeText(this, "还没有选择视频", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            boolean changed = CustomFolders.addVideos(this, customId, ids);
                            if (changed) {
                                Toast.makeText(this, "已添加 " + ids.size() + " 个视频", Toast.LENGTH_SHORT).show();
                                loadVideos();
                            } else {
                                Toast.makeText(this, "所选视频已在文件夹中", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("取消", null)
                        .show();
            });
        });
    }

    private void showVideoActions(final Video video) {
        final String movedTarget = VideoFolders.targetOf(this, video.id);
        List<String> options = new ArrayList<>();
        final List<Integer> actions = new ArrayList<>();
        options.add("移动到文件夹…");
        actions.add(0);
        if (customMode) {
            options.add("移出当前文件夹");
            actions.add(1);
        }
        if (movedTarget != null) {
            options.add("恢复到原文件夹");
            actions.add(2);
        }
        new AlertDialog.Builder(this)
                .setTitle(video.name)
                .setItems(options.toArray(new String[0]), (dialog, which) -> {
                    int action = actions.get(which);
                    if (action == 0) {
                        if (!MemberStore.isActive(this)) {
                            MemberGate.show(this, "把视频移动到其他文件夹");
                            return;
                        }
                        showMoveDialog(video);
                    } else if (action == 1) {
                        CustomFolders.removeVideo(this, customId, String.valueOf(video.id));
                        String target = VideoFolders.targetOf(this, video.id);
                        if (bucketId != null && bucketId.equals(target)) {
                            VideoFolders.clearOverride(this, video.id);
                        }
                        Toast.makeText(this, "已移出「" + video.name + "」", Toast.LENGTH_SHORT).show();
                        loadVideos();
                    } else if (action == 2) {
                        String target = VideoFolders.targetOf(this, video.id);
                        if (target != null && target.startsWith(VideoStore.CUSTOM_PREFIX)) {
                            CustomFolders.removeVideo(this, CustomFolders.idOf(target),
                                    String.valueOf(video.id));
                        }
                        VideoFolders.clearOverride(this, video.id);
                        Toast.makeText(this, "已恢复到原文件夹", Toast.LENGTH_SHORT).show();
                        loadVideos();
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void showMoveDialog(final Video video) {
        executor.execute(() -> {
            final List<Folder> destinations = new ArrayList<>();
            final List<String> labels = new ArrayList<>();
            String currentTarget = VideoFolders.targetOf(this, video.id);
            String currentEffective = currentTarget != null ? currentTarget : video.bucketId;

            for (Folder folder : VideoStore.effectiveFolders(this)) {
                if (folder.bucketId.equals(currentEffective) || folder.bucketId.equals(bucketId)) continue;
                String customName = FolderNames.get(this, folder.bucketId);
                folder.name = customName.isEmpty() ? folder.defaultName : customName;
                destinations.add(folder);
                labels.add(folder.name + " · " + folder.count + " 个视频");
            }
            for (CustomFolders.CustomFolder cf : CustomFolders.list(this)) {
                if (cf.bucketId().equals(currentEffective) || cf.bucketId().equals(bucketId)) continue;
                Folder folder = new Folder();
                folder.bucketId = cf.bucketId();
                folder.defaultName = cf.name;
                String customName = FolderNames.get(this, folder.bucketId);
                folder.name = customName.isEmpty() ? cf.name : customName;
                folder.custom = true;
                destinations.add(folder);
                labels.add("自建 · " + folder.name + " · " + cf.videoIds.size() + " 个视频");
            }

            runOnUiThread(() -> {
                if (isFinishing()) return;
                // 始终带上「新建文件夹」入口：即使没有其他文件夹也能直接建一个并移动
                final String createLabel = "＋ 新建文件夹…";
                List<String> rows = new ArrayList<>(labels);
                rows.add(createLabel);
                AlertDialog.Builder builder = new AlertDialog.Builder(this)
                        .setTitle("移动「" + video.name + "」到")
                        .setItems(rows.toArray(new String[0]), (dialog, which) -> {
                            if (which == rows.size() - 1) {
                                showNewFolderThenMove(video);
                            } else {
                                moveVideo(video, destinations.get(which));
                            }
                        })
                        .setNegativeButton("取消", null);
                if (destinations.isEmpty()) {
                    builder.setMessage("暂时没有其他文件夹可选，可以新建一个文件夹，视频会立即移过去。");
                }
                builder.show();
            });
        });
    }

    private void showNewFolderThenMove(final Video video) {
        if (MemberStore.customFolderLimitReached(this)) {
            new android.app.AlertDialog.Builder(this)
                    .setTitle("自建文件夹已满")
                    .setMessage(MemberStore.limitMessage())
                    .setPositiveButton("了解会员", (dialog, which) ->
                            startActivity(new Intent(this, MemberActivity.class)))
                    .setNegativeButton("取消", null)
                    .show();
            return;
        }
        final EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setHint("输入文件夹名称");

        FrameLayout container = new FrameLayout(this);
        int padding = dp(20);
        container.setPadding(padding, padding / 3, padding, 0);
        container.addView(input, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("新建文件夹并移动")
                .setMessage("新建一个自建文件夹，「" + video.name + "」会立即移动进去。")
                .setView(container)
                .setPositiveButton("创建并移动", null)
                .setNegativeButton("取消", null)
                .create();
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String value = input.getText().toString().replaceAll("\\s+", " ").trim();
            if (value.isEmpty()) {
                input.setError("名称不能为空");
                return;
            }
            if (value.length() > 24) {
                input.setError("名称最多 24 个字");
                return;
            }
            CustomFolders.CustomFolder created = CustomFolders.create(this, value);
            FolderOrder.moveToFront(this, created.bucketId());
            Folder target = new Folder();
            target.bucketId = created.bucketId();
            target.defaultName = created.name;
            target.name = created.name;
            target.custom = true;
            dialog.dismiss();
            moveVideo(video, target);
        });
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void moveVideo(final Video video, final Folder target) {
        String videoId = String.valueOf(video.id);
        String targetBucket = target.bucketId;
        boolean customTarget = targetBucket.startsWith(VideoStore.CUSTOM_PREFIX);

        VideoFolders.setOverride(this, video.id, targetBucket, target.defaultName);
        // 清理其他自建文件夹里的旧归属，再按需加入目标自建文件夹
        for (CustomFolders.CustomFolder cf : CustomFolders.list(this)) {
            if (customTarget && cf.bucketId().equals(targetBucket)) continue;
            CustomFolders.removeVideo(this, cf.id, videoId);
        }
        if (customTarget) {
            CustomFolders.addVideos(this, CustomFolders.idOf(targetBucket),
                    java.util.Collections.singletonList(videoId));
        }
        String targetName = target.name;
        String renamed = FolderNames.get(this, targetBucket);
        if (!renamed.isEmpty()) targetName = renamed;
        Toast.makeText(this, "已移动到「" + targetName + "」", Toast.LENGTH_SHORT).show();
        loadVideos();
    }

    private class VideoAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return videos.size();
        }

        @Override
        public Object getItem(int position) {
            return videos.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = convertView != null
                    ? convertView
                    : getLayoutInflater().inflate(R.layout.row_video, parent, false);
            Video video = videos.get(position);

            ((TextView) view.findViewById(R.id.name)).setText(video.name);
            TextView duration = view.findViewById(R.id.duration);
            if (video.durationMs > 0) {
                duration.setVisibility(View.VISIBLE);
                duration.setText(Fmt.duration(video.durationMs));
            } else {
                duration.setVisibility(View.GONE);
            }
            if (VideoStore.HISTORY_BUCKET.equals(bucketId)) {
                long[] info = PlayHistoryStore.info(VideoListActivity.this, video.id);
                if (info != null) {
                    int percent = info[1] > 0 ? (int) (info[0] * 100 / info[1]) : 0;
                    ((TextView) view.findViewById(R.id.meta))
                            .setText("观看到 " + Fmt.duration(info[0]) + " · 已看 " + percent + "%");
                } else {
                    ((TextView) view.findViewById(R.id.meta)).setText(Fmt.size(video.size));
                }
            } else {
                String meta = Fmt.size(video.size);
                if (VideoFolders.targetOf(VideoListActivity.this, video.id) != null) {
                    meta += " · 已移动";
                }
                ((TextView) view.findViewById(R.id.meta)).setText(meta);
            }

            TextView star = view.findViewById(R.id.star);
            updateStar(star, FavoritesStore.isFavorite(VideoListActivity.this, video.id));
            star.setOnClickListener(v -> {
                boolean favorite = FavoritesStore.toggle(VideoListActivity.this, video.id);
                updateStar(star, favorite);
            });

            ThumbLoader.load(VideoListActivity.this, view.findViewById(R.id.thumb), video.id);
            return view;
        }

        private void updateStar(TextView star, boolean favorite) {
            star.setText(favorite ? "★" : "☆");
            star.setTextColor(favorite ? 0xFF14B8A6 : 0xFFB9C6CF);
        }
    }
}
