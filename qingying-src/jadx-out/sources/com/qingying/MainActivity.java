package com.qingying;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.DragEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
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
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public class MainActivity extends Activity {
    private static final int REQ_PERM = 100;
    private FolderAdapter adapter;
    private LinearLayout empty;
    private TextView emptyText;
    private TextView folderCount;
    private TextView grantBtn;
    private GradientDrawable hoverBg;
    private ListView list;
    private final List<Folder> folders = new ArrayList();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private boolean dragging = false;
    private boolean dragMoved = false;
    private int dragFrom = -1;
    private int dropPos = -1;
    private int dragRowHeight = 0;
    private int hoverInto = -1;

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public class FolderAdapter extends BaseAdapter {
        private FolderAdapter() {
        }

        public /* synthetic */ void lambda$getView$0(Folder folder, View view) {
            MainActivity.this.showFolderMenu(folder);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return MainActivity.this.folders.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return MainActivity.this.folders.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            String str;
            int i2;
            String str2;
            int i3 = 0;
            if (view == null) {
                view = MainActivity.this.getLayoutInflater().inflate(R.layout.row_folder, viewGroup, false);
            }
            Folder folder = (Folder) MainActivity.this.folders.get(i);
            ((TextView) view.findViewById(R.id.name)).setText(folder.name);
            if (folder.custom) {
                StringBuilder sb = new StringBuilder();
                String str3 = folder.defaultName;
                if (str3 != null && !folder.name.equals(str3)) {
                    str2 = "原名 " + folder.defaultName + " · ";
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append("自建文件夹 · ");
                sb.append(folder.count);
                sb.append(" 个视频");
                str = sb.toString();
            } else {
                String str4 = folder.defaultName;
                if (str4 != null && !folder.name.equals(str4)) {
                    str = "原名 " + folder.defaultName + " · " + folder.count + " 个视频";
                } else {
                    str = folder.count + " 个视频";
                }
            }
            if ("__history__".equals(folder.bucketId) && folder.count == 0) {
                str = "暂无记录，播放视频后自动保存";
            }
            if (folder.subfolders > 0) {
                str = str + " · " + folder.subfolders + " 个子文件夹";
            }
            if (folder.totalMs > 0) {
                str = str + " · " + Fmt.duration(folder.totalMs);
            }
            ((TextView) view.findViewById(R.id.meta)).setText(str);
            View findViewById = view.findViewById(R.id.pin);
            if (!MainActivity.this.isFixed(folder) && PinnedFolders.isPinned(MainActivity.this, folder.bucketId)) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            findViewById.setVisibility(i2);
            TextView textView = (TextView) view.findViewById(R.id.more);
            if (MainActivity.this.isFixed(folder)) {
                textView.setVisibility(8);
                textView.setOnClickListener(null);
            } else {
                textView.setVisibility(0);
                textView.setOnClickListener(new p(this, folder, 0));
            }
            if (folder.coverId > 0) {
                ThumbLoader.load(MainActivity.this, (ImageView) view.findViewById(R.id.thumb), folder.coverId);
            } else {
                view.findViewById(R.id.thumb).setTag(null);
                ((ImageView) view.findViewById(R.id.thumb)).setImageResource(R.drawable.ic_video);
            }
            View findViewById2 = view.findViewById(R.id.card);
            if (MainActivity.this.dragging) {
                view.setTranslationY(MainActivity.this.targetOffset(i));
                if (i == MainActivity.this.dragFrom) {
                    i3 = 4;
                }
                view.setVisibility(i3);
                if (findViewById2 != null && i != MainActivity.this.hoverInto) {
                    findViewById2.setForeground(null);
                    return view;
                }
            } else {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setAlpha(1.0f);
                view.setVisibility(0);
                if (findViewById2 != null) {
                    findViewById2.setForeground(null);
                }
            }
            return view;
        }

        public /* synthetic */ FolderAdapter(MainActivity mainActivity, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public final class LiftedShadow extends View.DragShadowBuilder {
        private final float scale;

        public LiftedShadow(View view) {
            super(view);
            this.scale = 1.05f;
        }

        @Override // android.view.View.DragShadowBuilder
        public void onDrawShadow(Canvas canvas) {
            canvas.save();
            canvas.scale(1.05f, 1.05f);
            super.onDrawShadow(canvas);
            canvas.restore();
        }

        @Override // android.view.View.DragShadowBuilder
        public void onProvideShadowMetrics(Point point, Point point2) {
            View view = getView();
            int round = Math.round(view.getWidth() * 1.05f);
            int round2 = Math.round(view.getHeight() * 1.05f);
            point.set(round, round2);
            point2.set(round / 2, round2 / 2);
        }
    }

    private void animateVisibleRows() {
        int firstVisiblePosition = this.list.getFirstVisiblePosition();
        int childCount = this.list.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.list.getChildAt(i);
            float targetOffset = targetOffset(firstVisiblePosition + i);
            if (Math.abs(childAt.getTranslationY() - targetOffset) >= 0.5f) {
                childAt.animate().translationY(targetOffset).setDuration(150L).setInterpolator(new DecelerateInterpolator()).start();
            }
        }
    }

    private int clampSlot(int i) {
        return Math.max(2, Math.min(i, this.folders.size() - 1));
    }

    private void confirmDeleteCustomFolder(Folder folder) {
        String idOf = CustomFolders.idOf(folder.bucketId);
        new AlertDialog.Builder(this).setTitle("删除文件夹").setMessage("确定删除自建文件夹「" + folder.name + "」吗？不会删除手机里的视频。").setPositiveButton("删除", new d(this, idOf, folder, 0)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this).setTitle("退出登录").setMessage("退出后本账号的记录仍保留在本机，下次用同一邮箱登录即可恢复。").setPositiveButton("退出", new g(this, 2)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    private int dp(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    private void finishDrag() {
        int i;
        if (!this.dragging) {
            return;
        }
        this.dragging = false;
        int i2 = this.hoverInto;
        resetHoverScale();
        if (i2 >= 2 && i2 < this.folders.size() && i2 != (i = this.dragFrom) && i >= 2 && i < this.folders.size()) {
            Folder folder = this.folders.get(this.dragFrom);
            Folder folder2 = this.folders.get(i2);
            if (FolderParents.wouldCycle(this, folder2.bucketId, folder.bucketId)) {
                Toast.makeText(this, "不能把文件夹移入它自己或它的子文件夹", 0).show();
                this.dragFrom = -1;
                this.dropPos = -1;
                this.dragRowHeight = 0;
                this.dragMoved = false;
                this.adapter.notifyDataSetChanged();
                loadFolders();
                return;
            }
            FolderParents.set(this, folder.bucketId, folder2.bucketId);
            FolderOrder.remove(this, folder.bucketId);
            if (PinnedFolders.isPinned(this, folder.bucketId)) {
                PinnedFolders.toggle(this, folder.bucketId);
            }
            String str = FolderNames.get(this, folder2.bucketId);
            if (str.isEmpty()) {
                str = folder2.name;
            }
            Toast.makeText(this, "已把「" + folder.name + "」移入「" + str + "」", 0).show();
            View rowAt = rowAt(this.dragFrom);
            if (rowAt != null) {
                rowAt.setVisibility(0);
                rowAt.setAlpha(1.0f);
                rowAt.animate().alpha(0.0f).translationX(dp(30)).scaleX(0.94f).scaleY(0.94f).setDuration(170L).setInterpolator(new DecelerateInterpolator()).start();
            }
            this.dragFrom = -1;
            this.dropPos = -1;
            this.dragRowHeight = 0;
            this.dragMoved = false;
            this.list.postDelayed(new c(this, 1), 160L);
            return;
        }
        final int i3 = this.dropPos;
        if (i3 < 2 || i3 >= this.folders.size()) {
            i3 = this.dragFrom;
        }
        int i4 = this.dragFrom;
        if (i3 != i4 && i4 >= 2 && i4 < this.folders.size()) {
            this.folders.add(i3, this.folders.remove(this.dragFrom));
            this.dragMoved = true;
        }
        boolean z = this.dragMoved;
        this.dragFrom = -1;
        this.dropPos = -1;
        this.dragRowHeight = 0;
        this.dragMoved = false;
        this.adapter.notifyDataSetChanged();
        if (z) {
            saveFolderOrder();
        }
        this.list.post(new Runnable() { // from class: com.qingying.h
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.this.lambda$finishDrag$10(i3);
            }
        });
    }

    private void handleDragLocation(int i, int i2) {
        int targetSlotAt;
        int dp = dp(80);
        if (i2 < dp) {
            this.list.scrollListBy(-dp(14));
        } else if (i2 > this.list.getHeight() - dp) {
            this.list.scrollListBy(dp(14));
        }
        int insertTargetAt = insertTargetAt(i2);
        if (insertTargetAt != this.hoverInto) {
            resetHoverScale();
            this.hoverInto = insertTargetAt;
            if (insertTargetAt >= 0) {
                this.dropPos = this.dragFrom;
                animateVisibleRows();
                highlightHoverRow(this.hoverInto);
                View rowAt = rowAt(this.hoverInto);
                if (rowAt != null) {
                    rowAt.performHapticFeedback(4);
                }
            }
        }
        if (this.hoverInto < 0 && (targetSlotAt = targetSlotAt(i2)) != this.dropPos) {
            this.dropPos = targetSlotAt;
            if (targetSlotAt != this.dragFrom) {
                this.dragMoved = true;
            }
            animateVisibleRows();
        }
    }

    private boolean hasPermission() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) {
                return true;
            }
            if (i < 34 || checkSelfPermission("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                return false;
            }
            return true;
        }
        if (checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
            return false;
        }
        return true;
    }

    private void highlightHoverRow(int i) {
        View findViewById;
        View rowAt = rowAt(i);
        if (rowAt == null || (findViewById = rowAt.findViewById(R.id.card)) == null) {
            return;
        }
        if (this.hoverBg == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.hoverBg = gradientDrawable;
            gradientDrawable.setCornerRadius(dp(16));
            this.hoverBg.setColor(638892198);
            this.hoverBg.setStroke(Math.max(2, dp(2)), -15419226);
        }
        this.hoverBg.setAlpha(0);
        findViewById.setForeground(this.hoverBg);
        rowAt.animate().scaleX(1.02f).scaleY(1.02f).setDuration(140L).setInterpolator(new DecelerateInterpolator()).start();
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(150L);
        ofInt.setInterpolator(new DecelerateInterpolator());
        ofInt.addUpdateListener(new j(this, findViewById, 1));
        ofInt.start();
    }

    private int insertTargetAt(int i) {
        if (!MemberStore.isActive(this)) {
            return -1;
        }
        int firstVisiblePosition = this.list.getFirstVisiblePosition();
        int childCount = this.list.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            int i3 = firstVisiblePosition + i2;
            if (i3 != this.dragFrom && i3 >= 2) {
                View childAt = this.list.getChildAt(i2);
                float translationY = childAt.getTranslationY() + childAt.getTop();
                float height = childAt.getHeight();
                float f = i;
                if (f >= (0.3f * height) + translationY && f <= (height * 0.7f) + translationY) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public boolean isFixed(Folder folder) {
        if (!"__favorites__".equals(folder.bucketId) && !"__history__".equals(folder.bucketId)) {
            return false;
        }
        return true;
    }

    public /* synthetic */ void lambda$confirmDeleteCustomFolder$17(String str, Folder folder, DialogInterface dialogInterface, int i) {
        CustomFolders.delete(this, str);
        FolderOrder.remove(this, folder.bucketId);
        FolderParents.deleteFolder(this, folder.bucketId);
        FolderNames.set(this, folder.bucketId, null);
        Toast.makeText(this, "已删除文件夹「" + folder.name + "」", 0).show();
        loadFolders();
    }

    public /* synthetic */ void lambda$confirmLogout$7(DialogInterface dialogInterface, int i) {
        leaveAccount();
    }

    public /* synthetic */ void lambda$highlightHoverRow$8(View view, ValueAnimator valueAnimator) {
        this.hoverBg.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        view.invalidate();
    }

    public static /* synthetic */ List lambda$loadFolders$11(String str) {
        return new ArrayList();
    }

    public /* synthetic */ void lambda$loadFolders$12(List list, int i) {
        String str;
        this.folders.clear();
        this.folders.addAll(list);
        this.adapter.notifyDataSetChanged();
        if (this.folders.isEmpty()) {
            if (hasPermission()) {
                str = "没有找到视频";
            } else {
                str = "需要视频访问权限才能读取视频";
            }
            showEmpty(str, !hasPermission());
            return;
        }
        this.empty.setVisibility(8);
        this.folderCount.setText("共 " + i + " 个文件夹 · 长按拖动或叠放");
    }

    public /* synthetic */ void lambda$loadFolders$13() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Folder folder : VideoStore.effectiveFolders(this)) {
            Folder folder2 = new Folder();
            folder2.bucketId = folder.bucketId;
            folder2.defaultName = folder.defaultName;
            String str = FolderNames.get(this, folder.bucketId);
            if (str.isEmpty()) {
                str = folder.defaultName;
            }
            folder2.name = str;
            folder2.count = folder.count;
            folder2.totalMs = folder.totalMs;
            folder2.coverId = folder.coverId;
            linkedHashMap.put(folder2.bucketId, folder2);
        }
        for (CustomFolders.CustomFolder customFolder : CustomFolders.list(this)) {
            Folder folder3 = new Folder();
            String bucketId = customFolder.bucketId();
            folder3.bucketId = bucketId;
            folder3.defaultName = customFolder.name;
            String str2 = FolderNames.get(this, bucketId);
            if (str2.isEmpty()) {
                str2 = customFolder.name;
            }
            folder3.name = str2;
            folder3.custom = true;
            folder3.coverId = -1L;
            Iterator<String> it = customFolder.videoIds.iterator();
            while (it.hasNext()) {
                try {
                    long parseLong = Long.parseLong(it.next());
                    String targetOf = VideoFolders.targetOf(this, parseLong);
                    if (targetOf == null || targetOf.equals(folder3.bucketId)) {
                        folder3.count++;
                        if (folder3.coverId <= 0) {
                            folder3.coverId = parseLong;
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
            linkedHashMap.put(folder3.bucketId, folder3);
        }
        Map<String, String> map = FolderParents.map(this);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Folder folder4 : linkedHashMap.values()) {
            String str3 = map.get(folder4.bucketId);
            if (str3 != null && !str3.isEmpty() && linkedHashMap.containsKey(str3)) {
                ((List) linkedHashMap2.computeIfAbsent(str3, new Object())).add(folder4);
            }
        }
        for (Folder folder5 : linkedHashMap.values()) {
            List list = (List) linkedHashMap2.get(folder5.bucketId);
            if (list != null) {
                folder5.subfolders = list.size();
            }
        }
        final ArrayList arrayList = new ArrayList();
        List<String> orderedIds = PlayHistoryStore.orderedIds(this);
        Folder folder6 = new Folder();
        folder6.bucketId = "__history__";
        folder6.name = "最近播放";
        folder6.defaultName = "最近播放";
        folder6.count = orderedIds.size();
        if (!orderedIds.isEmpty()) {
            try {
                folder6.coverId = Long.parseLong(orderedIds.get(0));
            } catch (NumberFormatException unused2) {
            }
        }
        arrayList.add(folder6);
        Folder folder7 = new Folder();
        folder7.bucketId = "__favorites__";
        folder7.name = "我的收藏";
        folder7.defaultName = "我的收藏";
        folder7.count = FavoritesStore.get(this).size();
        folder7.coverId = -1L;
        Iterator<String> it2 = FavoritesStore.get(this).iterator();
        while (it2.hasNext()) {
            try {
                folder7.coverId = Long.parseLong(it2.next());
                break;
            } catch (NumberFormatException unused3) {
            }
        }
        arrayList.add(folder7);
        List<String> list2 = FolderOrder.get(this);
        Set<String> set = PinnedFolders.get(this);
        HashSet hashSet = new HashSet();
        for (String str4 : list2) {
            Folder folder8 = (Folder) linkedHashMap.get(str4);
            if (folder8 != null && !map.containsKey(str4) && hashSet.add(str4)) {
                arrayList.add(folder8);
            }
        }
        for (Folder folder9 : linkedHashMap.values()) {
            if (set.contains(folder9.bucketId) && !map.containsKey(folder9.bucketId) && hashSet.add(folder9.bucketId)) {
                arrayList.add(folder9);
            }
        }
        for (Folder folder10 : linkedHashMap.values()) {
            if (!map.containsKey(folder10.bucketId) && hashSet.add(folder10.bucketId)) {
                arrayList.add(folder10);
            }
        }
        final int size = linkedHashMap.size();
        runOnUiThread(new Runnable() { // from class: com.qingying.f
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.this.lambda$loadFolders$12(arrayList, size);
            }
        });
    }

    public /* synthetic */ void lambda$onCreate$0(AdapterView adapterView, View view, int i, long j) {
        Folder folder = this.folders.get(i);
        Intent intent = new Intent(this, (Class<?>) VideoListActivity.class);
        intent.putExtra("bucketId", folder.bucketId);
        intent.putExtra("bucketName", folder.name);
        startActivity(intent);
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        requestPermission();
    }

    public /* synthetic */ void lambda$onCreate$2(View view) {
        showNewFolderDialog();
    }

    public /* synthetic */ void lambda$onCreate$3(View view) {
        showAccountPanel();
    }

    public /* synthetic */ boolean lambda$onCreate$4(AdapterView adapterView, View view, int i, long j) {
        if (isFixed(this.folders.get(i))) {
            Toast.makeText(this, "「最近播放」和「我的收藏」固定在顶部，不能拖动", 0).show();
            return true;
        }
        startFolderDrag(view, i);
        return true;
    }

    public /* synthetic */ boolean lambda$onCreate$5(View view, DragEvent dragEvent) {
        int action = dragEvent.getAction();
        if (action == 1) {
            return this.dragging;
        }
        if (action == 2) {
            if (this.dragging) {
                handleDragLocation((int) dragEvent.getX(), (int) dragEvent.getY());
            }
            return true;
        }
        if ((action == 4 || action == 3) && action == 4) {
            finishDrag();
        }
        return true;
    }

    public /* synthetic */ void lambda$resetHoverScale$9(View view, ValueAnimator valueAnimator) {
        this.hoverBg.setAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        view.invalidate();
    }

    public /* synthetic */ void lambda$showAccountPanel$6(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            startActivity(new Intent(this, (Class<?>) MemberActivity.class));
        } else if (i == 1) {
            leaveAccount();
        } else {
            confirmLogout();
        }
    }

    public /* synthetic */ void lambda$showFolderMenu$16(List list, Folder folder, DialogInterface dialogInterface, int i) {
        StringBuilder sb;
        int intValue = ((Integer) list.get(i)).intValue();
        if (intValue == 0) {
            showRenameDialog(folder);
            return;
        }
        if (intValue == 1) {
            boolean z = PinnedFolders.toggle(this, folder.bucketId);
            if (z) {
                moveToTopOfOrder(folder.bucketId);
            }
            if (z) {
                sb = new StringBuilder("已置顶「");
            } else {
                sb = new StringBuilder("已取消置顶「");
            }
            sb.append(folder.name);
            sb.append("」");
            Toast.makeText(this, sb.toString(), 0).show();
            loadFolders();
            return;
        }
        if (intValue == 2) {
            FolderNames.set(this, folder.bucketId, null);
            Toast.makeText(this, "已恢复原名「" + folder.defaultName + "」", 0).show();
            loadFolders();
            return;
        }
        if (intValue == 3) {
            confirmDeleteCustomFolder(folder);
        }
    }

    public /* synthetic */ void lambda$showNewFolderDialog$14(DialogInterface dialogInterface, int i) {
        startActivity(new Intent(this, (Class<?>) MemberActivity.class));
    }

    public /* synthetic */ void lambda$showNewFolderDialog$15(EditText editText, AlertDialog alertDialog, View view) {
        String trim = editText.getText().toString().replaceAll("\\s+", " ").trim();
        if (trim.isEmpty()) {
            editText.setError("名称不能为空");
            return;
        }
        if (trim.length() > 24) {
            editText.setError("名称最多 24 个字");
            return;
        }
        FolderOrder.moveToFront(this, CustomFolders.create(this, trim).bucketId());
        alertDialog.dismiss();
        Toast.makeText(this, "已新建文件夹「" + trim + "」", 0).show();
        loadFolders();
    }

    public /* synthetic */ void lambda$showRenameDialog$18(EditText editText, Folder folder, AlertDialog alertDialog, View view) {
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
        loadFolders();
    }

    public /* synthetic */ void lambda$showRenameDialog$19(Folder folder, AlertDialog alertDialog, View view) {
        FolderNames.set(this, folder.bucketId, null);
        alertDialog.dismiss();
        Toast.makeText(this, "已恢复原文件夹名", 0).show();
        loadFolders();
    }

    private void leaveAccount() {
        AccountStore.logout(this);
        Intent intent = new Intent(this, (Class<?>) LoginActivity.class);
        intent.addFlags(268468224);
        startActivity(intent);
        finish();
    }

    public void loadFolders() {
        this.executor.execute(new c(this, 0));
    }

    private String memberStatus() {
        if (!MemberStore.isActive(this)) {
            return "未开通";
        }
        if (MemberStore.isLifetime(this)) {
            return "永久会员";
        }
        return "剩余 " + MemberStore.daysLeft(this) + " 天";
    }

    private void moveToTopOfOrder(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        for (int i = 2; i < this.folders.size(); i++) {
            String str2 = this.folders.get(i).bucketId;
            if (!str2.equals(str)) {
                arrayList.add(str2);
            }
        }
        FolderOrder.save(this, arrayList);
    }

    private void requestPermission() {
        String str;
        if (Build.VERSION.SDK_INT >= 33) {
            str = "android.permission.READ_MEDIA_VIDEO";
        } else {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        requestPermissions(new String[]{str}, REQ_PERM);
    }

    private void resetHoverScale() {
        GradientDrawable gradientDrawable;
        int i = this.hoverInto;
        if (i < 0) {
            return;
        }
        View rowAt = rowAt(i);
        if (rowAt != null) {
            View findViewById = rowAt.findViewById(R.id.card);
            rowAt.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).setInterpolator(new DecelerateInterpolator()).start();
            if (findViewById != null && (gradientDrawable = this.hoverBg) != null) {
                ValueAnimator ofInt = ValueAnimator.ofInt(gradientDrawable.getAlpha(), 0);
                ofInt.setDuration(110L);
                ofInt.addUpdateListener(new j(this, findViewById, 0));
                ofInt.start();
            }
        }
        this.hoverInto = -1;
    }

    private View rowAt(int i) {
        int firstVisiblePosition = i - this.list.getFirstVisiblePosition();
        if (firstVisiblePosition >= 0 && firstVisiblePosition < this.list.getChildCount()) {
            return this.list.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private void saveFolderOrder() {
        ArrayList arrayList = new ArrayList();
        for (int i = 2; i < this.folders.size(); i++) {
            arrayList.add(this.folders.get(i).bucketId);
        }
        FolderOrder.save(this, arrayList);
    }

    /* renamed from: settleRow */
    public void lambda$finishDrag$10(int i) {
        View childAt;
        int firstVisiblePosition = i - this.list.getFirstVisiblePosition();
        if (firstVisiblePosition >= 0 && firstVisiblePosition < this.list.getChildCount() && (childAt = this.list.getChildAt(firstVisiblePosition)) != null) {
            childAt.setAlpha(0.55f);
            childAt.setScaleX(1.045f);
            childAt.setScaleY(1.045f);
            childAt.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(170L).setInterpolator(new DecelerateInterpolator()).start();
        }
    }

    private void showAccountPanel() {
        String currentEmail = AccountStore.currentEmail(this);
        if (currentEmail == null) {
            return;
        }
        new AlertDialog.Builder(this).setTitle(currentEmail).setItems(new String[]{"会员中心 · " + memberStatus(), "切换账号", "退出登录"}, new g(this, 1)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    private void showEmpty(String str, boolean z) {
        int i = 0;
        this.empty.setVisibility(0);
        this.emptyText.setText(str);
        TextView textView = this.grantBtn;
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
        this.folderCount.setText("");
    }

    public void showFolderMenu(Folder folder) {
        String str;
        boolean isPinned = PinnedFolders.isPinned(this, folder.bucketId);
        boolean has = FolderNames.has(this, folder.bucketId);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add("重命名文件夹");
        arrayList2.add(0);
        if (isPinned) {
            str = "取消置顶";
        } else {
            str = "置顶文件夹";
        }
        arrayList.add(str);
        arrayList2.add(1);
        if (has) {
            arrayList.add("恢复原文件夹名");
            arrayList2.add(2);
        }
        if (folder.custom) {
            arrayList.add("删除文件夹");
            arrayList2.add(3);
        }
        new AlertDialog.Builder(this).setTitle(folder.name).setItems((CharSequence[]) arrayList.toArray(new String[0]), new d(this, arrayList2, folder, 1)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    private void showNewFolderDialog() {
        if (MemberStore.customFolderLimitReached(this)) {
            new AlertDialog.Builder(this).setTitle("自建文件夹已满").setMessage(MemberStore.limitMessage()).setPositiveButton("了解会员", new g(this, 0)).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
            return;
        }
        EditText editText = new EditText(this);
        editText.setSingleLine(true);
        editText.setInputType(1);
        editText.setHint("输入文件夹名称");
        int dp = dp(20);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setPadding(dp, dp / 3, dp, 0);
        frameLayout.addView(editText, new FrameLayout.LayoutParams(-1, -2));
        AlertDialog create = new AlertDialog.Builder(this).setTitle("新建文件夹").setMessage("在轻影里新建一个自建文件夹，可自由添加本地视频，不会改动手机里的真实文件夹。").setView(frameLayout).setPositiveButton("创建", (DialogInterface.OnClickListener) null).setNegativeButton("取消", (DialogInterface.OnClickListener) null).create();
        create.show();
        create.getButton(-1).setOnClickListener(new k(this, editText, create, 2));
    }

    private void showRenameDialog(Folder folder) {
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
        int dp = dp(20);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setPadding(dp, dp / 3, dp, 0);
        frameLayout.addView(editText, new FrameLayout.LayoutParams(-1, -2));
        AlertDialog create = new AlertDialog.Builder(this).setTitle("重命名文件夹").setMessage("仅修改轻影内的显示名称，不会改动手机里的真实文件夹。").setView(frameLayout).setPositiveButton("保存", (DialogInterface.OnClickListener) null).setNegativeButton("取消", (DialogInterface.OnClickListener) null).setNeutralButton("恢复原名", (DialogInterface.OnClickListener) null).create();
        create.show();
        create.getButton(-1).setOnClickListener(new i(this, editText, folder, create, 0));
        Button button = create.getButton(-3);
        if (button == null) {
            return;
        }
        if (!FolderNames.has(this, folder.bucketId)) {
            button.setVisibility(8);
        } else {
            button.setOnClickListener(new k(this, folder, create, 0));
        }
    }

    private float slotHeight() {
        int i = this.dragRowHeight;
        if (i > 0) {
            return i;
        }
        return dp(72);
    }

    private void startFolderDrag(View view, int i) {
        this.dragging = true;
        this.dragMoved = false;
        this.dragFrom = i;
        this.dropPos = i;
        this.dragRowHeight = view.getHeight();
        view.performHapticFeedback(0);
        view.setTranslationY(0.0f);
        view.setVisibility(4);
        if (!view.startDragAndDrop(ClipData.newPlainText("folder", String.valueOf(i)), new LiftedShadow(view), null, 0)) {
            this.dragging = false;
            this.dragFrom = -1;
            this.dropPos = -1;
            this.dragRowHeight = 0;
            view.setVisibility(0);
        }
    }

    public float targetOffset(int i) {
        int i2;
        if (this.dragging && (i2 = this.dragFrom) >= 0 && i != i2) {
            float slotHeight = slotHeight();
            int i3 = this.dragFrom;
            if (i3 < i && i <= this.dropPos) {
                return -slotHeight;
            }
            if (this.dropPos <= i && i < i3) {
                return slotHeight;
            }
        }
        return 0.0f;
    }

    private int targetSlotAt(int i) {
        int firstVisiblePosition = this.list.getFirstVisiblePosition();
        int childCount = this.list.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.list.getChildAt(i2);
            int i3 = firstVisiblePosition + i2;
            if (i3 == this.dragFrom) {
                if (i >= childAt.getTop() && i <= childAt.getBottom()) {
                    return this.dropPos;
                }
            } else {
                float translationY = childAt.getTranslationY() + childAt.getTop();
                float height = childAt.getHeight() + translationY;
                float f = i;
                if (f < translationY) {
                    return clampSlot(visualSlot(i3));
                }
                if (f <= height) {
                    int visualSlot = visualSlot(i3);
                    if (f > (childAt.getHeight() / 2.0f) + translationY) {
                        visualSlot++;
                    }
                    return clampSlot(visualSlot);
                }
            }
        }
        return clampSlot(this.folders.size() - 1);
    }

    private int visualSlot(int i) {
        int i2 = this.dragFrom;
        if (i == i2) {
            return this.dropPos;
        }
        if (i2 < i && i <= this.dropPos) {
            return i - 1;
        }
        if (this.dropPos <= i && i < i2) {
            return i + 1;
        }
        return i;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!AccountStore.isLoggedIn(this)) {
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_main);
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setSystemUiVisibility(16);
        }
        this.list = (ListView) findViewById(R.id.list);
        this.empty = (LinearLayout) findViewById(R.id.empty);
        this.emptyText = (TextView) findViewById(R.id.emptyText);
        this.grantBtn = (TextView) findViewById(R.id.grantBtn);
        this.folderCount = (TextView) findViewById(R.id.folderCount);
        FolderAdapter folderAdapter = new FolderAdapter();
        this.adapter = folderAdapter;
        this.list.setAdapter((ListAdapter) folderAdapter);
        final int i = 0;
        this.list.setOnItemClickListener(new l(this, 0));
        this.grantBtn.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.m
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.b.lambda$onCreate$1(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$2(view);
                        return;
                    default:
                        this.b.lambda$onCreate$3(view);
                        return;
                }
            }
        });
        final int i2 = 1;
        findViewById(R.id.newFolderBtn).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.m
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.b.lambda$onCreate$1(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$2(view);
                        return;
                    default:
                        this.b.lambda$onCreate$3(view);
                        return;
                }
            }
        });
        TextView textView = (TextView) findViewById(R.id.accountBtn);
        String nickname = AccountStore.nickname(AccountStore.currentEmail(this));
        if (!nickname.isEmpty()) {
            textView.setText(new String(Character.toChars(nickname.codePointAt(0))).toUpperCase());
            ((TextView) findViewById(R.id.subTitle)).setText("本地视频 · ".concat(nickname));
        } else {
            textView.setText("?");
        }
        final int i3 = 2;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.m
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.b.lambda$onCreate$1(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$2(view);
                        return;
                    default:
                        this.b.lambda$onCreate$3(view);
                        return;
                }
            }
        });
        this.list.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: com.qingying.n
            @Override // android.widget.AdapterView.OnItemLongClickListener
            public final boolean onItemLongClick(AdapterView adapterView, View view, int i4, long j) {
                boolean lambda$onCreate$4;
                lambda$onCreate$4 = MainActivity.this.lambda$onCreate$4(adapterView, view, i4, j);
                return lambda$onCreate$4;
            }
        });
        this.list.setOnDragListener(new View.OnDragListener() { // from class: com.qingying.o
            @Override // android.view.View.OnDragListener
            public final boolean onDrag(View view, DragEvent dragEvent) {
                boolean lambda$onCreate$5;
                lambda$onCreate$5 = MainActivity.this.lambda$onCreate$5(view, dragEvent);
                return lambda$onCreate$5;
            }
        });
        if (hasPermission()) {
            loadFolders();
        } else {
            requestPermission();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == REQ_PERM) {
            if (hasPermission()) {
                loadFolders();
            } else {
                showEmpty("需要视频访问权限才能读取视频", true);
            }
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (hasPermission()) {
            loadFolders();
        }
    }
}
