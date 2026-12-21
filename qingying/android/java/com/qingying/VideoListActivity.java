package com.qingying;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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
        list.setAdapter(adapter);
        list.setOnItemClickListener((parent, view, position, id) -> {
            Video video = videos.get(position);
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
            if (!customMode || position < 0 || position >= videos.size()) return false;
            confirmRemoveVideo(videos.get(position));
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
            runOnUiThread(() -> {
                videos.clear();
                videos.addAll(result);
                adapter.notifyDataSetChanged();
                countView.setText(videos.size() + " 个视频");
                emptyText.setVisibility(videos.isEmpty() ? View.VISIBLE : View.GONE);
            });
        });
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

    private void confirmRemoveVideo(final Video video) {
        new AlertDialog.Builder(this)
                .setTitle("移出文件夹")
                .setMessage("把「" + video.name + "」从自建文件夹移除？不会删除手机里的视频。")
                .setPositiveButton("移除", (dialog, which) -> {
                    CustomFolders.removeVideo(this, customId, String.valueOf(video.id));
                    Toast.makeText(this, "已移出「" + video.name + "」", Toast.LENGTH_SHORT).show();
                    loadVideos();
                })
                .setNegativeButton("取消", null)
                .show();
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
                ((TextView) view.findViewById(R.id.meta)).setText(Fmt.size(video.size));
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
