package com.qingying;

import android.app.Activity;
import android.content.ContentUris;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.provider.Settings;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
/* loaded from: classes.dex */
public class PlayerActivity extends Activity implements SurfaceHolder.Callback {
    private static final float BOOST_SPEED = 3.0f;
    private static final long DOUBLE_TAP_MS = 300;
    private static final long LONG_PRESS_MS = 350;
    private static final long SAVE_INTERVAL_MS = 10000;
    private static final float[] SPEEDS = {0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    private boolean adjustingBrightness;
    private boolean adjustingVolume;
    private AudioManager audioManager;
    private View badge;
    private TextView badgeText;
    private boolean boosting;
    private View brightnessPanel;
    private ProgressBar brightnessProgress;
    private float brightnessStart;
    private String bucketId;
    private View controls;
    private long currentId;
    private long downAt;
    private float downX;
    private float downY;
    private TextView favBtn;
    private boolean finished;
    private TextView hint;
    private int index;
    private int lastPosition;
    private long lastTapAt;
    private boolean leftZone;
    private ImageView lockBtn;
    private TextView nextBtn;
    private Runnable pendingTap;
    private TextView playView;
    private MediaPlayer player;
    private PlaylistAdapter playlistAdapter;
    private View playlistPanel;
    private TextView playlistTitle;
    private SharedPreferences prefs;
    private boolean prepared;
    private TextView prevBtn;
    private boolean rewinding;
    private boolean rightZone;
    private boolean rotationLocked;
    private int scrubStartMs;
    private int scrubTargetMs;
    private boolean scrubbing;
    private SeekBar seekBar;
    private Drawable speedLockIcon;
    private boolean speedLocked;
    private TextView speedView;
    private SurfaceView surface;
    private TextView timeView;
    private TextView titleView;
    private Uri videoUri;
    private int volumeMax;
    private View volumePanel;
    private ProgressBar volumeProgress;
    private int volumeStart;
    private final Handler ui = new Handler(Looper.getMainLooper());
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private long frameMs = 40;
    private final List<Video> playlist = new ArrayList();
    private float speed = 1.0f;
    private long lastSavedBucket = -1;
    private final Runnable hideBadge = new w(this, 1);
    private final Runnable hideVolumePanel = new w(this, 2);
    private final Runnable hideBrightnessPanel = new w(this, 3);
    private final Runnable hideControls = new w(this, 4);
    private final Runnable tick = new Runnable() { // from class: com.qingying.PlayerActivity.1
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PlayerActivity.this.prepared && PlayerActivity.this.player != null) {
                int currentPosition = PlayerActivity.this.player.getCurrentPosition();
                int max = Math.max(1, PlayerActivity.this.player.getDuration());
                PlayerActivity.this.seekBar.setMax(max);
                if (!PlayerActivity.this.scrubbing) {
                    PlayerActivity.this.seekBar.setProgress(currentPosition);
                    PlayerActivity.this.timeView.setText(Fmt.duration(currentPosition) + " / " + Fmt.duration(max));
                }
                if (!PlayerActivity.this.scrubbing) {
                    long j = currentPosition / PlayerActivity.SAVE_INTERVAL_MS;
                    if (j != PlayerActivity.this.lastSavedBucket) {
                        PlayerActivity.this.lastSavedBucket = j;
                        PlayerActivity.this.recordHistory();
                    }
                }
                PlayerActivity.this.updatePlayIcon();
                PlayerActivity.this.ui.postDelayed(this, 400L);
            }
        }
    };
    private final Runnable startBoost = new w(this, 5);
    private final Runnable rewindStep = new Runnable() { // from class: com.qingying.PlayerActivity.2
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PlayerActivity.this.rewinding && PlayerActivity.this.player != null && PlayerActivity.this.prepared) {
                PlayerActivity.this.seek(Math.max(0, PlayerActivity.this.player.getCurrentPosition() - 1200));
                PlayerActivity.this.ui.postDelayed(this, 130L);
            }
        }
    };
    private final Runnable startRewind = new w(this, 6);

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* renamed from: com.qingying.PlayerActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PlayerActivity.this.prepared && PlayerActivity.this.player != null) {
                int currentPosition = PlayerActivity.this.player.getCurrentPosition();
                int max = Math.max(1, PlayerActivity.this.player.getDuration());
                PlayerActivity.this.seekBar.setMax(max);
                if (!PlayerActivity.this.scrubbing) {
                    PlayerActivity.this.seekBar.setProgress(currentPosition);
                    PlayerActivity.this.timeView.setText(Fmt.duration(currentPosition) + " / " + Fmt.duration(max));
                }
                if (!PlayerActivity.this.scrubbing) {
                    long j = currentPosition / PlayerActivity.SAVE_INTERVAL_MS;
                    if (j != PlayerActivity.this.lastSavedBucket) {
                        PlayerActivity.this.lastSavedBucket = j;
                        PlayerActivity.this.recordHistory();
                    }
                }
                PlayerActivity.this.updatePlayIcon();
                PlayerActivity.this.ui.postDelayed(this, 400L);
            }
        }
    }

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* renamed from: com.qingying.PlayerActivity$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PlayerActivity.this.rewinding && PlayerActivity.this.player != null && PlayerActivity.this.prepared) {
                PlayerActivity.this.seek(Math.max(0, PlayerActivity.this.player.getCurrentPosition() - 1200));
                PlayerActivity.this.ui.postDelayed(this, 130L);
            }
        }
    }

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* renamed from: com.qingying.PlayerActivity$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements SeekBar.OnSeekBarChangeListener {
        public AnonymousClass3() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                PlayerActivity.this.timeView.setText(Fmt.duration(i) + " / " + Fmt.duration(seekBar.getMax()));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            PlayerActivity.this.ui.removeCallbacks(PlayerActivity.this.hideControls);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            PlayerActivity.this.seek(seekBar.getProgress());
            PlayerActivity.this.setControlsVisible(true);
        }
    }

    /* compiled from: r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc */
    /* loaded from: classes.dex */
    public class PlaylistAdapter extends BaseAdapter {
        private PlaylistAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return PlayerActivity.this.playlist.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return PlayerActivity.this.playlist.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            boolean z;
            int i2;
            int i3 = 0;
            if (view == null) {
                view = PlayerActivity.this.getLayoutInflater().inflate(R.layout.row_playlist_item, viewGroup, false);
            }
            Video video = (Video) PlayerActivity.this.playlist.get(i);
            TextView textView = (TextView) view.findViewById(R.id.itemName);
            textView.setText(video.name);
            if (i == PlayerActivity.this.index) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i2 = -8407809;
            } else {
                i2 = -2234898;
            }
            textView.setTextColor(i2);
            View findViewById = view.findViewById(R.id.itemMark);
            if (!z) {
                i3 = 8;
            }
            findViewById.setVisibility(i3);
            return view;
        }

        public /* synthetic */ PlaylistAdapter(PlayerActivity playerActivity, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private void adjustVideoSize() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            try {
                int videoWidth = mediaPlayer.getVideoWidth();
                int videoHeight = this.player.getVideoHeight();
                if (videoWidth > 0 && videoHeight > 0) {
                    View view = (View) this.surface.getParent();
                    int width = view.getWidth();
                    int height = view.getHeight();
                    if (width > 0 && height > 0) {
                        float f = videoWidth / videoHeight;
                        float f2 = width;
                        float f3 = height;
                        if (f > f2 / f3) {
                            height = Math.round(f2 / f);
                        } else {
                            width = Math.round(f3 * f);
                        }
                        ViewGroup.LayoutParams layoutParams = this.surface.getLayoutParams();
                        if (layoutParams.width != width || layoutParams.height != height) {
                            layoutParams.width = width;
                            layoutParams.height = height;
                            this.surface.setLayoutParams(layoutParams);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    private void applySpeed(float f) {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null && this.prepared) {
            try {
                if (mediaPlayer.isPlaying()) {
                    PlaybackParams playbackParams = this.player.getPlaybackParams();
                    playbackParams.setSpeed(f);
                    this.player.setPlaybackParams(playbackParams);
                }
            } catch (Exception unused) {
            }
        }
    }

    private void cancelLongPress() {
        this.ui.removeCallbacks(this.startBoost);
        this.ui.removeCallbacks(this.startRewind);
    }

    private void cancelPendingTap() {
        Runnable runnable = this.pendingTap;
        if (runnable != null) {
            this.ui.removeCallbacks(runnable);
            this.pendingTap = null;
        }
    }

    private void captureFrame() {
        if (!MemberStore.isActive(this)) {
            MemberGate.show(this, "屏幕截图");
            return;
        }
        if (this.prepared && this.player != null) {
            if (Build.VERSION.SDK_INT <= 28 && checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 200);
                Toast.makeText(this, "请允许存储权限后再截图", 0).show();
                return;
            } else {
                setControlsVisible(true);
                final long currentPosition = this.player.getCurrentPosition() * 1000;
                this.executor.execute(new Runnable() { // from class: com.qingying.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlayerActivity.this.lambda$captureFrame$26(currentPosition);
                    }
                });
                return;
            }
        }
        Toast.makeText(this, "视频还未就绪", 0).show();
    }

    private float currentBrightness() {
        float f = getWindow().getAttributes().screenBrightness;
        if (f >= 0.0f) {
            return f;
        }
        try {
            return Math.max(0.01f, Math.min(1.0f, Settings.System.getInt(getContentResolver(), "screen_brightness") / 255.0f));
        } catch (Settings.SettingNotFoundException unused) {
            return 0.5f;
        }
    }

    private void cycleSpeed() {
        float[] fArr;
        if (!MemberStore.isActive(this)) {
            MemberGate.show(this, "倍速播放");
            setControlsVisible(true);
            return;
        }
        int i = 0;
        if (this.speedLocked) {
            Toast.makeText(this, "倍速已锁定，长按倍速按钮解锁", 0).show();
            setControlsVisible(true);
            return;
        }
        float f = Float.MAX_VALUE;
        int i2 = 0;
        while (true) {
            fArr = SPEEDS;
            if (i >= fArr.length) {
                break;
            }
            float abs = Math.abs(fArr[i] - this.speed);
            if (abs < f) {
                i2 = i;
                f = abs;
            }
            i++;
        }
        this.speed = fArr[(i2 + 1) % fArr.length];
        refreshSpeedView();
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            applySpeed(this.speed);
        }
        showBadge("倍速 " + speedText(this.speed), 900L);
        persistSpeed();
        setControlsVisible(true);
    }

    private void detectFrameRate() {
        this.frameMs = 40L;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(this, this.videoUri);
                String extractMetadata = mediaMetadataRetriever.extractMetadata(25);
                if (extractMetadata != null) {
                    if (Float.parseFloat(extractMetadata) > 0.0f) {
                        this.frameMs = Math.max(1, Math.round(1000.0f / r1));
                    }
                }
                mediaMetadataRetriever.release();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    private int dp(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    private void finishBrightnessGesture() {
        this.adjustingBrightness = false;
        this.ui.removeCallbacks(this.hideBrightnessPanel);
        this.ui.postDelayed(this.hideBrightnessPanel, 700L);
    }

    private void finishScrub() {
        MediaPlayer mediaPlayer;
        this.scrubbing = false;
        seek(this.scrubTargetMs);
        showBadge("已定位 " + Fmt.duration(this.scrubTargetMs), 700L);
        if (this.finished && (mediaPlayer = this.player) != null && this.scrubTargetMs < mediaPlayer.getDuration() - 500) {
            this.finished = false;
            this.player.start();
            updatePlayIcon();
        }
    }

    private void finishVolumeGesture() {
        this.adjustingVolume = false;
        this.ui.removeCallbacks(this.hideVolumePanel);
        this.ui.postDelayed(this.hideVolumePanel, 700L);
    }

    private void handleTap(boolean z) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.pendingTap != null && uptimeMillis - this.lastTapAt < DOUBLE_TAP_MS) {
            cancelPendingTap();
            this.lastTapAt = 0L;
            togglePlay();
        } else {
            this.lastTapAt = uptimeMillis;
            x xVar = new x(this, z, 1);
            this.pendingTap = xVar;
            this.ui.postDelayed(xVar, DOUBLE_TAP_MS);
        }
    }

    private void hidePlaylist() {
        this.playlistPanel.setVisibility(8);
        setControlsVisible(true);
    }

    private void hideSystemBars() {
        WindowInsetsController insetsController;
        int statusBars;
        int navigationBars;
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
            insetsController = getWindow().getInsetsController();
            if (insetsController != null) {
                statusBars = WindowInsets.Type.statusBars();
                navigationBars = WindowInsets.Type.navigationBars();
                insetsController.hide(statusBars | navigationBars);
                insetsController.setSystemBarsBehavior(2);
                return;
            }
            return;
        }
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    private boolean inZone(View view, MotionEvent motionEvent, boolean z) {
        float width = view.getWidth();
        float height = view.getHeight();
        if (width > 0.0f && height > 0.0f) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (y >= 0.26f * height && y <= height * 0.76f) {
                if (z) {
                    if (x <= width * 0.6f) {
                        return false;
                    }
                    return true;
                }
                if (x < width * 0.4f) {
                    return true;
                }
            }
        }
        return false;
    }

    private void initPlayer(SurfaceHolder surfaceHolder) {
        detectFrameRate();
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.player = mediaPlayer;
            mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build());
            this.player.setDisplay(surfaceHolder);
            this.player.setDataSource(this, this.videoUri);
            this.player.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.qingying.y
                @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                public final void onVideoSizeChanged(MediaPlayer mediaPlayer2, int i, int i2) {
                    PlayerActivity.this.lambda$initPlayer$27(mediaPlayer2, i, i2);
                }
            });
            this.player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.qingying.z
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    PlayerActivity.this.lambda$initPlayer$28(mediaPlayer2);
                }
            });
            this.player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.qingying.a0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    PlayerActivity.this.lambda$initPlayer$30(mediaPlayer2);
                }
            });
            this.player.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.qingying.b0
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                    boolean lambda$initPlayer$31;
                    lambda$initPlayer$31 = PlayerActivity.this.lambda$initPlayer$31(mediaPlayer2, i, i2);
                    return lambda$initPlayer$31;
                }
            });
            this.player.prepareAsync();
        } catch (Exception unused) {
            Toast.makeText(this, "无法播放该视频", 0).show();
            finish();
        }
    }

    private void jumpBy(int i) {
        MediaPlayer mediaPlayer;
        String str;
        if (this.prepared && (mediaPlayer = this.player) != null) {
            seek(Math.max(0, Math.min(this.player.getDuration(), mediaPlayer.getCurrentPosition() + i)));
            if (i > 0) {
                str = "+10s";
            } else {
                str = "−10s";
            }
            showBadge(str, 700L);
            setControlsVisible(true);
        }
    }

    public /* synthetic */ void lambda$captureFrame$25(boolean z) {
        String str;
        if (z) {
            str = "截图已保存到相册";
        } else {
            str = "截图失败，请重试";
        }
        Toast.makeText(this, str, 0).show();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void lambda$captureFrame$26(long r3) {
        /*
            r2 = this;
            android.media.MediaMetadataRetriever r0 = new android.media.MediaMetadataRetriever
            r0.<init>()
            android.net.Uri r1 = r2.videoUri     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L18
            r0.setDataSource(r2, r1)     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L18
            r1 = 3
            android.graphics.Bitmap r3 = r0.getFrameAtTime(r3, r1)     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L18
            r0.release()     // Catch: java.lang.Exception -> L1c
            goto L1c
        L13:
            r3 = move-exception
            r0.release()     // Catch: java.lang.Exception -> L17
        L17:
            throw r3
        L18:
            r0.release()     // Catch: java.lang.Exception -> L1b
        L1b:
            r3 = 0
        L1c:
            if (r3 == 0) goto L26
            boolean r3 = r2.saveFrame(r3)
            if (r3 == 0) goto L26
            r3 = 1
            goto L27
        L26:
            r3 = 0
        L27:
            com.qingying.x r4 = new com.qingying.x
            r0 = 0
            r4.<init>(r2, r3, r0)
            r2.runOnUiThread(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qingying.PlayerActivity.lambda$captureFrame$26(long):void");
    }

    public /* synthetic */ void lambda$handleTap$32(boolean z) {
        boolean z2;
        this.pendingTap = null;
        if (z) {
            showPlaylist();
            return;
        }
        if (this.controls.getVisibility() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setControlsVisible(z2);
    }

    public /* synthetic */ void lambda$initPlayer$27(MediaPlayer mediaPlayer, int i, int i2) {
        adjustVideoSize();
    }

    public /* synthetic */ void lambda$initPlayer$28(MediaPlayer mediaPlayer) {
        boolean z;
        this.prepared = true;
        int max = Math.max(1, mediaPlayer.getDuration());
        this.seekBar.setMax(max);
        adjustVideoSize();
        this.lastSavedBucket = -1L;
        int i = this.lastPosition;
        if (i > 0 && i < max - 2000) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            seek(i);
            this.lastSavedBucket = this.lastPosition / SAVE_INTERVAL_MS;
            showBadge("已回到上次进度 " + Fmt.duration(this.lastPosition), 1400L);
        }
        mediaPlayer.start();
        if (!z) {
            recordHistory();
        }
        this.finished = false;
        applySpeed(this.speed);
        updatePlayIcon();
        this.ui.post(this.tick);
        setControlsVisible(true);
    }

    public /* synthetic */ void lambda$initPlayer$29() {
        playAt(this.index + 1);
    }

    public /* synthetic */ void lambda$initPlayer$30(MediaPlayer mediaPlayer) {
        this.finished = true;
        recordHistory();
        updatePlayIcon();
        if (this.index < this.playlist.size() - 1) {
            showBadge("播放结束，即将播放下一个", 1200L);
            this.ui.postDelayed(new w(this, 0), 1300L);
        } else {
            showBadge("播放结束", 1200L);
        }
        setControlsVisible(true);
    }

    public /* synthetic */ boolean lambda$initPlayer$31(MediaPlayer mediaPlayer, int i, int i2) {
        Toast.makeText(this, "无法播放该视频", 0).show();
        finish();
        return true;
    }

    public /* synthetic */ void lambda$loadPlaylist$23(List list, String str) {
        this.playlist.clear();
        this.playlist.addAll(list);
        this.index = -1;
        int i = 0;
        while (true) {
            if (i >= this.playlist.size()) {
                break;
            }
            if (this.playlist.get(i).id == this.currentId) {
                this.index = i;
                break;
            }
            i++;
        }
        if (this.index < 0) {
            Video video = new Video();
            video.id = this.currentId;
            if (str == null) {
                str = "视频";
            }
            video.name = str;
            this.playlist.add(0, video);
            this.index = 0;
        }
        this.playlistAdapter.notifyDataSetChanged();
        updateNavButtons();
    }

    public /* synthetic */ void lambda$loadPlaylist$24(String str) {
        runOnUiThread(new j0(this, VideoStore.queryVideos(this, this.bucketId), str));
    }

    public /* synthetic */ void lambda$new$0() {
        this.badge.setVisibility(8);
    }

    public /* synthetic */ void lambda$new$1() {
        this.volumePanel.setVisibility(8);
    }

    public /* synthetic */ void lambda$new$2() {
        this.brightnessPanel.setVisibility(8);
    }

    public /* synthetic */ void lambda$new$3() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null && mediaPlayer.isPlaying() && !this.boosting && !this.rewinding) {
            this.controls.setVisibility(8);
            this.lockBtn.setVisibility(8);
        }
    }

    public /* synthetic */ void lambda$new$4() {
        if (!MemberStore.isActive(this)) {
            MemberGate.show(this, "倍速播放");
            return;
        }
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null && this.prepared && mediaPlayer.isPlaying()) {
            cancelPendingTap();
            this.boosting = true;
            applySpeed(BOOST_SPEED);
            showBadge("▶▶ 3x 快进", 0L);
            this.controls.setVisibility(8);
        }
    }

    public /* synthetic */ void lambda$new$5() {
        if (this.player != null && this.prepared) {
            cancelPendingTap();
            this.rewinding = true;
            showBadge("◀◀ 快退中", 0L);
            this.ui.post(this.rewindStep);
        }
    }

    public /* synthetic */ boolean lambda$onCreate$10(View view) {
        toggleSpeedLock();
        return true;
    }

    public /* synthetic */ void lambda$onCreate$11(View view) {
        jumpBy(-10000);
    }

    public /* synthetic */ void lambda$onCreate$12(View view) {
        jumpBy(10000);
    }

    public /* synthetic */ void lambda$onCreate$13(View view) {
        stepFrame(-1);
    }

    public /* synthetic */ void lambda$onCreate$14(View view) {
        stepFrame(1);
    }

    public /* synthetic */ void lambda$onCreate$15(View view) {
        playAt(this.index - 1);
    }

    public /* synthetic */ void lambda$onCreate$16(View view) {
        playAt(this.index + 1);
    }

    public /* synthetic */ void lambda$onCreate$17(View view) {
        toggleFavorite();
    }

    public /* synthetic */ void lambda$onCreate$18(View view) {
        captureFrame();
    }

    public /* synthetic */ void lambda$onCreate$19(View view) {
        toggleRotationLock();
    }

    public /* synthetic */ void lambda$onCreate$20(View view) {
        hidePlaylist();
    }

    public /* synthetic */ void lambda$onCreate$21(AdapterView adapterView, View view, int i, long j) {
        hidePlaylist();
        playAt(i);
    }

    public /* synthetic */ void lambda$onCreate$22() {
        this.hint.setVisibility(8);
    }

    public /* synthetic */ void lambda$onCreate$6(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        adjustVideoSize();
    }

    public /* synthetic */ void lambda$onCreate$7(View view) {
        finish();
    }

    public /* synthetic */ void lambda$onCreate$8(View view) {
        togglePlay();
    }

    public /* synthetic */ void lambda$onCreate$9(View view) {
        cycleSpeed();
    }

    private void loadPlaylist(String str) {
        this.executor.execute(new p0(this, str, 1));
    }

    public boolean onGesture(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return false;
                    }
                } else {
                    float x = motionEvent.getX() - this.downX;
                    float y = motionEvent.getY() - this.downY;
                    if (!this.adjustingVolume && !this.adjustingBrightness && !this.scrubbing && this.downX > view.getWidth() * 0.6f && !this.boosting && !this.rewinding && Math.abs(y) > dp(12) && Math.abs(y) > Math.abs(x)) {
                        this.adjustingVolume = true;
                        this.volumeMax = this.audioManager.getStreamMaxVolume(3);
                        this.volumeStart = this.audioManager.getStreamVolume(3);
                        this.volumeProgress.setMax(this.volumeMax);
                        this.volumeProgress.setProgress(this.volumeStart);
                        this.volumePanel.setVisibility(0);
                        this.brightnessPanel.setVisibility(8);
                        this.ui.removeCallbacks(this.hideVolumePanel);
                        this.ui.removeCallbacks(this.hideBrightnessPanel);
                        this.ui.removeCallbacks(this.hideBadge);
                        this.badge.setVisibility(8);
                        cancelLongPress();
                        cancelPendingTap();
                    }
                    if (!this.adjustingBrightness && !this.adjustingVolume && !this.scrubbing && this.downX < view.getWidth() * 0.4f && !this.boosting && !this.rewinding && Math.abs(y) > dp(12) && Math.abs(y) > Math.abs(x)) {
                        this.adjustingBrightness = true;
                        float currentBrightness = currentBrightness();
                        this.brightnessStart = currentBrightness;
                        this.brightnessProgress.setProgress(Math.round(currentBrightness * 1000.0f));
                        this.brightnessPanel.setVisibility(0);
                        this.volumePanel.setVisibility(8);
                        this.ui.removeCallbacks(this.hideBrightnessPanel);
                        this.ui.removeCallbacks(this.hideVolumePanel);
                        this.ui.removeCallbacks(this.hideBadge);
                        this.badge.setVisibility(8);
                        cancelLongPress();
                        cancelPendingTap();
                    }
                    if (!this.scrubbing && !this.adjustingVolume && !this.adjustingBrightness && this.prepared && this.player != null && Math.abs(x) > dp(24) && Math.abs(x) > Math.abs(y)) {
                        this.scrubbing = true;
                        int currentPosition = this.player.getCurrentPosition();
                        this.scrubStartMs = currentPosition;
                        this.scrubTargetMs = currentPosition;
                        cancelLongPress();
                        cancelPendingTap();
                        setControlsVisible(true);
                    }
                    if (this.adjustingVolume) {
                        updateVolume(view, y);
                    } else if (this.adjustingBrightness) {
                        updateBrightness(view, y);
                    } else if (this.scrubbing) {
                        updateScrub(view, x);
                    } else if (Math.abs(x) > dp(36) || Math.abs(y) > dp(36)) {
                        cancelLongPress();
                    }
                    return true;
                }
            }
            if (this.boosting || this.rewinding || this.scrubbing || this.adjustingVolume || this.adjustingBrightness) {
                z = true;
            }
            cancelLongPress();
            stopBoost();
            stopRewind();
            if (this.scrubbing) {
                finishScrub();
            }
            if (this.adjustingVolume) {
                finishVolumeGesture();
            }
            if (this.adjustingBrightness) {
                finishBrightnessGesture();
            }
            if (!z && SystemClock.uptimeMillis() - this.downAt < 250) {
                if (this.playlistPanel.getVisibility() == 0) {
                    hidePlaylist();
                } else {
                    handleTap(this.leftZone);
                }
            }
            return true;
        }
        this.downX = motionEvent.getX();
        this.downY = motionEvent.getY();
        this.downAt = SystemClock.uptimeMillis();
        this.rightZone = inZone(view, motionEvent, true);
        boolean inZone = inZone(view, motionEvent, false);
        this.leftZone = inZone;
        if (this.rightZone) {
            this.ui.postDelayed(this.startBoost, LONG_PRESS_MS);
        } else if (inZone) {
            this.ui.postDelayed(this.startRewind, LONG_PRESS_MS);
        }
        return true;
    }

    private void persistSpeed() {
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putFloat("speed", this.speed).apply();
        }
    }

    private void playAt(int i) {
        if (i >= 0 && i < this.playlist.size() && i != this.index) {
            recordHistory();
            this.index = i;
            Video video = this.playlist.get(i);
            long j = video.id;
            this.currentId = j;
            this.videoUri = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j);
            this.titleView.setText(video.name);
            updateFavoriteIcon();
            this.prepared = false;
            this.finished = false;
            this.lastPosition = (int) PlayHistoryStore.position(this, this.currentId);
            this.lastSavedBucket = -1L;
            releasePlayer();
            this.seekBar.setProgress(0);
            this.timeView.setText("00:00 / 00:00");
            this.playlistAdapter.notifyDataSetChanged();
            updateNavButtons();
            if (this.surface.getHolder().getSurface().isValid()) {
                initPlayer(this.surface.getHolder());
            }
            setControlsVisible(true);
        }
    }

    public void recordHistory() {
        if (this.player != null && this.prepared) {
            long j = this.currentId;
            if (j >= 0) {
                try {
                    PlayHistoryStore.record(this, j, r0.getCurrentPosition(), this.player.getDuration());
                } catch (Exception unused) {
                }
            }
        }
    }

    private void refreshSpeedView() {
        Drawable drawable;
        this.speedView.setText(speedText(this.speed));
        TextView textView = this.speedView;
        if (this.speedLocked) {
            drawable = this.speedLockIcon;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawables(drawable, null, null, null);
    }

    private void releasePlayer() {
        this.ui.removeCallbacks(this.tick);
        cancelLongPress();
        stopBoost();
        stopRewind();
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
            } catch (Exception unused) {
            }
            this.player = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r8.compress(android.graphics.Bitmap.CompressFormat.JPEG, 95, r0) != false) goto L71;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean saveFrame(android.graphics.Bitmap r8) {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "QY_"
            r0.<init>(r1)
            long r1 = java.lang.System.currentTimeMillis()
            r0.append(r1)
            java.lang.String r1 = ".jpg"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> Lb4
            r3 = 29
            r4 = 1
            r5 = 95
            if (r2 < r3) goto L6a
            android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Exception -> Lb4
            r2.<init>()     // Catch: java.lang.Exception -> Lb4
            java.lang.String r3 = "_display_name"
            r2.put(r3, r0)     // Catch: java.lang.Exception -> Lb4
            java.lang.String r0 = "mime_type"
            java.lang.String r3 = "image/jpeg"
            r2.put(r0, r3)     // Catch: java.lang.Exception -> Lb4
            java.lang.String r0 = "relative_path"
            java.lang.String r3 = "Pictures/轻影"
            r2.put(r0, r3)     // Catch: java.lang.Exception -> Lb4
            android.content.ContentResolver r0 = r7.getContentResolver()     // Catch: java.lang.Exception -> Lb4
            android.net.Uri r3 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch: java.lang.Exception -> Lb4
            android.net.Uri r0 = r0.insert(r3, r2)     // Catch: java.lang.Exception -> Lb4
            if (r0 != 0) goto L46
            return r1
        L46:
            android.content.ContentResolver r2 = r7.getContentResolver()     // Catch: java.lang.Exception -> Lb4
            java.io.OutputStream r0 = r2.openOutputStream(r0)     // Catch: java.lang.Exception -> Lb4
            if (r0 == 0) goto L63
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L59
            boolean r8 = r8.compress(r2, r5, r0)     // Catch: java.lang.Throwable -> L59
            if (r8 == 0) goto L63
            goto L64
        L59:
            r8 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L5e
            goto L62
        L5e:
            r0 = move-exception
            r8.addSuppressed(r0)     // Catch: java.lang.Exception -> Lb4
        L62:
            throw r8     // Catch: java.lang.Exception -> Lb4
        L63:
            r4 = r1
        L64:
            if (r0 == 0) goto L69
            r0.close()     // Catch: java.lang.Exception -> Lb4
        L69:
            return r4
        L6a:
            java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> Lb4
            java.lang.String r3 = android.os.Environment.DIRECTORY_PICTURES     // Catch: java.lang.Exception -> Lb4
            java.io.File r3 = android.os.Environment.getExternalStoragePublicDirectory(r3)     // Catch: java.lang.Exception -> Lb4
            java.lang.String r6 = "轻影"
            r2.<init>(r3, r6)     // Catch: java.lang.Exception -> Lb4
            boolean r3 = r2.exists()     // Catch: java.lang.Exception -> Lb4
            if (r3 != 0) goto L84
            boolean r3 = r2.mkdirs()     // Catch: java.lang.Exception -> Lb4
            if (r3 != 0) goto L84
            return r1
        L84:
            java.io.File r3 = new java.io.File     // Catch: java.lang.Exception -> Lb4
            r3.<init>(r2, r0)     // Catch: java.lang.Exception -> Lb4
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> Lb4
            r0.<init>(r3)     // Catch: java.lang.Exception -> Lb4
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> Laa
            boolean r8 = r8.compress(r2, r5, r0)     // Catch: java.lang.Throwable -> Laa
            if (r8 != 0) goto L9a
            r0.close()     // Catch: java.lang.Exception -> Lb4
            return r1
        L9a:
            r0.close()     // Catch: java.lang.Exception -> Lb4
            java.lang.String r8 = r3.getAbsolutePath()     // Catch: java.lang.Exception -> Lb4
            java.lang.String[] r8 = new java.lang.String[]{r8}     // Catch: java.lang.Exception -> Lb4
            r0 = 0
            android.media.MediaScannerConnection.scanFile(r7, r8, r0, r0)     // Catch: java.lang.Exception -> Lb4
            return r4
        Laa:
            r8 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> Laf
            goto Lb3
        Laf:
            r0 = move-exception
            r8.addSuppressed(r0)     // Catch: java.lang.Exception -> Lb4
        Lb3:
            throw r8     // Catch: java.lang.Exception -> Lb4
        Lb4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qingying.PlayerActivity.saveFrame(android.graphics.Bitmap):boolean");
    }

    public void seek(int i) {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    mediaPlayer.seekTo(i, 0);
                    return;
                }
                mediaPlayer.seekTo(i);
            } catch (Exception unused) {
            }
        }
    }

    public void setControlsVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.controls.setVisibility(i);
        this.lockBtn.setVisibility(i);
        this.ui.removeCallbacks(this.hideControls);
        if (z) {
            this.ui.postDelayed(this.hideControls, 4000L);
        }
    }

    private void setupSpeedLockIcon() {
        this.speedLockIcon = getDrawable(R.drawable.ic_lock_closed);
        int dp = dp(14);
        this.speedLockIcon.setBounds(0, 0, dp, dp);
        this.speedView.setCompoundDrawablePadding(dp(4));
    }

    private void showBadge(String str, long j) {
        TextView textView = (TextView) this.badge;
        this.badgeText = textView;
        textView.setText(str);
        this.badge.setVisibility(0);
        this.ui.removeCallbacks(this.hideBadge);
        if (j > 0) {
            this.ui.postDelayed(this.hideBadge, j);
        }
    }

    private void showPlaylist() {
        this.playlistPanel.setVisibility(0);
        this.controls.setVisibility(8);
        this.lockBtn.setVisibility(8);
        this.ui.removeCallbacks(this.hideControls);
        this.playlistAdapter.notifyDataSetChanged();
    }

    private String speedText(float f) {
        String valueOf = String.valueOf(f);
        if (valueOf.endsWith(".0")) {
            valueOf = valueOf.substring(0, valueOf.length() - 2);
        }
        return valueOf + "x";
    }

    private void stepFrame(int i) {
        MediaPlayer mediaPlayer;
        if (this.prepared && (mediaPlayer = this.player) != null) {
            if (mediaPlayer.isPlaying()) {
                this.player.pause();
                updatePlayIcon();
            }
            long max = Math.max(0L, Math.min(this.player.getDuration(), (i * this.frameMs) + this.player.getCurrentPosition()));
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    this.player.seekTo((int) max, 3);
                } else {
                    this.player.seekTo((int) max);
                }
            } catch (Exception unused) {
            }
            int i2 = (int) max;
            this.seekBar.setProgress(i2);
            TextView textView = this.timeView;
            StringBuilder sb = new StringBuilder();
            long j = i2;
            sb.append(Fmt.duration(j));
            sb.append(" / ");
            sb.append(Fmt.duration(this.player.getDuration()));
            textView.setText(sb.toString());
            showBadge("逐帧 · " + Fmt.duration(j), 700L);
            setControlsVisible(true);
        }
    }

    private void stopBoost() {
        if (!this.boosting) {
            return;
        }
        this.boosting = false;
        this.ui.removeCallbacks(this.hideBadge);
        this.badge.setVisibility(8);
        applySpeed(this.speed);
    }

    private void stopRewind() {
        if (!this.rewinding) {
            return;
        }
        this.rewinding = false;
        this.ui.removeCallbacks(this.rewindStep);
        this.ui.removeCallbacks(this.hideBadge);
        this.badge.setVisibility(8);
    }

    private void toggleFavorite() {
        String str;
        boolean z = FavoritesStore.toggle(this, this.currentId);
        updateFavoriteIcon();
        if (z) {
            str = "已收藏 ★";
        } else {
            str = "已取消收藏";
        }
        showBadge(str, 900L);
    }

    private void togglePlay() {
        MediaPlayer mediaPlayer;
        if (this.prepared && (mediaPlayer = this.player) != null) {
            if (mediaPlayer.isPlaying()) {
                this.player.pause();
                setControlsVisible(true);
            } else {
                if (this.finished) {
                    seek(0);
                    this.finished = false;
                }
                this.player.start();
                applySpeed(this.speed);
                setControlsVisible(true);
                this.ui.postDelayed(this.hideControls, 3000L);
            }
            updatePlayIcon();
        }
    }

    private void toggleRotationLock() {
        boolean z = this.rotationLocked;
        this.rotationLocked = !z;
        if (!z) {
            setRequestedOrientation(14);
            this.lockBtn.setImageResource(R.drawable.ic_lock_closed);
            showBadge("已锁定屏幕方向", 900L);
        } else {
            setRequestedOrientation(10);
            this.lockBtn.setImageResource(R.drawable.ic_lock_open);
            showBadge("已恢复自动旋转", 900L);
        }
    }

    private void toggleSpeedLock() {
        String str;
        if (!MemberStore.isActive(this)) {
            MemberGate.show(this, "倍速播放");
            return;
        }
        this.speedLocked = !this.speedLocked;
        SharedPreferences sharedPreferences = this.prefs;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean("speedLocked", this.speedLocked).apply();
        }
        refreshSpeedView();
        if (this.speedLocked) {
            str = "倍速已锁定";
        } else {
            str = "倍速已解锁";
        }
        showBadge(str, 900L);
        setControlsVisible(true);
    }

    private void updateBrightness(View view, float f) {
        float max = Math.max(0.01f, Math.min(1.0f, this.brightnessStart - (f / (Math.max(1, view.getHeight()) * 0.8f))));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.screenBrightness = max;
        getWindow().setAttributes(attributes);
        this.brightnessProgress.setProgress(Math.round(max * 1000.0f));
        this.brightnessPanel.setVisibility(0);
        this.ui.removeCallbacks(this.hideBrightnessPanel);
    }

    private void updateFavoriteIcon() {
        String str;
        int i;
        boolean isFavorite = FavoritesStore.isFavorite(this, this.currentId);
        TextView textView = this.favBtn;
        if (isFavorite) {
            str = "★";
        } else {
            str = "☆";
        }
        textView.setText(str);
        TextView textView2 = this.favBtn;
        if (isFavorite) {
            i = -14003;
        } else {
            i = -1;
        }
        textView2.setTextColor(i);
    }

    private void updateNavButtons() {
        float f;
        TextView textView = this.prevBtn;
        float f2 = 0.3f;
        if (this.index > 0) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        textView.setAlpha(f);
        TextView textView2 = this.nextBtn;
        if (this.index < this.playlist.size() - 1) {
            f2 = 1.0f;
        }
        textView2.setAlpha(f2);
        this.playlistTitle.setText("播放列表 " + (this.index + 1) + "/" + Math.max(1, this.playlist.size()));
    }

    public void updatePlayIcon() {
        boolean z;
        String str;
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = this.playView;
        if (z) {
            str = "❚❚";
        } else {
            str = "▶";
        }
        textView.setText(str);
    }

    private void updateScrub(View view, float f) {
        String str;
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null) {
            return;
        }
        long max = Math.max(1, mediaPlayer.getDuration());
        long max2 = (f / Math.max(1, view.getWidth())) * ((float) Math.max(1000L, Math.min(max / 5, 120000L)));
        int max3 = (int) Math.max(0L, Math.min(max, this.scrubStartMs + max2));
        this.scrubTargetMs = max3;
        this.seekBar.setProgress(max3);
        if (max2 >= 0) {
            str = "▶ +";
        } else {
            str = "◀ −";
        }
        showBadge(str + Fmt.duration(Math.abs((int) max2)) + "\n" + Fmt.duration(this.scrubTargetMs) + " / " + Fmt.duration(max), 0L);
    }

    private void updateVolume(View view, float f) {
        if (this.volumeMax <= 0) {
            return;
        }
        this.audioManager.setStreamVolume(3, Math.max(0, Math.min(this.volumeMax, this.volumeStart + Math.round(((-f) / (Math.max(1, view.getHeight()) * 0.8f)) * this.volumeMax))), 0);
        this.volumeProgress.setProgress(this.audioManager.getStreamVolume(3));
        this.volumePanel.setVisibility(0);
        this.ui.removeCallbacks(this.hideVolumePanel);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        getWindow().addFlags(128);
        setContentView(R.layout.activity_player);
        setVolumeControlStream(3);
        this.audioManager = (AudioManager) getSystemService("audio");
        hideSystemBars();
        this.currentId = getIntent().getLongExtra("id", -1L);
        this.bucketId = getIntent().getStringExtra("bucketId");
        String stringExtra = getIntent().getStringExtra("name");
        int longExtra = (int) getIntent().getLongExtra("startMs", 0L);
        this.lastPosition = longExtra;
        if (longExtra <= 0) {
            long j = this.currentId;
            if (j >= 0) {
                this.lastPosition = (int) PlayHistoryStore.position(this, j);
            }
        }
        this.videoUri = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, this.currentId);
        SharedPreferences sharedPreferences = getSharedPreferences(Space.of(this, "qingying_prefs"), 0);
        this.prefs = sharedPreferences;
        this.speed = sharedPreferences.getFloat("speed", 1.0f);
        if (!MemberStore.isActive(this)) {
            this.speed = 1.0f;
        }
        this.speedLocked = this.prefs.getBoolean("speedLocked", false);
        this.surface = (SurfaceView) findViewById(R.id.surface);
        this.controls = findViewById(R.id.controls);
        this.badge = findViewById(R.id.badge);
        this.volumePanel = findViewById(R.id.volumePanel);
        this.volumeProgress = (ProgressBar) findViewById(R.id.volumeProgress);
        this.brightnessPanel = findViewById(R.id.brightnessPanel);
        this.brightnessProgress = (ProgressBar) findViewById(R.id.brightnessProgress);
        this.titleView = (TextView) findViewById(R.id.title);
        this.timeView = (TextView) findViewById(R.id.time);
        this.playView = (TextView) findViewById(R.id.playBtn);
        this.speedView = (TextView) findViewById(R.id.speedBtn);
        this.hint = (TextView) findViewById(R.id.hint);
        this.favBtn = (TextView) findViewById(R.id.favBtn);
        this.lockBtn = (ImageView) findViewById(R.id.lockBtn);
        this.prevBtn = (TextView) findViewById(R.id.prevBtn);
        this.nextBtn = (TextView) findViewById(R.id.nextBtn);
        this.seekBar = (SeekBar) findViewById(R.id.seekBar);
        this.playlistPanel = findViewById(R.id.playlistPanel);
        this.playlistTitle = (TextView) findViewById(R.id.playlistTitle);
        TextView textView = this.titleView;
        if (stringExtra != null) {
            str = stringExtra;
        } else {
            str = "视频";
        }
        textView.setText(str);
        setupSpeedLockIcon();
        refreshSpeedView();
        this.surface.getHolder().addCallback(this);
        findViewById(R.id.root).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.qingying.c0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                PlayerActivity.this.lambda$onCreate$6(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        findViewById(R.id.gesture).setOnTouchListener(new View.OnTouchListener() { // from class: com.qingying.e0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean onGesture;
                onGesture = PlayerActivity.this.onGesture(view, motionEvent);
                return onGesture;
            }
        });
        final int i = 6;
        findViewById(R.id.back).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i2 = 7;
        this.playView.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i3 = 8;
        this.speedView.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        this.speedView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.qingying.f0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                boolean lambda$onCreate$10;
                lambda$onCreate$10 = PlayerActivity.this.lambda$onCreate$10(view);
                return lambda$onCreate$10;
            }
        });
        final int i4 = 9;
        findViewById(R.id.back10).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i5 = 10;
        findViewById(R.id.forward10).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i5) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i6 = 11;
        findViewById(R.id.framePrev).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i6) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i7 = 12;
        findViewById(R.id.frameNext).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i7) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i8 = 0;
        this.prevBtn.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i8) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i9 = 1;
        this.nextBtn.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i9) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i10 = 2;
        this.favBtn.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i11 = 3;
        findViewById(R.id.captureBtn).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i12 = 4;
        this.lockBtn.setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i12) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        final int i13 = 5;
        findViewById(R.id.playlistClose).setOnClickListener(new View.OnClickListener(this) { // from class: com.qingying.d0
            public final /* synthetic */ PlayerActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i13) {
                    case 0:
                        this.b.lambda$onCreate$15(view);
                        return;
                    case 1:
                        this.b.lambda$onCreate$16(view);
                        return;
                    case 2:
                        this.b.lambda$onCreate$17(view);
                        return;
                    case 3:
                        this.b.lambda$onCreate$18(view);
                        return;
                    case 4:
                        this.b.lambda$onCreate$19(view);
                        return;
                    case 5:
                        this.b.lambda$onCreate$20(view);
                        return;
                    case 6:
                        this.b.lambda$onCreate$7(view);
                        return;
                    case 7:
                        this.b.lambda$onCreate$8(view);
                        return;
                    case 8:
                        this.b.lambda$onCreate$9(view);
                        return;
                    case 9:
                        this.b.lambda$onCreate$11(view);
                        return;
                    case 10:
                        this.b.lambda$onCreate$12(view);
                        return;
                    case 11:
                        this.b.lambda$onCreate$13(view);
                        return;
                    default:
                        this.b.lambda$onCreate$14(view);
                        return;
                }
            }
        });
        ListView listView = (ListView) findViewById(R.id.playlist);
        PlaylistAdapter playlistAdapter = new PlaylistAdapter();
        this.playlistAdapter = playlistAdapter;
        listView.setAdapter((ListAdapter) playlistAdapter);
        listView.setOnItemClickListener(new l(this, 1));
        this.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.qingying.PlayerActivity.3
            public AnonymousClass3() {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i14, boolean z) {
                if (z) {
                    PlayerActivity.this.timeView.setText(Fmt.duration(i14) + " / " + Fmt.duration(seekBar.getMax()));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                PlayerActivity.this.ui.removeCallbacks(PlayerActivity.this.hideControls);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                PlayerActivity.this.seek(seekBar.getProgress());
                PlayerActivity.this.setControlsVisible(true);
            }
        });
        updateFavoriteIcon();
        loadPlaylist(stringExtra);
        this.ui.postDelayed(new w(this, 7), 5000L);
        this.ui.postDelayed(this.hideControls, 4000L);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        recordHistory();
        this.ui.removeCallbacksAndMessages(null);
        releasePlayer();
        this.executor.shutdownNow();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null && this.prepared) {
            this.lastPosition = mediaPlayer.getCurrentPosition();
            recordHistory();
            if (this.player.isPlaying()) {
                this.player.pause();
            }
        }
        this.ui.removeCallbacks(this.hideControls);
        setControlsVisible(true);
    }

    @Override // android.app.Activity
    public void onResume() {
        SurfaceView surfaceView;
        super.onResume();
        if (this.player == null && (surfaceView = this.surface) != null && surfaceView.getHolder().getSurface().isValid()) {
            initPlayer(this.surface.getHolder());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null && this.prepared) {
            try {
                mediaPlayer.setDisplay(surfaceHolder);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null) {
            initPlayer(surfaceHolder);
        } else if (this.prepared) {
            try {
                mediaPlayer.setDisplay(surfaceHolder);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setDisplay(null);
            } catch (Exception unused) {
            }
        }
    }
}
