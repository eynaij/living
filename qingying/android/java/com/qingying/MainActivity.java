package com.qingying;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.InputType;
import android.view.DragEvent;
import android.view.HapticFeedbackConstants;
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
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {

    private static final int REQ_PERM = 100;

    private final List<Folder> folders = new ArrayList<>();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private FolderAdapter adapter;
    private LinearLayout empty;
    private TextView emptyText;
    private TextView grantBtn;
    private TextView folderCount;
    private ListView list;

    private boolean dragging = false;
    private boolean dragMoved = false;
    private String dragBucketId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // 浅色主题下导航栏按钮用深色
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        }

        list = findViewById(R.id.list);
        empty = findViewById(R.id.empty);
        emptyText = findViewById(R.id.emptyText);
        grantBtn = findViewById(R.id.grantBtn);
        folderCount = findViewById(R.id.folderCount);

        adapter = new FolderAdapter();
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) -> {
            Folder folder = folders.get(position);
            Intent intent = new Intent(MainActivity.this, VideoListActivity.class);
            intent.putExtra("bucketId", folder.bucketId);
            intent.putExtra("bucketName", folder.name);
            startActivity(intent);
        });

        grantBtn.setOnClickListener(v -> requestPermission());
        findViewById(R.id.newFolderBtn).setOnClickListener(v -> showNewFolderDialog());

        list.setOnItemLongClickListener((parent, view, position, id) -> {
            Folder folder = folders.get(position);
            if (isFixed(folder)) {
                Toast.makeText(MainActivity.this, "「最近播放」和「我的收藏」固定在顶部，不能拖动",
                        Toast.LENGTH_SHORT).show();
                return true;
            }
            startFolderDrag(view, folder);
            return true;
        });

        list.setOnDragListener((v, event) -> {
            switch (event.getAction()) {
                case DragEvent.ACTION_DRAG_STARTED:
                    return true;
                case DragEvent.ACTION_DRAG_LOCATION: {
                    if (!dragging || dragBucketId == null) return true;
                    int x = (int) event.getX();
                    int y = (int) event.getY();
                    int pos = list.pointToPosition(x, y);
                    if (pos >= 2 && pos < folders.size()) {
                        int from = findFolderIndex(dragBucketId);
                        if (from >= 2 && from != pos) {
                            Folder moving = folders.remove(from);
                            folders.add(pos, moving);
                            adapter.notifyDataSetChanged();
                            dragMoved = true;
                        }
                    }
                    int threshold = dp(72);
                    if (y < threshold) {
                        list.scrollListBy(-dp(16));
                    } else if (y > list.getHeight() - threshold) {
                        list.scrollListBy(dp(16));
                    }
                    return true;
                }
                case DragEvent.ACTION_DROP:
                    return true;
                case DragEvent.ACTION_DRAG_ENDED:
                    if (dragging) {
                        dragging = false;
                        dragBucketId = null;
                        if (dragMoved) saveFolderOrder();
                        dragMoved = false;
                    }
                    return true;
                default:
                    return true;
            }
        });

        if (hasPermission()) loadFolders();
        else requestPermission();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (hasPermission()) loadFolders();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private boolean isFixed(Folder folder) {
        return VideoStore.FAVORITES_BUCKET.equals(folder.bucketId)
                || VideoStore.HISTORY_BUCKET.equals(folder.bucketId);
    }

    private boolean hasPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            if (checkSelfPermission(Manifest.permission.READ_MEDIA_VIDEO) == PackageManager.PERMISSION_GRANTED) {
                return true;
            }
            // Android 14+ 用户可能只授权了“选择的照片和视频”
            return Build.VERSION.SDK_INT >= 34
                    && checkSelfPermission(Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED)
                    == PackageManager.PERMISSION_GRANTED;
        }
        return checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE)
                == PackageManager.PERMISSION_GRANTED;
    }

    private void requestPermission() {
        String permission = Build.VERSION.SDK_INT >= 33
                ? Manifest.permission.READ_MEDIA_VIDEO
                : Manifest.permission.READ_EXTERNAL_STORAGE;
        requestPermissions(new String[]{permission}, REQ_PERM);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (requestCode == REQ_PERM) {
            if (hasPermission()) loadFolders();
            else showEmpty("需要视频访问权限才能读取视频", true);
        }
    }

    private void startFolderDrag(View row, Folder folder) {
        dragging = true;
        dragMoved = false;
        dragBucketId = folder.bucketId;
        row.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
        View.DragShadowBuilder shadow = new View.DragShadowBuilder(row);
        ClipData data = ClipData.newPlainText("folder", folder.bucketId);
        if (!row.startDragAndDrop(data, shadow, null, 0)) {
            dragging = false;
            dragBucketId = null;
        }
    }

    private int findFolderIndex(String bucketId) {
        for (int i = 0; i < folders.size(); i++) {
            if (folders.get(i).bucketId.equals(bucketId)) return i;
        }
        return -1;
    }

    private void saveFolderOrder() {
        List<String> ids = new ArrayList<>();
        for (int i = 2; i < folders.size(); i++) {
            ids.add(folders.get(i).bucketId);
        }
        FolderOrder.save(this, ids);
        Toast.makeText(this, "已保存文件夹顺序", Toast.LENGTH_SHORT).show();
    }

    private void loadFolders() {
        executor.execute(() -> {
            Map<String, Folder> map = new LinkedHashMap<>();
            Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            String[] projection = {
                    MediaStore.Video.Media._ID,
                    MediaStore.Video.Media.DURATION,
                    MediaStore.Video.Media.BUCKET_ID,
                    MediaStore.Video.Media.BUCKET_DISPLAY_NAME
            };
            String sort = MediaStore.Video.Media.DATE_ADDED + " DESC";

            try (Cursor cursor = getContentResolver().query(uri, projection, null, null, sort)) {
                if (cursor != null) {
                    int iId = cursor.getColumnIndexOrThrow(MediaStore.Video.Media._ID);
                    int iDuration = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.DURATION);
                    int iBucket = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.BUCKET_ID);
                    int iBucketName = cursor.getColumnIndexOrThrow(MediaStore.Video.Media.BUCKET_DISPLAY_NAME);

                    while (cursor.moveToNext()) {
                        long id = cursor.getLong(iId);
                        long duration = cursor.isNull(iDuration) ? 0 : cursor.getLong(iDuration);
                        String bucketId = cursor.isNull(iBucket) ? "0" : cursor.getString(iBucket);
                        String bucketName = cursor.isNull(iBucketName) ? "" : cursor.getString(iBucketName);

                        Folder folder = map.get(bucketId);
                        if (folder == null) {
                            folder = new Folder();
                            folder.bucketId = bucketId;
                            String defaultName = bucketName == null || bucketName.trim().isEmpty()
                                    ? "其他视频" : bucketName;
                            folder.defaultName = defaultName;
                            String customName = FolderNames.get(this, bucketId);
                            folder.name = customName.isEmpty() ? defaultName : customName;
                            folder.coverId = id;
                            map.put(bucketId, folder);
                        }
                        folder.count++;
                        folder.totalMs += Math.max(0, duration);
                    }
                }
            } catch (Exception ignored) {
                // 查询失败时展示空状态
            }

            // 自建文件夹（轻影内的虚拟文件夹），与真实文件夹一起参与拖动排序
            Map<String, Folder> all = new LinkedHashMap<>(map);
            for (CustomFolders.CustomFolder cf : CustomFolders.list(this)) {
                Folder folder = new Folder();
                folder.bucketId = cf.bucketId();
                folder.defaultName = cf.name;
                String customName = FolderNames.get(this, folder.bucketId);
                folder.name = customName.isEmpty() ? cf.name : customName;
                folder.count = cf.videoIds.size();
                folder.custom = true;
                if (!cf.videoIds.isEmpty()) {
                    try {
                        folder.coverId = Long.parseLong(cf.videoIds.get(0));
                    } catch (NumberFormatException ignored) {
                    }
                }
                all.put(folder.bucketId, folder);
            }

            List<Folder> result = new ArrayList<>();

            // 最近播放：固定显示在最顶部，没有记录时显示空态提示
            List<String> historyIds = PlayHistoryStore.orderedIds(this);
            Folder history = new Folder();
            history.bucketId = VideoStore.HISTORY_BUCKET;
            history.name = "最近播放";
            history.defaultName = "最近播放";
            history.count = historyIds.size();
            if (!historyIds.isEmpty()) {
                try {
                    history.coverId = Long.parseLong(historyIds.get(0));
                } catch (NumberFormatException ignored) {
                }
            }
            result.add(history);

            // 收藏夹固定在顶部（最近播放之后）
            Folder favorites = new Folder();
            favorites.bucketId = VideoStore.FAVORITES_BUCKET;
            favorites.name = "我的收藏";
            favorites.defaultName = "我的收藏";
            favorites.count = FavoritesStore.get(this).size();
            favorites.coverId = -1;
            for (String id : FavoritesStore.get(this)) {
                try {
                    favorites.coverId = Long.parseLong(id);
                    break;
                } catch (NumberFormatException ignored) {
                }
            }
            result.add(favorites);

            // 其余文件夹：按用户拖动保存的顺序排列；未记录的置顶优先，再保持原始顺序
            List<String> savedOrder = FolderOrder.get(this);
            Set<String> pinned = PinnedFolders.get(this);
            Set<String> added = new HashSet<>();
            for (String id : savedOrder) {
                Folder folder = all.get(id);
                if (folder != null && added.add(id)) result.add(folder);
            }
            for (Folder folder : all.values()) {
                if (pinned.contains(folder.bucketId) && added.add(folder.bucketId)) {
                    result.add(folder);
                }
            }
            for (Folder folder : all.values()) {
                if (added.add(folder.bucketId)) result.add(folder);
            }

            final int folderTotal = all.size();
            runOnUiThread(() -> {
                folders.clear();
                folders.addAll(result);
                adapter.notifyDataSetChanged();
                if (folders.isEmpty()) {
                    showEmpty(hasPermission() ? "没有找到视频" : "需要视频访问权限才能读取视频",
                            !hasPermission());
                } else {
                    empty.setVisibility(View.GONE);
                    folderCount.setText("共 " + folderTotal + " 个文件夹 · 长按拖动排序");
                }
            });
        });
    }

    private void showNewFolderDialog() {
        final EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setHint("输入文件夹名称");

        int padding = dp(20);
        FrameLayout container = new FrameLayout(this);
        container.setPadding(padding, padding / 3, padding, 0);
        container.addView(input, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("新建文件夹")
                .setMessage("在轻影里新建一个自建文件夹，可自由添加本地视频，不会改动手机里的真实文件夹。")
                .setView(container)
                .setPositiveButton("创建", null)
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
            dialog.dismiss();
            Toast.makeText(this, "已新建文件夹「" + value + "」", Toast.LENGTH_SHORT).show();
            loadFolders();
        });
    }

    private void showFolderMenu(final Folder folder) {
        final boolean pinned = PinnedFolders.isPinned(this, folder.bucketId);
        final boolean renamed = FolderNames.has(this, folder.bucketId);
        List<String> options = new ArrayList<>();
        final List<Integer> actions = new ArrayList<>();
        options.add("重命名文件夹");
        actions.add(0);
        options.add(pinned ? "取消置顶" : "置顶文件夹");
        actions.add(1);
        if (renamed) {
            options.add("恢复原文件夹名");
            actions.add(2);
        }
        if (folder.custom) {
            options.add("删除文件夹");
            actions.add(3);
        }
        new AlertDialog.Builder(this)
                .setTitle(folder.name)
                .setItems(options.toArray(new String[0]), (dialog, which) -> {
                    int action = actions.get(which);
                    if (action == 0) {
                        showRenameDialog(folder);
                    } else if (action == 1) {
                        boolean nowPinned = PinnedFolders.toggle(this, folder.bucketId);
                        if (nowPinned) moveToTopOfOrder(folder.bucketId);
                        Toast.makeText(this,
                                nowPinned ? "已置顶「" + folder.name + "」" : "已取消置顶「" + folder.name + "」",
                                Toast.LENGTH_SHORT).show();
                        loadFolders();
                    } else if (action == 2) {
                        FolderNames.set(this, folder.bucketId, null);
                        Toast.makeText(this, "已恢复原名「" + folder.defaultName + "」",
                                Toast.LENGTH_SHORT).show();
                        loadFolders();
                    } else if (action == 3) {
                        confirmDeleteCustomFolder(folder);
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void moveToTopOfOrder(String bucketId) {
        List<String> ids = new ArrayList<>();
        ids.add(bucketId);
        for (int i = 2; i < folders.size(); i++) {
            String id = folders.get(i).bucketId;
            if (!id.equals(bucketId)) ids.add(id);
        }
        FolderOrder.save(this, ids);
    }

    private void confirmDeleteCustomFolder(final Folder folder) {
        String id = CustomFolders.idOf(folder.bucketId);
        new AlertDialog.Builder(this)
                .setTitle("删除文件夹")
                .setMessage("确定删除自建文件夹「" + folder.name + "」吗？不会删除手机里的视频。")
                .setPositiveButton("删除", (dialog, which) -> {
                    CustomFolders.delete(this, id);
                    FolderOrder.remove(this, folder.bucketId);
                    FolderNames.set(this, folder.bucketId, null);
                    Toast.makeText(this, "已删除文件夹「" + folder.name + "」", Toast.LENGTH_SHORT).show();
                    loadFolders();
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void showRenameDialog(final Folder folder) {
        final EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setHint("输入文件夹显示名称");
        String current = FolderNames.get(this, folder.bucketId);
        input.setText(current.isEmpty() ? folder.name : current);
        input.setSelection(input.getText().length());

        int padding = dp(20);
        FrameLayout container = new FrameLayout(this);
        container.setPadding(padding, padding / 3, padding, 0);
        container.addView(input, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("重命名文件夹")
                .setMessage("仅修改轻影内的显示名称，不会改动手机里的真实文件夹。")
                .setView(container)
                .setPositiveButton("保存", null)
                .setNegativeButton("取消", null)
                .setNeutralButton("恢复原名", null)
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
            FolderNames.set(this, folder.bucketId, value);
            dialog.dismiss();
            Toast.makeText(this, "已重命名为「" + value + "」", Toast.LENGTH_SHORT).show();
            loadFolders();
        });
        View neutral = dialog.getButton(AlertDialog.BUTTON_NEUTRAL);
        if (neutral == null) return;
        if (!FolderNames.has(this, folder.bucketId)) {
            neutral.setVisibility(View.GONE);
        } else {
            neutral.setOnClickListener(v -> {
                FolderNames.set(this, folder.bucketId, null);
                dialog.dismiss();
                Toast.makeText(this, "已恢复原文件夹名", Toast.LENGTH_SHORT).show();
                loadFolders();
            });
        }
    }

    private void showEmpty(String text, boolean showGrant) {
        empty.setVisibility(View.VISIBLE);
        emptyText.setText(text);
        grantBtn.setVisibility(showGrant ? View.VISIBLE : View.GONE);
        folderCount.setText("");
    }

    private class FolderAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return folders.size();
        }

        @Override
        public Object getItem(int position) {
            return folders.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = convertView != null
                    ? convertView
                    : getLayoutInflater().inflate(R.layout.row_folder, parent, false);
            Folder folder = folders.get(position);

            ((TextView) view.findViewById(R.id.name)).setText(folder.name);
            String meta;
            if (folder.custom) {
                meta = (folder.defaultName != null && !folder.name.equals(folder.defaultName)
                        ? "原名 " + folder.defaultName + " · " : "")
                        + "自建文件夹 · " + folder.count + " 个视频";
            } else {
                meta = folder.defaultName != null && !folder.name.equals(folder.defaultName)
                        ? "原名 " + folder.defaultName + " · " + folder.count + " 个视频"
                        : folder.count + " 个视频";
            }
            if (VideoStore.HISTORY_BUCKET.equals(folder.bucketId) && folder.count == 0) {
                meta = "暂无记录，播放视频后自动保存";
            }
            if (folder.totalMs > 0) meta += " · " + Fmt.duration(folder.totalMs);
            ((TextView) view.findViewById(R.id.meta)).setText(meta);
            view.findViewById(R.id.pin).setVisibility(
                    !isFixed(folder) && PinnedFolders.isPinned(MainActivity.this, folder.bucketId)
                            ? View.VISIBLE : View.GONE);

            TextView more = view.findViewById(R.id.more);
            if (isFixed(folder)) {
                more.setVisibility(View.GONE);
                more.setOnClickListener(null);
            } else {
                more.setVisibility(View.VISIBLE);
                more.setOnClickListener(v -> showFolderMenu(folder));
            }

            if (folder.coverId > 0) {
                ThumbLoader.load(MainActivity.this, view.findViewById(R.id.thumb), folder.coverId);
            } else {
                view.findViewById(R.id.thumb).setTag(null);
                ((ImageView) view.findViewById(R.id.thumb))
                        .setImageResource(R.drawable.ic_video);
            }
            return view;
        }
    }
}
