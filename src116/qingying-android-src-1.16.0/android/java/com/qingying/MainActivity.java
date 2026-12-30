package com.qingying;

import android.Manifest;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.InputType;
import android.view.DragEvent;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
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
    private int dragFrom = -1;
    private int dropPos = -1;
    private int dragRowHeight = 0;
    private int hoverInto = -1;
    private GradientDrawable hoverBg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 未登录先进入邮箱登录页，账号决定读取哪一套收藏、进度与文件夹设置
        if (!AccountStore.isLoggedIn(this)) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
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

        TextView accountBtn = findViewById(R.id.accountBtn);
        String email = AccountStore.currentEmail(this);
        String name = AccountStore.nickname(email);
        if (!name.isEmpty()) {
            accountBtn.setText(new String(Character.toChars(name.codePointAt(0))).toUpperCase());
            ((TextView) findViewById(R.id.subTitle)).setText("本地视频 · " + name);
        } else {
            accountBtn.setText("?");
        }
        accountBtn.setOnClickListener(v -> showAccountPanel());

        list.setOnItemLongClickListener((parent, view, position, id) -> {
            Folder folder = folders.get(position);
            if (isFixed(folder)) {
                Toast.makeText(MainActivity.this, "「最近播放」和「我的收藏」固定在顶部，不能拖动",
                        Toast.LENGTH_SHORT).show();
                return true;
            }
            startFolderDrag(view, position);
            return true;
        });

        list.setOnDragListener((v, event) -> {
            int action = event.getAction();
            if (action == DragEvent.ACTION_DRAG_STARTED) {
                return dragging;
            }
            if (action == DragEvent.ACTION_DRAG_LOCATION) {
                if (dragging) {
                    handleDragLocation((int) event.getX(), (int) event.getY());
                }
                return true;
            }
            if (action == DragEvent.ACTION_DRAG_ENDED || action == DragEvent.ACTION_DROP) {
                if (action == DragEvent.ACTION_DRAG_ENDED) {
                    finishDrag();
                }
                return true;
            }
            return true;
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

    /** 账号面板：当前邮箱、会员状态、切换账号与退出登录。 */
    private void showAccountPanel() {
        final String email = AccountStore.currentEmail(this);
        if (email == null) return;
        final String[] items = {
                "会员中心 · " + memberStatus(),
                "切换账号",
                "退出登录"
        };
        new AlertDialog.Builder(this)
                .setTitle(email)
                .setItems(items, (dialog, which) -> {
                    if (which == 0) {
                        startActivity(new Intent(this, MemberActivity.class));
                    } else if (which == 1) {
                        leaveAccount();
                    } else {
                        confirmLogout();
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private String memberStatus() {
        if (!MemberStore.isActive(this)) return "未开通";
        if (MemberStore.isLifetime(this)) return "永久会员";
        return "剩余 " + MemberStore.daysLeft(this) + " 天";
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle("退出登录")
                .setMessage("退出后本账号的记录仍保留在本机，下次用同一邮箱登录即可恢复。")
                .setPositiveButton("退出", (dialog, which) -> leaveAccount())
                .setNegativeButton("取消", null)
                .show();
    }

    private void leaveAccount() {
        AccountStore.logout(this);
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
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

    private void startFolderDrag(View row, int position) {
        dragging = true;
        dragMoved = false;
        dragFrom = position;
        dropPos = position;
        dragRowHeight = row.getHeight();
        row.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
        row.setTranslationY(0);
        row.setVisibility(View.INVISIBLE);
        ClipData data = ClipData.newPlainText("folder", String.valueOf(position));
        if (!row.startDragAndDrop(data, new LiftedShadow(row), null, 0)) {
            dragging = false;
            dragFrom = -1;
            dropPos = -1;
            dragRowHeight = 0;
            row.setVisibility(View.VISIBLE);
        }
    }

    /** 拖动过程中手指所在的目标槽位（考虑行的视觉位移）。 */
    private int targetSlotAt(int y) {
        int first = list.getFirstVisiblePosition();
        int count = list.getChildCount();
        for (int i = 0; i < count; i++) {
            View child = list.getChildAt(i);
            int pos = first + i;
            if (pos == dragFrom) {
                // 手指在空槽（被拖项的占位）上：目标不变
                if (y >= child.getTop() && y <= child.getBottom()) return dropPos;
                continue;
            }
            float top = child.getTop() + child.getTranslationY();
            float bottom = top + child.getHeight();
            if (y < top) return clampSlot(visualSlot(pos));
            if (y <= bottom) {
                int slot = visualSlot(pos);
                if (y > top + child.getHeight() / 2f) slot += 1;
                return clampSlot(slot);
            }
        }
        // 在所有可见行之下：贴底
        return clampSlot(folders.size() - 1);
    }

    private int clampSlot(int slot) {
        return Math.max(2, Math.min(slot, folders.size() - 1));
    }

    /** 该数据位置在视觉上所在的槽位（拖动期间数据不移动，行只做位移动画）。 */
    private int visualSlot(int pos) {
        if (pos == dragFrom) return dropPos;
        if (dragFrom < pos && pos <= dropPos) return pos - 1;
        if (dropPos <= pos && pos < dragFrom) return pos + 1;
        return pos;
    }

    /** 该数据位置的行应有的视觉位移：被让位的行各移动一格。 */
    private float targetOffset(int pos) {
        if (!dragging || dragFrom < 0 || pos == dragFrom) return 0f;
        float slot = slotHeight();
        if (dragFrom < pos && pos <= dropPos) return -slot;
        if (dropPos <= pos && pos < dragFrom) return slot;
        return 0f;
    }

    private float slotHeight() {
        return dragRowHeight > 0 ? dragRowHeight : dp(72);
    }

    /** 夹起时手指移动：中部悬停＝准备移入，行间移动＝准备排序。 */
    private void handleDragLocation(int x, int y) {
        // 拖到列表上下边缘时自动滚动
        int threshold = dp(80);
        if (y < threshold) {
            list.scrollListBy(-dp(14));
        } else if (y > list.getHeight() - threshold) {
            list.scrollListBy(dp(14));
        }

        int hover = insertTargetAt(y);
        if (hover != hoverInto) {
            resetHoverScale();
            hoverInto = hover;
            if (hoverInto >= 0) {
                // 准备移入：取消排序预览，把让位的行平滑移回原位
                dropPos = dragFrom;
                animateVisibleRows();
                highlightHoverRow(hoverInto);
                View row = rowAt(hoverInto);
                if (row != null) row.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);
            }
        }

        if (hoverInto >= 0) {
            return;
        }

        int slot = targetSlotAt(y);
        if (slot != dropPos) {
            dropPos = slot;
            if (dropPos != dragFrom) dragMoved = true;
            animateVisibleRows();
        }
    }

    private View rowAt(int position) {
        int index = position - list.getFirstVisiblePosition();
        if (index < 0 || index >= list.getChildCount()) return null;
        return list.getChildAt(index);
    }

    /** 返回适合“移入”的文件夹位置（会员功能；手指落在该行 30%–70% 的中部区域），否则 -1。 */
    private int insertTargetAt(int y) {
        if (!MemberStore.isActive(this)) return -1;
        int first = list.getFirstVisiblePosition();
        int count = list.getChildCount();
        for (int i = 0; i < count; i++) {
            int pos = first + i;
            if (pos == dragFrom || pos < 2) continue;
            View child = list.getChildAt(i);
            float top = child.getTop() + child.getTranslationY();
            float height = child.getHeight();
            if (y >= top + height * 0.3f && y <= top + height * 0.7f) return pos;
        }
        return -1;
    }

    /** 悬停目标：描边淡入 + 轻微放大，明确提示“松手会移入这里”。 */
    private void highlightHoverRow(int pos) {
        View row = rowAt(pos);
        if (row == null) return;
        final View card = row.findViewById(R.id.card);
        if (card == null) return;
        if (hoverBg == null) {
            hoverBg = new GradientDrawable();
            hoverBg.setCornerRadius(dp(16));
            hoverBg.setColor(0x2614B8A6);
            hoverBg.setStroke(Math.max(2, dp(2)), 0xFF14B8A6);
        }
        hoverBg.setAlpha(0);
        card.setForeground(hoverBg);
        row.animate()
                .scaleX(1.02f)
                .scaleY(1.02f)
                .setDuration(140)
                .setInterpolator(new DecelerateInterpolator())
                .start();
        ValueAnimator animator = ValueAnimator.ofInt(0, 255);
        animator.setDuration(150);
        animator.setInterpolator(new DecelerateInterpolator());
        animator.addUpdateListener(a -> {
            hoverBg.setAlpha((Integer) a.getAnimatedValue());
            card.invalidate();
        });
        animator.start();
    }

    private void resetHoverScale() {
        if (hoverInto < 0) return;
        View row = rowAt(hoverInto);
        if (row != null) {
            final View card = row.findViewById(R.id.card);
            row.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(120)
                    .setInterpolator(new DecelerateInterpolator())
                    .start();
            if (card != null && hoverBg != null) {
                ValueAnimator animator = ValueAnimator.ofInt(hoverBg.getAlpha(), 0);
                animator.setDuration(110);
                animator.addUpdateListener(a -> {
                    hoverBg.setAlpha((Integer) a.getAnimatedValue());
                    card.invalidate();
                });
                animator.start();
            }
        }
        hoverInto = -1;
    }

    private void animateVisibleRows() {
        int first = list.getFirstVisiblePosition();
        int count = list.getChildCount();
        for (int i = 0; i < count; i++) {
            View child = list.getChildAt(i);
            float target = targetOffset(first + i);
            if (Math.abs(child.getTranslationY() - target) < 0.5f) {
                continue;
            }
            child.animate()
                    .translationY(target)
                    .setDuration(150)
                    .setInterpolator(new DecelerateInterpolator())
                    .start();
        }
    }

    /** 松手：优先判断是否移入某个文件夹；否则按槽位提交排序并做落位动画。 */
    private void finishDrag() {
        if (!dragging) return;
        dragging = false;

        // 手指停留在某个文件夹行中部 → 移入该文件夹
        int insertTarget = hoverInto;
        resetHoverScale();
        if (insertTarget >= 2 && insertTarget < folders.size() && insertTarget != dragFrom
                && dragFrom >= 2 && dragFrom < folders.size()) {
            Folder child = folders.get(dragFrom);
            Folder parent = folders.get(insertTarget);
            if (FolderParents.wouldCycle(this, parent.bucketId, child.bucketId)) {
                Toast.makeText(this, "不能把文件夹移入它自己或它的子文件夹", Toast.LENGTH_SHORT).show();
            } else {
                FolderParents.set(this, child.bucketId, parent.bucketId);
                FolderOrder.remove(this, child.bucketId);
                if (PinnedFolders.isPinned(this, child.bucketId)) {
                    PinnedFolders.toggle(this, child.bucketId);
                }
                String parentName = FolderNames.get(this, parent.bucketId);
                if (parentName.isEmpty()) parentName = parent.name;
                Toast.makeText(this, "已把「" + child.name + "」移入「" + parentName + "」",
                        Toast.LENGTH_SHORT).show();

                // 被移入的行：向右淡出，再从列表消失
                final View leaving = rowAt(dragFrom);
                if (leaving != null) {
                    leaving.setVisibility(View.VISIBLE);
                    leaving.setAlpha(1f);
                    leaving.animate()
                            .alpha(0f)
                            .translationX(dp(30))
                            .scaleX(0.94f)
                            .scaleY(0.94f)
                            .setDuration(170)
                            .setInterpolator(new DecelerateInterpolator())
                            .start();
                }
                dragFrom = -1;
                dropPos = -1;
                dragRowHeight = 0;
                dragMoved = false;
                list.postDelayed(this::loadFolders, 160);
                return;
            }
            dragFrom = -1;
            dropPos = -1;
            dragRowHeight = 0;
            dragMoved = false;
            adapter.notifyDataSetChanged();
            loadFolders();
            return;
        }

        int target = dropPos;
        if (target < 2 || target >= folders.size()) target = dragFrom;
        if (target != dragFrom && dragFrom >= 2 && dragFrom < folders.size()) {
            Folder moving = folders.remove(dragFrom);
            folders.add(target, moving);
            dragMoved = true;
        }
        boolean moved = dragMoved;
        dragFrom = -1;
        dropPos = -1;
        dragRowHeight = 0;
        dragMoved = false;
        adapter.notifyDataSetChanged();
        if (moved) saveFolderOrder();
        final int settlePos = target;
        list.post(() -> settleRow(settlePos));
    }

    private void settleRow(int position) {
        int first = list.getFirstVisiblePosition();
        int index = position - first;
        if (index < 0 || index >= list.getChildCount()) return;
        View child = list.getChildAt(index);
        if (child == null) return;
        child.setAlpha(0.55f);
        child.setScaleX(1.045f);
        child.setScaleY(1.045f);
        child.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(170)
                .setInterpolator(new DecelerateInterpolator())
                .start();
    }

    /** 拖影：行快照放大 5% 并居中跟随手指，营造“拎起来”的悬浮感。 */
    private final class LiftedShadow extends View.DragShadowBuilder {
        private final float scale = 1.05f;

        LiftedShadow(View view) {
            super(view);
        }

        @Override
        public void onProvideShadowMetrics(Point size, Point touch) {
            View view = getView();
            int w = Math.round(view.getWidth() * scale);
            int h = Math.round(view.getHeight() * scale);
            size.set(w, h);
            touch.set(w / 2, h / 2);
        }

        @Override
        public void onDrawShadow(Canvas canvas) {
            canvas.save();
            canvas.scale(scale, scale);
            super.onDrawShadow(canvas);
            canvas.restore();
        }
    }

    private void saveFolderOrder() {
        List<String> ids = new ArrayList<>();
        for (int i = 2; i < folders.size(); i++) {
            ids.add(folders.get(i).bucketId);
        }
        FolderOrder.save(this, ids);
    }

    private void loadFolders() {
        executor.execute(() -> {
            // 真实文件夹按轻影内的移动记录计算归属：移动到别处的视频会从原文件夹消失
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

            // 自建文件夹（轻影内的虚拟文件夹），与真实文件夹一起参与拖动排序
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

            // 文件夹层级：被移入其他文件夹的不再出现在顶层
            Map<String, String> parents = FolderParents.map(this);
            Map<String, List<Folder>> childrenOf = new LinkedHashMap<>();
            for (Folder f : all.values()) {
                String p = parents.get(f.bucketId);
                if (p != null && !p.isEmpty() && all.containsKey(p)) {
                    childrenOf.computeIfAbsent(p, k -> new ArrayList<>()).add(f);
                }
            }
            for (Folder f : all.values()) {
                List<Folder> ch = childrenOf.get(f.bucketId);
                if (ch != null) f.subfolders = ch.size();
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

            // 其余顶层文件夹：按用户拖动保存的顺序排列；未记录的置顶优先，再保持原始顺序
            List<String> savedOrder = FolderOrder.get(this);
            Set<String> pinned = PinnedFolders.get(this);
            Set<String> added = new HashSet<>();
            for (String id : savedOrder) {
                Folder folder = all.get(id);
                if (folder != null && !parents.containsKey(id) && added.add(id)) result.add(folder);
            }
            for (Folder folder : all.values()) {
                if (pinned.contains(folder.bucketId) && !parents.containsKey(folder.bucketId)
                        && added.add(folder.bucketId)) {
                    result.add(folder);
                }
            }
            for (Folder folder : all.values()) {
                if (!parents.containsKey(folder.bucketId) && added.add(folder.bucketId)) {
                    result.add(folder);
                }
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
                    folderCount.setText("共 " + folderTotal + " 个文件夹 · 长按拖动或叠放");
                }
            });
        });
    }

    private void showNewFolderDialog() {
        if (MemberStore.customFolderLimitReached(this)) {
            new AlertDialog.Builder(this)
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
                    FolderParents.deleteFolder(this, folder.bucketId);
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
            if (folder.subfolders > 0) meta += " · " + folder.subfolders + " 个子文件夹";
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

            // 拖动期间回收复用的行也要带上正确的让位位移；被拖项保持占位隐藏
            View cardView = view.findViewById(R.id.card);
            if (dragging) {
                view.setTranslationY(targetOffset(position));
                view.setVisibility(position == dragFrom ? View.INVISIBLE : View.VISIBLE);
                if (cardView != null && position != hoverInto) {
                    cardView.setForeground(null);
                }
            } else {
                view.setTranslationY(0);
                view.setTranslationX(0);
                view.setScaleX(1f);
                view.setScaleY(1f);
                view.setAlpha(1f);
                view.setVisibility(View.VISIBLE);
                if (cardView != null) {
                    cardView.setForeground(null);
                }
            }
            return view;
        }
    }
}
