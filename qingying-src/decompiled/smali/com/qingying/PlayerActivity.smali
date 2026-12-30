.class public Lcom/qingying/PlayerActivity;
.super Landroid/app/Activity;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/view/SurfaceHolder$Callback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qingying/PlayerActivity$PlaylistAdapter;
    }
.end annotation


# static fields
.field private static final BOOST_SPEED:F = 3.0f

.field private static final DOUBLE_TAP_MS:J = 0x12cL

.field private static final LONG_PRESS_MS:J = 0x15eL

.field private static final SAVE_INTERVAL_MS:J = 0x2710L

.field private static final SPEEDS:[F


# instance fields
.field private adjustingBrightness:Z

.field private adjustingVolume:Z

.field private audioManager:Landroid/media/AudioManager;

.field private badge:Landroid/view/View;

.field private badgeText:Landroid/widget/TextView;

.field private boosting:Z

.field private brightnessPanel:Landroid/view/View;

.field private brightnessProgress:Landroid/widget/ProgressBar;

.field private brightnessStart:F

.field private bucketId:Ljava/lang/String;

.field private controls:Landroid/view/View;

.field private currentId:J

.field private downAt:J

.field private downX:F

.field private downY:F

.field private final executor:Ljava/util/concurrent/ExecutorService;

.field private favBtn:Landroid/widget/TextView;

.field private finished:Z

.field private frameMs:J

.field private final hideBadge:Ljava/lang/Runnable;

.field private final hideBrightnessPanel:Ljava/lang/Runnable;

.field private final hideControls:Ljava/lang/Runnable;

.field private final hideVolumePanel:Ljava/lang/Runnable;

.field private hint:Landroid/widget/TextView;

.field private index:I

.field private lastPosition:I

.field private lastSavedBucket:J

.field private lastTapAt:J

.field private leftZone:Z

.field private lockBtn:Landroid/widget/ImageView;

.field private nextBtn:Landroid/widget/TextView;

.field private pendingTap:Ljava/lang/Runnable;

.field private playView:Landroid/widget/TextView;

.field private player:Landroid/media/MediaPlayer;

.field private final playlist:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/qingying/Video;",
            ">;"
        }
    .end annotation
.end field

.field private playlistAdapter:Lcom/qingying/PlayerActivity$PlaylistAdapter;

.field private playlistPanel:Landroid/view/View;

.field private playlistTitle:Landroid/widget/TextView;

.field private prefs:Landroid/content/SharedPreferences;

.field private prepared:Z

.field private prevBtn:Landroid/widget/TextView;

.field private final rewindStep:Ljava/lang/Runnable;

.field private rewinding:Z

.field private rightZone:Z

.field private rotationLocked:Z

.field private scrubStartMs:I

.field private scrubTargetMs:I

.field private scrubbing:Z

.field private seekBar:Landroid/widget/SeekBar;

.field private speed:F

.field private speedLockIcon:Landroid/graphics/drawable/Drawable;

.field private speedLocked:Z

.field private speedView:Landroid/widget/TextView;

.field private final startBoost:Ljava/lang/Runnable;

.field private final startRewind:Ljava/lang/Runnable;

.field private surface:Landroid/view/SurfaceView;

.field private final tick:Ljava/lang/Runnable;

.field private timeView:Landroid/widget/TextView;

.field private titleView:Landroid/widget/TextView;

.field private final ui:Landroid/os/Handler;

.field private videoUri:Landroid/net/Uri;

.field private volumeMax:I

.field private volumePanel:Landroid/view/View;

.field private volumeProgress:Landroid/widget/ProgressBar;

.field private volumeStart:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x6

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    fill-array-data v0, :array_0

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/qingying/PlayerActivity;->SPEEDS:[F

    .line 8
    .line 9
    return-void

    .line 10
    nop

    .line 11
    :array_0
    .array-data 4
        0x3f000000    # 0.5f
        0x3f400000    # 0.75f
        0x3f800000    # 1.0f
        0x3fa00000    # 1.25f
        0x3fc00000    # 1.5f
        0x40000000    # 2.0f
    .end array-data
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 14
    .line 15
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->executor:Ljava/util/concurrent/ExecutorService;

    .line 20
    .line 21
    const-wide/16 v0, 0x28

    .line 22
    .line 23
    iput-wide v0, p0, Lcom/qingying/PlayerActivity;->frameMs:J

    .line 24
    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 31
    .line 32
    const/high16 v0, 0x3f800000    # 1.0f

    .line 33
    .line 34
    iput v0, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 35
    .line 36
    const-wide/16 v0, -0x1

    .line 37
    .line 38
    iput-wide v0, p0, Lcom/qingying/PlayerActivity;->lastSavedBucket:J

    .line 39
    .line 40
    new-instance v0, Lcom/qingying/w;

    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    invoke-direct {v0, p0, v1}, Lcom/qingying/w;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->hideBadge:Ljava/lang/Runnable;

    .line 47
    .line 48
    new-instance v0, Lcom/qingying/w;

    .line 49
    .line 50
    const/4 v1, 0x2

    .line 51
    invoke-direct {v0, p0, v1}, Lcom/qingying/w;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->hideVolumePanel:Ljava/lang/Runnable;

    .line 55
    .line 56
    new-instance v0, Lcom/qingying/w;

    .line 57
    .line 58
    const/4 v1, 0x3

    .line 59
    invoke-direct {v0, p0, v1}, Lcom/qingying/w;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->hideBrightnessPanel:Ljava/lang/Runnable;

    .line 63
    .line 64
    new-instance v0, Lcom/qingying/w;

    .line 65
    .line 66
    const/4 v1, 0x4

    .line 67
    invoke-direct {v0, p0, v1}, Lcom/qingying/w;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->hideControls:Ljava/lang/Runnable;

    .line 71
    .line 72
    new-instance v0, Lcom/qingying/PlayerActivity$1;

    .line 73
    .line 74
    invoke-direct {v0, p0}, Lcom/qingying/PlayerActivity$1;-><init>(Lcom/qingying/PlayerActivity;)V

    .line 75
    .line 76
    .line 77
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->tick:Ljava/lang/Runnable;

    .line 78
    .line 79
    new-instance v0, Lcom/qingying/w;

    .line 80
    .line 81
    const/4 v1, 0x5

    .line 82
    invoke-direct {v0, p0, v1}, Lcom/qingying/w;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->startBoost:Ljava/lang/Runnable;

    .line 86
    .line 87
    new-instance v0, Lcom/qingying/PlayerActivity$2;

    .line 88
    .line 89
    invoke-direct {v0, p0}, Lcom/qingying/PlayerActivity$2;-><init>(Lcom/qingying/PlayerActivity;)V

    .line 90
    .line 91
    .line 92
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->rewindStep:Ljava/lang/Runnable;

    .line 93
    .line 94
    new-instance v0, Lcom/qingying/w;

    .line 95
    .line 96
    const/4 v1, 0x6

    .line 97
    invoke-direct {v0, p0, v1}, Lcom/qingying/w;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 98
    .line 99
    .line 100
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->startRewind:Ljava/lang/Runnable;

    .line 101
    .line 102
    return-void
.end method

.method public static synthetic A(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$18(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$20(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->lambda$new$4()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic D(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$7(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E(Lcom/qingying/PlayerActivity;Landroid/media/MediaPlayer;II)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qingying/PlayerActivity;->lambda$initPlayer$31(Landroid/media/MediaPlayer;II)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic F(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$13(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G(Lcom/qingying/PlayerActivity;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/PlayerActivity;->lambda$captureFrame$26(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic H(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$14(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->lambda$new$5()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/qingying/PlayerActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/qingying/PlayerActivity;)Landroid/media/MediaPlayer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/qingying/PlayerActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->seek(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/qingying/PlayerActivity;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/qingying/PlayerActivity;->hideControls:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1300(Lcom/qingying/PlayerActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/qingying/PlayerActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1500(Lcom/qingying/PlayerActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$200(Lcom/qingying/PlayerActivity;)Landroid/widget/SeekBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/qingying/PlayerActivity;->seekBar:Landroid/widget/SeekBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/qingying/PlayerActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/qingying/PlayerActivity;->scrubbing:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$400(Lcom/qingying/PlayerActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/qingying/PlayerActivity;->timeView:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/qingying/PlayerActivity;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/qingying/PlayerActivity;->lastSavedBucket:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic access$502(Lcom/qingying/PlayerActivity;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/qingying/PlayerActivity;->lastSavedBucket:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$600(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->recordHistory()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updatePlayIcon()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/qingying/PlayerActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/qingying/PlayerActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/qingying/PlayerActivity;->rewinding:Z

    .line 2
    .line 3
    return p0
.end method

.method private adjustVideoSize()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getVideoWidth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->getVideoHeight()I

    .line 13
    .line 14
    .line 15
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    if-lez v0, :cond_5

    .line 17
    .line 18
    if-gtz v1, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    iget-object v2, p0, Lcom/qingying/PlayerActivity;->surface:Landroid/view/SurfaceView;

    .line 22
    .line 23
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-lez v3, :cond_5

    .line 38
    .line 39
    if-gtz v2, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    int-to-float v0, v0

    .line 43
    int-to-float v1, v1

    .line 44
    div-float/2addr v0, v1

    .line 45
    int-to-float v1, v3

    .line 46
    int-to-float v4, v2

    .line 47
    div-float v5, v1, v4

    .line 48
    .line 49
    cmpl-float v5, v0, v5

    .line 50
    .line 51
    if-lez v5, :cond_3

    .line 52
    .line 53
    div-float/2addr v1, v0

    .line 54
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    mul-float/2addr v4, v0

    .line 60
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    :goto_0
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->surface:Landroid/view/SurfaceView;

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 71
    .line 72
    if-ne v1, v3, :cond_4

    .line 73
    .line 74
    iget v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 75
    .line 76
    if-eq v1, v2, :cond_5

    .line 77
    .line 78
    :cond_4
    iput v3, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 79
    .line 80
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 81
    .line 82
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->surface:Landroid/view/SurfaceView;

    .line 83
    .line 84
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 85
    .line 86
    .line 87
    :catch_0
    :cond_5
    :goto_1
    return-void
.end method

.method private applySpeed(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getPlaybackParams()Landroid/media/PlaybackParams;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0, p1}, Landroid/media/PlaybackParams;->setSpeed(F)Landroid/media/PlaybackParams;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/media/MediaPlayer;->setPlaybackParams(Landroid/media/PlaybackParams;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method public static synthetic b(Lcom/qingying/PlayerActivity;Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p9}, Lcom/qingying/PlayerActivity;->lambda$onCreate$6(Landroid/view/View;IIIIIIII)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$15(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private cancelLongPress()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->startBoost:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->startRewind:Ljava/lang/Runnable;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private cancelPendingTap()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->pendingTap:Ljava/lang/Runnable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->pendingTap:Ljava/lang/Runnable;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private captureFrame()V
    .locals 5

    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    move-result v4

    if-nez v4, :member_ok

    const-string v4, "\u5c4f\u5e55\u622a\u56fe"

    invoke-static {p0, v4}, Lcom/qingying/MemberGate;->show(Landroid/app/Activity;Ljava/lang/String;)V

    return-void

    :member_ok
    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    .line 13
    const/16 v2, 0x1c

    .line 14
    .line 15
    if-gt v0, v2, :cond_1

    .line 16
    .line 17
    const-string v0, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    filled-new-array {v0}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/16 v2, 0xc8

    .line 30
    .line 31
    invoke-virtual {p0, v0, v2}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    const-string v0, "\u8bf7\u5141\u8bb8\u5b58\u50a8\u6743\u9650\u540e\u518d\u622a\u56fe"

    .line 35
    .line 36
    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    const/4 v0, 0x1

    .line 45
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    int-to-long v0, v0

    .line 55
    const-wide/16 v2, 0x3e8

    .line 56
    .line 57
    mul-long/2addr v0, v2

    .line 58
    iget-object v2, p0, Lcom/qingying/PlayerActivity;->executor:Ljava/util/concurrent/ExecutorService;

    .line 59
    .line 60
    new-instance v3, Lcom/qingying/g0;

    .line 61
    .line 62
    invoke-direct {v3, p0, v0, v1}, Lcom/qingying/g0;-><init>(Lcom/qingying/PlayerActivity;J)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v2, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    :goto_0
    const-string v0, "\u89c6\u9891\u8fd8\u672a\u5c31\u7eea"

    .line 70
    .line 71
    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method private currentBrightness()F
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->screenBrightness:F

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    cmpl-float v1, v0, v1

    .line 13
    .line 14
    if-ltz v1, :cond_0

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "screen_brightness"

    .line 22
    .line 23
    invoke-static {v0, v1}, Landroid/provider/Settings$System;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    int-to-float v0, v0

    .line 28
    const/high16 v1, 0x437f0000    # 255.0f

    .line 29
    .line 30
    div-float/2addr v0, v1

    .line 31
    const/high16 v1, 0x3f800000    # 1.0f

    .line 32
    .line 33
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const v1, 0x3c23d70a    # 0.01f

    .line 38
    .line 39
    .line 40
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 41
    .line 42
    .line 43
    move-result v0
    :try_end_0
    .catch Landroid/provider/Settings$SettingNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    return v0

    .line 45
    :catch_0
    const/high16 v0, 0x3f000000    # 0.5f

    .line 46
    .line 47
    return v0
.end method

.method private cycleSpeed()V
    .locals 7

    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    move-result v6

    if-nez v6, :member_ok

    const-string v6, "\u500d\u901f\u64ad\u653e"

    invoke-static {p0, v6}, Lcom/qingying/MemberGate;->show(Landroid/app/Activity;Ljava/lang/String;)V

    const/4 v6, 0x1

    invoke-direct {p0, v6}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    return-void

    :member_ok
    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "\u500d\u901f\u5df2\u9501\u5b9a\uff0c\u957f\u6309\u500d\u901f\u6309\u94ae\u89e3\u9501"

    .line 8
    .line 9
    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, v2}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 21
    .line 22
    .line 23
    move v3, v1

    .line 24
    :goto_0
    sget-object v4, Lcom/qingying/PlayerActivity;->SPEEDS:[F

    .line 25
    .line 26
    array-length v5, v4

    .line 27
    if-ge v1, v5, :cond_2

    .line 28
    .line 29
    aget v4, v4, v1

    .line 30
    .line 31
    iget v5, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 32
    .line 33
    sub-float/2addr v4, v5

    .line 34
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    cmpg-float v5, v4, v0

    .line 39
    .line 40
    if-gez v5, :cond_1

    .line 41
    .line 42
    move v3, v1

    .line 43
    move v0, v4

    .line 44
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    add-int/2addr v3, v2

    .line 48
    array-length v0, v4

    .line 49
    rem-int/2addr v3, v0

    .line 50
    aget v0, v4, v3

    .line 51
    .line 52
    iput v0, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 53
    .line 54
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->refreshSpeedView()V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    iget v0, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 68
    .line 69
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->applySpeed(F)V

    .line 70
    .line 71
    .line 72
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    const-string v1, "\u500d\u901f "

    .line 75
    .line 76
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget v1, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 80
    .line 81
    invoke-direct {p0, v1}, Lcom/qingying/PlayerActivity;->speedText(F)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-wide/16 v3, 0x384

    .line 93
    .line 94
    invoke-direct {p0, v0, v3, v4}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 95
    .line 96
    .line 97
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->persistSpeed()V

    .line 98
    .line 99
    .line 100
    invoke-direct {p0, v2}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public static synthetic d(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$16(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private detectFrameRate()V
    .locals 3

    .line 1
    const-wide/16 v0, 0x28

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/qingying/PlayerActivity;->frameMs:J

    .line 4
    .line 5
    new-instance v0, Landroid/media/MediaMetadataRetriever;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/media/MediaMetadataRetriever;-><init>()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->videoUri:Landroid/net/Uri;

    .line 11
    .line 12
    invoke-virtual {v0, p0, v1}, Landroid/media/MediaMetadataRetriever;->setDataSource(Landroid/content/Context;Landroid/net/Uri;)V

    .line 13
    .line 14
    .line 15
    const/16 v1, 0x19

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    cmpl-float v2, v1, v2

    .line 29
    .line 30
    if-lez v2, :cond_0

    .line 31
    .line 32
    const/high16 v2, 0x447a0000    # 1000.0f

    .line 33
    .line 34
    div-float/2addr v2, v1

    .line 35
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    int-to-long v1, v1

    .line 45
    iput-wide v1, p0, Lcom/qingying/PlayerActivity;->frameMs:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception v1

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    :goto_0
    :try_start_1
    invoke-virtual {v0}, Landroid/media/MediaMetadataRetriever;->release()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :goto_1
    :try_start_2
    invoke-virtual {v0}, Landroid/media/MediaMetadataRetriever;->release()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 55
    .line 56
    .line 57
    :catch_0
    throw v1

    .line 58
    :catch_1
    :try_start_3
    invoke-virtual {v0}, Landroid/media/MediaMetadataRetriever;->release()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 59
    .line 60
    .line 61
    :catch_2
    return-void
.end method

.method private dp(I)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    int-to-float p1, p1

    .line 12
    mul-float/2addr v0, p1

    .line 13
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public static synthetic e(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$9(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/qingying/PlayerActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$captureFrame$25(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private finishBrightnessGesture()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->adjustingBrightness:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->hideBrightnessPanel:Ljava/lang/Runnable;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->hideBrightnessPanel:Ljava/lang/Runnable;

    .line 14
    .line 15
    const-wide/16 v2, 0x2bc

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private finishScrub()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->scrubbing:Z

    .line 3
    .line 4
    iget v1, p0, Lcom/qingying/PlayerActivity;->scrubTargetMs:I

    .line 5
    .line 6
    invoke-direct {p0, v1}, Lcom/qingying/PlayerActivity;->seek(I)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v2, "\u5df2\u5b9a\u4f4d "

    .line 12
    .line 13
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget v2, p0, Lcom/qingying/PlayerActivity;->scrubTargetMs:I

    .line 17
    .line 18
    int-to-long v2, v2

    .line 19
    invoke-static {v2, v3}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-wide/16 v2, 0x2bc

    .line 31
    .line 32
    invoke-direct {p0, v1, v2, v3}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 33
    .line 34
    .line 35
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->finished:Z

    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 40
    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    iget v2, p0, Lcom/qingying/PlayerActivity;->scrubTargetMs:I

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->getDuration()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    add-int/lit16 v1, v1, -0x1f4

    .line 50
    .line 51
    if-ge v2, v1, :cond_0

    .line 52
    .line 53
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->finished:Z

    .line 54
    .line 55
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->start()V

    .line 58
    .line 59
    .line 60
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updatePlayIcon()V

    .line 61
    .line 62
    .line 63
    :cond_0
    return-void
.end method

.method private finishVolumeGesture()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->adjustingVolume:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->hideVolumePanel:Ljava/lang/Runnable;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->hideVolumePanel:Ljava/lang/Runnable;

    .line 14
    .line 15
    const-wide/16 v2, 0x2bc

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic g(Lcom/qingying/PlayerActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$loadPlaylist$24(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(Lcom/qingying/PlayerActivity;Landroid/media/MediaPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$initPlayer$28(Landroid/media/MediaPlayer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private handleTap(Z)V
    .locals 7

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/qingying/PlayerActivity;->pendingTap:Ljava/lang/Runnable;

    .line 6
    .line 7
    const-wide/16 v3, 0x12c

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget-wide v5, p0, Lcom/qingying/PlayerActivity;->lastTapAt:J

    .line 12
    .line 13
    sub-long v5, v0, v5

    .line 14
    .line 15
    cmp-long v2, v5, v3

    .line 16
    .line 17
    if-gez v2, :cond_0

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelPendingTap()V

    .line 20
    .line 21
    .line 22
    const-wide/16 v0, 0x0

    .line 23
    .line 24
    iput-wide v0, p0, Lcom/qingying/PlayerActivity;->lastTapAt:J

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->togglePlay()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iput-wide v0, p0, Lcom/qingying/PlayerActivity;->lastTapAt:J

    .line 31
    .line 32
    new-instance v0, Lcom/qingying/x;

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-direct {v0, p0, p1, v1}, Lcom/qingying/x;-><init>(Lcom/qingying/PlayerActivity;ZI)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->pendingTap:Ljava/lang/Runnable;

    .line 39
    .line 40
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 41
    .line 42
    invoke-virtual {p1, v0, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private hidePlaylist()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->playlistPanel:Landroid/view/View;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private hideSystemBars()V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/qingying/v;->c(Landroid/view/Window;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/qingying/v;->b(Landroid/view/Window;)Landroid/view/WindowInsetsController;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lcom/qingying/v;->a()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {}, Lcom/qingying/v;->f()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    or-int/2addr v1, v2

    .line 33
    invoke-static {v0, v1}, Lcom/qingying/v;->e(Landroid/view/WindowInsetsController;I)V

    .line 34
    .line 35
    .line 36
    invoke-static {v0}, Lcom/qingying/v;->d(Landroid/view/WindowInsetsController;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void

    .line 40
    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const/16 v1, 0x1706

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public static synthetic i(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->lambda$initPlayer$29()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private inZone(Landroid/view/View;Landroid/view/MotionEvent;Z)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    int-to-float p1, p1

    .line 11
    const/4 v1, 0x0

    .line 12
    cmpg-float v2, v0, v1

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    if-lez v2, :cond_4

    .line 16
    .line 17
    cmpg-float v1, p1, v1

    .line 18
    .line 19
    if-gtz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    const v2, 0x3e851eb8    # 0.26f

    .line 31
    .line 32
    .line 33
    mul-float/2addr v2, p1

    .line 34
    cmpg-float v2, p2, v2

    .line 35
    .line 36
    if-ltz v2, :cond_4

    .line 37
    .line 38
    const v2, 0x3f428f5c    # 0.76f

    .line 39
    .line 40
    .line 41
    mul-float/2addr p1, v2

    .line 42
    cmpl-float p1, p2, p1

    .line 43
    .line 44
    if-lez p1, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 p1, 0x1

    .line 48
    if-eqz p3, :cond_3

    .line 49
    .line 50
    const p2, 0x3f19999a    # 0.6f

    .line 51
    .line 52
    .line 53
    mul-float/2addr v0, p2

    .line 54
    cmpl-float p2, v1, v0

    .line 55
    .line 56
    if-lez p2, :cond_2

    .line 57
    .line 58
    return p1

    .line 59
    :cond_2
    return v3

    .line 60
    :cond_3
    const p2, 0x3ecccccd    # 0.4f

    .line 61
    .line 62
    .line 63
    mul-float/2addr v0, p2

    .line 64
    cmpg-float p2, v1, v0

    .line 65
    .line 66
    if-gez p2, :cond_4

    .line 67
    .line 68
    return p1

    .line 69
    :cond_4
    :goto_0
    return v3
.end method

.method private initPlayer(Landroid/view/SurfaceHolder;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->detectFrameRate()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    new-instance v0, Landroid/media/MediaPlayer;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/media/MediaPlayer;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 10
    .line 11
    new-instance v1, Landroid/media/AudioAttributes$Builder;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/media/AudioAttributes$Builder;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-virtual {v1, v2}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v2, 0x3

    .line 22
    invoke-virtual {v1, v2}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Landroid/media/MediaPlayer;->setAudioAttributes(Landroid/media/AudioAttributes;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Landroid/media/MediaPlayer;->setDisplay(Landroid/view/SurfaceHolder;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->videoUri:Landroid/net/Uri;

    .line 41
    .line 42
    invoke-virtual {p1, p0, v0}, Landroid/media/MediaPlayer;->setDataSource(Landroid/content/Context;Landroid/net/Uri;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 46
    .line 47
    new-instance v0, Lcom/qingying/y;

    .line 48
    .line 49
    invoke-direct {v0, p0}, Lcom/qingying/y;-><init>(Lcom/qingying/PlayerActivity;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/media/MediaPlayer;->setOnVideoSizeChangedListener(Landroid/media/MediaPlayer$OnVideoSizeChangedListener;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 56
    .line 57
    new-instance v0, Lcom/qingying/z;

    .line 58
    .line 59
    invoke-direct {v0, p0}, Lcom/qingying/z;-><init>(Lcom/qingying/PlayerActivity;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/media/MediaPlayer;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 66
    .line 67
    new-instance v0, Lcom/qingying/a0;

    .line 68
    .line 69
    invoke-direct {v0, p0}, Lcom/qingying/a0;-><init>(Lcom/qingying/PlayerActivity;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/media/MediaPlayer;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 76
    .line 77
    new-instance v0, Lcom/qingying/b0;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lcom/qingying/b0;-><init>(Lcom/qingying/PlayerActivity;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/media/MediaPlayer;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 86
    .line 87
    invoke-virtual {p1}, Landroid/media/MediaPlayer;->prepareAsync()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :catch_0
    const-string p1, "\u65e0\u6cd5\u64ad\u653e\u8be5\u89c6\u9891"

    .line 92
    .line 93
    const/4 v0, 0x0

    .line 94
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public static synthetic j(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->lambda$new$0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private jumpBy(I)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    add-int/2addr v0, p1

    .line 15
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->getDuration()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->seek(I)V

    .line 31
    .line 32
    .line 33
    if-lez p1, :cond_1

    .line 34
    .line 35
    const-string p1, "+10s"

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const-string p1, "\u221210s"

    .line 39
    .line 40
    :goto_0
    const-wide/16 v0, 0x2bc

    .line 41
    .line 42
    invoke-direct {p0, p1, v0, v1}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 47
    .line 48
    .line 49
    :cond_2
    :goto_1
    return-void
.end method

.method public static synthetic k(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$12(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/qingying/PlayerActivity;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$10(Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private synthetic lambda$captureFrame$25(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string p1, "\u622a\u56fe\u5df2\u4fdd\u5b58\u5230\u76f8\u518c"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string p1, "\u622a\u56fe\u5931\u8d25\uff0c\u8bf7\u91cd\u8bd5"

    .line 7
    .line 8
    :goto_0
    const/4 v0, 0x0

    .line 9
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private synthetic lambda$captureFrame$26(J)V
    .locals 2

    .line 1
    new-instance v0, Landroid/media/MediaMetadataRetriever;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/media/MediaMetadataRetriever;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->videoUri:Landroid/net/Uri;

    .line 7
    .line 8
    invoke-virtual {v0, p0, v1}, Landroid/media/MediaMetadataRetriever;->setDataSource(Landroid/content/Context;Landroid/net/Uri;)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    invoke-virtual {v0, p1, p2, v1}, Landroid/media/MediaMetadataRetriever;->getFrameAtTime(JI)Landroid/graphics/Bitmap;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    :try_start_1
    invoke-virtual {v0}, Landroid/media/MediaMetadataRetriever;->release()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_2
    invoke-virtual {v0}, Landroid/media/MediaMetadataRetriever;->release()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 22
    .line 23
    .line 24
    :catch_0
    throw p1

    .line 25
    :catch_1
    :try_start_3
    invoke-virtual {v0}, Landroid/media/MediaMetadataRetriever;->release()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 26
    .line 27
    .line 28
    :catch_2
    const/4 p1, 0x0

    .line 29
    :catch_3
    :goto_0
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->saveFrame(Landroid/graphics/Bitmap;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const/4 p1, 0x0

    .line 40
    :goto_1
    new-instance p2, Lcom/qingying/x;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-direct {p2, p0, p1, v0}, Lcom/qingying/x;-><init>(Lcom/qingying/PlayerActivity;ZI)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method private synthetic lambda$handleTap$32(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->pendingTap:Ljava/lang/Runnable;

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->showPlaylist()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->controls:Landroid/view/View;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    :goto_0
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private synthetic lambda$initPlayer$27(Landroid/media/MediaPlayer;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->adjustVideoSize()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$initPlayer$28(Landroid/media/MediaPlayer;)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/media/MediaPlayer;->getDuration()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, p0, Lcom/qingying/PlayerActivity;->seekBar:Landroid/widget/SeekBar;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->adjustVideoSize()V

    .line 18
    .line 19
    .line 20
    const-wide/16 v2, -0x1

    .line 21
    .line 22
    iput-wide v2, p0, Lcom/qingying/PlayerActivity;->lastSavedBucket:J

    .line 23
    .line 24
    iget v2, p0, Lcom/qingying/PlayerActivity;->lastPosition:I

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    if-lez v2, :cond_0

    .line 28
    .line 29
    add-int/lit16 v1, v1, -0x7d0

    .line 30
    .line 31
    if-ge v2, v1, :cond_0

    .line 32
    .line 33
    move v1, v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v1, v3

    .line 36
    :goto_0
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-direct {p0, v2}, Lcom/qingying/PlayerActivity;->seek(I)V

    .line 39
    .line 40
    .line 41
    iget v2, p0, Lcom/qingying/PlayerActivity;->lastPosition:I

    .line 42
    .line 43
    int-to-long v4, v2

    .line 44
    const-wide/16 v6, 0x2710

    .line 45
    .line 46
    div-long/2addr v4, v6

    .line 47
    iput-wide v4, p0, Lcom/qingying/PlayerActivity;->lastSavedBucket:J

    .line 48
    .line 49
    new-instance v2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v4, "\u5df2\u56de\u5230\u4e0a\u6b21\u8fdb\u5ea6 "

    .line 52
    .line 53
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget v4, p0, Lcom/qingying/PlayerActivity;->lastPosition:I

    .line 57
    .line 58
    int-to-long v4, v4

    .line 59
    invoke-static {v4, v5}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    const-wide/16 v4, 0x578

    .line 71
    .line 72
    invoke-direct {p0, v2, v4, v5}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 73
    .line 74
    .line 75
    :cond_1
    invoke-virtual {p1}, Landroid/media/MediaPlayer;->start()V

    .line 76
    .line 77
    .line 78
    if-nez v1, :cond_2

    .line 79
    .line 80
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->recordHistory()V

    .line 81
    .line 82
    .line 83
    :cond_2
    iput-boolean v3, p0, Lcom/qingying/PlayerActivity;->finished:Z

    .line 84
    .line 85
    iget p1, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 86
    .line 87
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->applySpeed(F)V

    .line 88
    .line 89
    .line 90
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updatePlayIcon()V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 94
    .line 95
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->tick:Ljava/lang/Runnable;

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 98
    .line 99
    .line 100
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method private synthetic lambda$initPlayer$29()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->playAt(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$initPlayer$30(Landroid/media/MediaPlayer;)V
    .locals 4

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/qingying/PlayerActivity;->finished:Z

    .line 3
    .line 4
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->recordHistory()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updatePlayIcon()V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 11
    .line 12
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    sub-int/2addr v1, p1

    .line 19
    const-wide/16 v2, 0x4b0

    .line 20
    .line 21
    if-ge v0, v1, :cond_0

    .line 22
    .line 23
    const-string v0, "\u64ad\u653e\u7ed3\u675f\uff0c\u5373\u5c06\u64ad\u653e\u4e0b\u4e00\u4e2a"

    .line 24
    .line 25
    invoke-direct {p0, v0, v2, v3}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 29
    .line 30
    new-instance v1, Lcom/qingying/w;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-direct {v1, p0, v2}, Lcom/qingying/w;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 34
    .line 35
    .line 36
    const-wide/16 v2, 0x514

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const-string v0, "\u64ad\u653e\u7ed3\u675f"

    .line 43
    .line 44
    invoke-direct {p0, v0, v2, v3}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 45
    .line 46
    .line 47
    :goto_0
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method private synthetic lambda$initPlayer$31(Landroid/media/MediaPlayer;II)Z
    .locals 0

    .line 1
    const-string p1, "\u65e0\u6cd5\u64ad\u653e\u8be5\u89c6\u9891"

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method private synthetic lambda$loadPlaylist$23(Ljava/util/List;Ljava/lang/String;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    const/4 p1, -0x1

    .line 12
    iput p1, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    move v0, p1

    .line 16
    :goto_0
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-ge v0, v1, :cond_1

    .line 23
    .line 24
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/qingying/Video;

    .line 31
    .line 32
    iget-wide v1, v1, Lcom/qingying/Video;->id:J

    .line 33
    .line 34
    iget-wide v3, p0, Lcom/qingying/PlayerActivity;->currentId:J

    .line 35
    .line 36
    cmp-long v1, v1, v3

    .line 37
    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    iput v0, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    :goto_1
    iget v0, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 47
    .line 48
    if-gez v0, :cond_3

    .line 49
    .line 50
    new-instance v0, Lcom/qingying/Video;

    .line 51
    .line 52
    invoke-direct {v0}, Lcom/qingying/Video;-><init>()V

    .line 53
    .line 54
    .line 55
    iget-wide v1, p0, Lcom/qingying/PlayerActivity;->currentId:J

    .line 56
    .line 57
    iput-wide v1, v0, Lcom/qingying/Video;->id:J

    .line 58
    .line 59
    if-eqz p2, :cond_2

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const-string p2, "\u89c6\u9891"

    .line 63
    .line 64
    :goto_2
    iput-object p2, v0, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 65
    .line 66
    iget-object p2, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {p2, p1, v0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iput p1, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 72
    .line 73
    :cond_3
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->playlistAdapter:Lcom/qingying/PlayerActivity$PlaylistAdapter;

    .line 74
    .line 75
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 76
    .line 77
    .line 78
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updateNavButtons()V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method private synthetic lambda$loadPlaylist$24(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->bucketId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/qingying/VideoStore;->queryVideos(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/qingying/j0;

    .line 8
    .line 9
    invoke-direct {v1, p0, v0, p1}, Lcom/qingying/j0;-><init>(Lcom/qingying/PlayerActivity;Ljava/util/List;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private synthetic lambda$new$0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->badge:Landroid/view/View;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$new$1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->volumePanel:Landroid/view/View;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$new$2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->brightnessPanel:Landroid/view/View;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$new$3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->boosting:Z

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->rewinding:Z

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->controls:Landroid/view/View;

    .line 20
    .line 21
    const/16 v1, 0x8

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->lockBtn:Landroid/widget/ImageView;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method private synthetic lambda$new$4()V
    .locals 4

    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    move-result v3

    if-nez v3, :member_ok

    const-string v3, "\u500d\u901f\u64ad\u653e"

    invoke-static {p0, v3}, Lcom/qingying/MemberGate;->show(Landroid/app/Activity;Ljava/lang/String;)V

    return-void

    :member_ok
    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelPendingTap()V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->boosting:Z

    .line 21
    .line 22
    const/high16 v0, 0x40400000    # 3.0f

    .line 23
    .line 24
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->applySpeed(F)V

    .line 25
    .line 26
    .line 27
    const-string v0, "\u25b6\u25b6 3x \u5feb\u8fdb"

    .line 28
    .line 29
    const-wide/16 v1, 0x0

    .line 30
    .line 31
    invoke-direct {p0, v0, v1, v2}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->controls:Landroid/view/View;

    .line 35
    .line 36
    const/16 v1, 0x8

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    return-void
.end method

.method private synthetic lambda$new$5()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelPendingTap()V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->rewinding:Z

    .line 15
    .line 16
    const-string v0, "\u25c0\u25c0 \u5feb\u9000\u4e2d"

    .line 17
    .line 18
    const-wide/16 v1, 0x0

    .line 19
    .line 20
    invoke-direct {p0, v0, v1, v2}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->rewindStep:Ljava/lang/Runnable;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-void
.end method

.method private synthetic lambda$onCreate$10(Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->toggleSpeedLock()V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1
.end method

.method private synthetic lambda$onCreate$11(Landroid/view/View;)V
    .locals 0

    .line 1
    const/16 p1, -0x2710

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->jumpBy(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$onCreate$12(Landroid/view/View;)V
    .locals 0

    .line 1
    const/16 p1, 0x2710

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->jumpBy(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$onCreate$13(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, -0x1

    .line 2
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->stepFrame(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private synthetic lambda$onCreate$14(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->stepFrame(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private synthetic lambda$onCreate$15(Landroid/view/View;)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 2
    .line 3
    add-int/lit8 p1, p1, -0x1

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->playAt(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$onCreate$16(Landroid/view/View;)V
    .locals 0

    .line 1
    iget p1, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 2
    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->playAt(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$onCreate$17(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->toggleFavorite()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$18(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->captureFrame()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$19(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->toggleRotationLock()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$20(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->hidePlaylist()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$21(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->hidePlaylist()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p3}, Lcom/qingying/PlayerActivity;->playAt(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private synthetic lambda$onCreate$22()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->hint:Landroid/widget/TextView;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic lambda$onCreate$6(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->adjustVideoSize()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$7(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$8(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->togglePlay()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$9(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cycleSpeed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private loadPlaylist(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->executor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/qingying/p0;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, p1, v2}, Lcom/qingying/p0;-><init>(Landroid/app/Activity;Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic m(Lcom/qingying/PlayerActivity;Ljava/util/List;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/PlayerActivity;->lambda$loadPlaylist$23(Ljava/util/List;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$19(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->lambda$new$3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private onGesture(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 9

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_11

    .line 8
    .line 9
    if-eq v0, v2, :cond_9

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    const/4 v4, 0x3

    .line 13
    if-eq v0, v3, :cond_0

    .line 14
    .line 15
    if-eq v0, v4, :cond_9

    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget v3, p0, Lcom/qingying/PlayerActivity;->downX:F

    .line 23
    .line 24
    sub-float/2addr v0, v3

    .line 25
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    iget v3, p0, Lcom/qingying/PlayerActivity;->downY:F

    .line 30
    .line 31
    sub-float/2addr p2, v3

    .line 32
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->adjustingVolume:Z

    .line 33
    .line 34
    const/16 v5, 0xc

    .line 35
    .line 36
    const/16 v6, 0x8

    .line 37
    .line 38
    if-nez v3, :cond_1

    .line 39
    .line 40
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->adjustingBrightness:Z

    .line 41
    .line 42
    if-nez v3, :cond_1

    .line 43
    .line 44
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->scrubbing:Z

    .line 45
    .line 46
    if-nez v3, :cond_1

    .line 47
    .line 48
    iget v3, p0, Lcom/qingying/PlayerActivity;->downX:F

    .line 49
    .line 50
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    int-to-float v7, v7

    .line 55
    const v8, 0x3f19999a    # 0.6f

    .line 56
    .line 57
    .line 58
    mul-float/2addr v7, v8

    .line 59
    cmpl-float v3, v3, v7

    .line 60
    .line 61
    if-lez v3, :cond_1

    .line 62
    .line 63
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->boosting:Z

    .line 64
    .line 65
    if-nez v3, :cond_1

    .line 66
    .line 67
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->rewinding:Z

    .line 68
    .line 69
    if-nez v3, :cond_1

    .line 70
    .line 71
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    invoke-direct {p0, v5}, Lcom/qingying/PlayerActivity;->dp(I)I

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    int-to-float v7, v7

    .line 80
    cmpl-float v3, v3, v7

    .line 81
    .line 82
    if-lez v3, :cond_1

    .line 83
    .line 84
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    cmpl-float v3, v3, v7

    .line 93
    .line 94
    if-lez v3, :cond_1

    .line 95
    .line 96
    iput-boolean v2, p0, Lcom/qingying/PlayerActivity;->adjustingVolume:Z

    .line 97
    .line 98
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->audioManager:Landroid/media/AudioManager;

    .line 99
    .line 100
    invoke-virtual {v3, v4}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    iput v3, p0, Lcom/qingying/PlayerActivity;->volumeMax:I

    .line 105
    .line 106
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->audioManager:Landroid/media/AudioManager;

    .line 107
    .line 108
    invoke-virtual {v3, v4}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    iput v3, p0, Lcom/qingying/PlayerActivity;->volumeStart:I

    .line 113
    .line 114
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->volumeProgress:Landroid/widget/ProgressBar;

    .line 115
    .line 116
    iget v4, p0, Lcom/qingying/PlayerActivity;->volumeMax:I

    .line 117
    .line 118
    invoke-virtual {v3, v4}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 119
    .line 120
    .line 121
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->volumeProgress:Landroid/widget/ProgressBar;

    .line 122
    .line 123
    iget v4, p0, Lcom/qingying/PlayerActivity;->volumeStart:I

    .line 124
    .line 125
    invoke-virtual {v3, v4}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 126
    .line 127
    .line 128
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->volumePanel:Landroid/view/View;

    .line 129
    .line 130
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 131
    .line 132
    .line 133
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->brightnessPanel:Landroid/view/View;

    .line 134
    .line 135
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 136
    .line 137
    .line 138
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 139
    .line 140
    iget-object v4, p0, Lcom/qingying/PlayerActivity;->hideVolumePanel:Ljava/lang/Runnable;

    .line 141
    .line 142
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 143
    .line 144
    .line 145
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 146
    .line 147
    iget-object v4, p0, Lcom/qingying/PlayerActivity;->hideBrightnessPanel:Ljava/lang/Runnable;

    .line 148
    .line 149
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 150
    .line 151
    .line 152
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 153
    .line 154
    iget-object v4, p0, Lcom/qingying/PlayerActivity;->hideBadge:Ljava/lang/Runnable;

    .line 155
    .line 156
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 157
    .line 158
    .line 159
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->badge:Landroid/view/View;

    .line 160
    .line 161
    invoke-virtual {v3, v6}, Landroid/view/View;->setVisibility(I)V

    .line 162
    .line 163
    .line 164
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelLongPress()V

    .line 165
    .line 166
    .line 167
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelPendingTap()V

    .line 168
    .line 169
    .line 170
    :cond_1
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->adjustingBrightness:Z

    .line 171
    .line 172
    if-nez v3, :cond_2

    .line 173
    .line 174
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->adjustingVolume:Z

    .line 175
    .line 176
    if-nez v3, :cond_2

    .line 177
    .line 178
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->scrubbing:Z

    .line 179
    .line 180
    if-nez v3, :cond_2

    .line 181
    .line 182
    iget v3, p0, Lcom/qingying/PlayerActivity;->downX:F

    .line 183
    .line 184
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    int-to-float v4, v4

    .line 189
    const v7, 0x3ecccccd    # 0.4f

    .line 190
    .line 191
    .line 192
    mul-float/2addr v4, v7

    .line 193
    cmpg-float v3, v3, v4

    .line 194
    .line 195
    if-gez v3, :cond_2

    .line 196
    .line 197
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->boosting:Z

    .line 198
    .line 199
    if-nez v3, :cond_2

    .line 200
    .line 201
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->rewinding:Z

    .line 202
    .line 203
    if-nez v3, :cond_2

    .line 204
    .line 205
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    invoke-direct {p0, v5}, Lcom/qingying/PlayerActivity;->dp(I)I

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    int-to-float v4, v4

    .line 214
    cmpl-float v3, v3, v4

    .line 215
    .line 216
    if-lez v3, :cond_2

    .line 217
    .line 218
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    cmpl-float v3, v3, v4

    .line 227
    .line 228
    if-lez v3, :cond_2

    .line 229
    .line 230
    iput-boolean v2, p0, Lcom/qingying/PlayerActivity;->adjustingBrightness:Z

    .line 231
    .line 232
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->currentBrightness()F

    .line 233
    .line 234
    .line 235
    move-result v3

    .line 236
    iput v3, p0, Lcom/qingying/PlayerActivity;->brightnessStart:F

    .line 237
    .line 238
    iget-object v4, p0, Lcom/qingying/PlayerActivity;->brightnessProgress:Landroid/widget/ProgressBar;

    .line 239
    .line 240
    const/high16 v5, 0x447a0000    # 1000.0f

    .line 241
    .line 242
    mul-float/2addr v3, v5

    .line 243
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    invoke-virtual {v4, v3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 248
    .line 249
    .line 250
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->brightnessPanel:Landroid/view/View;

    .line 251
    .line 252
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 253
    .line 254
    .line 255
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->volumePanel:Landroid/view/View;

    .line 256
    .line 257
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 258
    .line 259
    .line 260
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 261
    .line 262
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->hideBrightnessPanel:Ljava/lang/Runnable;

    .line 263
    .line 264
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 265
    .line 266
    .line 267
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 268
    .line 269
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->hideVolumePanel:Ljava/lang/Runnable;

    .line 270
    .line 271
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 272
    .line 273
    .line 274
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 275
    .line 276
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->hideBadge:Ljava/lang/Runnable;

    .line 277
    .line 278
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 279
    .line 280
    .line 281
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->badge:Landroid/view/View;

    .line 282
    .line 283
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 284
    .line 285
    .line 286
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelLongPress()V

    .line 287
    .line 288
    .line 289
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelPendingTap()V

    .line 290
    .line 291
    .line 292
    :cond_2
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->scrubbing:Z

    .line 293
    .line 294
    if-nez v1, :cond_3

    .line 295
    .line 296
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->adjustingVolume:Z

    .line 297
    .line 298
    if-nez v1, :cond_3

    .line 299
    .line 300
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->adjustingBrightness:Z

    .line 301
    .line 302
    if-nez v1, :cond_3

    .line 303
    .line 304
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 305
    .line 306
    if-eqz v1, :cond_3

    .line 307
    .line 308
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 309
    .line 310
    if-eqz v1, :cond_3

    .line 311
    .line 312
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 313
    .line 314
    .line 315
    move-result v1

    .line 316
    const/16 v3, 0x18

    .line 317
    .line 318
    invoke-direct {p0, v3}, Lcom/qingying/PlayerActivity;->dp(I)I

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    int-to-float v3, v3

    .line 323
    cmpl-float v1, v1, v3

    .line 324
    .line 325
    if-lez v1, :cond_3

    .line 326
    .line 327
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 328
    .line 329
    .line 330
    move-result v1

    .line 331
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    cmpl-float v1, v1, v3

    .line 336
    .line 337
    if-lez v1, :cond_3

    .line 338
    .line 339
    iput-boolean v2, p0, Lcom/qingying/PlayerActivity;->scrubbing:Z

    .line 340
    .line 341
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 342
    .line 343
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    .line 344
    .line 345
    .line 346
    move-result v1

    .line 347
    iput v1, p0, Lcom/qingying/PlayerActivity;->scrubStartMs:I

    .line 348
    .line 349
    iput v1, p0, Lcom/qingying/PlayerActivity;->scrubTargetMs:I

    .line 350
    .line 351
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelLongPress()V

    .line 352
    .line 353
    .line 354
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelPendingTap()V

    .line 355
    .line 356
    .line 357
    invoke-direct {p0, v2}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 358
    .line 359
    .line 360
    :cond_3
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->adjustingVolume:Z

    .line 361
    .line 362
    if-eqz v1, :cond_4

    .line 363
    .line 364
    invoke-direct {p0, p1, p2}, Lcom/qingying/PlayerActivity;->updateVolume(Landroid/view/View;F)V

    .line 365
    .line 366
    .line 367
    goto :goto_0

    .line 368
    :cond_4
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->adjustingBrightness:Z

    .line 369
    .line 370
    if-eqz v1, :cond_5

    .line 371
    .line 372
    invoke-direct {p0, p1, p2}, Lcom/qingying/PlayerActivity;->updateBrightness(Landroid/view/View;F)V

    .line 373
    .line 374
    .line 375
    goto :goto_0

    .line 376
    :cond_5
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->scrubbing:Z

    .line 377
    .line 378
    if-eqz v1, :cond_6

    .line 379
    .line 380
    invoke-direct {p0, p1, v0}, Lcom/qingying/PlayerActivity;->updateScrub(Landroid/view/View;F)V

    .line 381
    .line 382
    .line 383
    goto :goto_0

    .line 384
    :cond_6
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 385
    .line 386
    .line 387
    move-result p1

    .line 388
    const/16 v0, 0x24

    .line 389
    .line 390
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->dp(I)I

    .line 391
    .line 392
    .line 393
    move-result v1

    .line 394
    int-to-float v1, v1

    .line 395
    cmpl-float p1, p1, v1

    .line 396
    .line 397
    if-gtz p1, :cond_7

    .line 398
    .line 399
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 400
    .line 401
    .line 402
    move-result p1

    .line 403
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->dp(I)I

    .line 404
    .line 405
    .line 406
    move-result p2

    .line 407
    int-to-float p2, p2

    .line 408
    cmpl-float p1, p1, p2

    .line 409
    .line 410
    if-lez p1, :cond_8

    .line 411
    .line 412
    :cond_7
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelLongPress()V

    .line 413
    .line 414
    .line 415
    :cond_8
    :goto_0
    return v2

    .line 416
    :cond_9
    iget-boolean p1, p0, Lcom/qingying/PlayerActivity;->boosting:Z

    .line 417
    .line 418
    if-nez p1, :cond_a

    .line 419
    .line 420
    iget-boolean p1, p0, Lcom/qingying/PlayerActivity;->rewinding:Z

    .line 421
    .line 422
    if-nez p1, :cond_a

    .line 423
    .line 424
    iget-boolean p1, p0, Lcom/qingying/PlayerActivity;->scrubbing:Z

    .line 425
    .line 426
    if-nez p1, :cond_a

    .line 427
    .line 428
    iget-boolean p1, p0, Lcom/qingying/PlayerActivity;->adjustingVolume:Z

    .line 429
    .line 430
    if-nez p1, :cond_a

    .line 431
    .line 432
    iget-boolean p1, p0, Lcom/qingying/PlayerActivity;->adjustingBrightness:Z

    .line 433
    .line 434
    if-eqz p1, :cond_b

    .line 435
    .line 436
    :cond_a
    move v1, v2

    .line 437
    :cond_b
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelLongPress()V

    .line 438
    .line 439
    .line 440
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->stopBoost()V

    .line 441
    .line 442
    .line 443
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->stopRewind()V

    .line 444
    .line 445
    .line 446
    iget-boolean p1, p0, Lcom/qingying/PlayerActivity;->scrubbing:Z

    .line 447
    .line 448
    if-eqz p1, :cond_c

    .line 449
    .line 450
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->finishScrub()V

    .line 451
    .line 452
    .line 453
    :cond_c
    iget-boolean p1, p0, Lcom/qingying/PlayerActivity;->adjustingVolume:Z

    .line 454
    .line 455
    if-eqz p1, :cond_d

    .line 456
    .line 457
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->finishVolumeGesture()V

    .line 458
    .line 459
    .line 460
    :cond_d
    iget-boolean p1, p0, Lcom/qingying/PlayerActivity;->adjustingBrightness:Z

    .line 461
    .line 462
    if-eqz p1, :cond_e

    .line 463
    .line 464
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->finishBrightnessGesture()V

    .line 465
    .line 466
    .line 467
    :cond_e
    if-nez v1, :cond_10

    .line 468
    .line 469
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 470
    .line 471
    .line 472
    move-result-wide p1

    .line 473
    iget-wide v0, p0, Lcom/qingying/PlayerActivity;->downAt:J

    .line 474
    .line 475
    sub-long/2addr p1, v0

    .line 476
    const-wide/16 v0, 0xfa

    .line 477
    .line 478
    cmp-long p1, p1, v0

    .line 479
    .line 480
    if-gez p1, :cond_10

    .line 481
    .line 482
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->playlistPanel:Landroid/view/View;

    .line 483
    .line 484
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 485
    .line 486
    .line 487
    move-result p1

    .line 488
    if-nez p1, :cond_f

    .line 489
    .line 490
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->hidePlaylist()V

    .line 491
    .line 492
    .line 493
    goto :goto_1

    .line 494
    :cond_f
    iget-boolean p1, p0, Lcom/qingying/PlayerActivity;->leftZone:Z

    .line 495
    .line 496
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->handleTap(Z)V

    .line 497
    .line 498
    .line 499
    :cond_10
    :goto_1
    return v2

    .line 500
    :cond_11
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 501
    .line 502
    .line 503
    move-result v0

    .line 504
    iput v0, p0, Lcom/qingying/PlayerActivity;->downX:F

    .line 505
    .line 506
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 507
    .line 508
    .line 509
    move-result v0

    .line 510
    iput v0, p0, Lcom/qingying/PlayerActivity;->downY:F

    .line 511
    .line 512
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 513
    .line 514
    .line 515
    move-result-wide v3

    .line 516
    iput-wide v3, p0, Lcom/qingying/PlayerActivity;->downAt:J

    .line 517
    .line 518
    invoke-direct {p0, p1, p2, v2}, Lcom/qingying/PlayerActivity;->inZone(Landroid/view/View;Landroid/view/MotionEvent;Z)Z

    .line 519
    .line 520
    .line 521
    move-result v0

    .line 522
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->rightZone:Z

    .line 523
    .line 524
    invoke-direct {p0, p1, p2, v1}, Lcom/qingying/PlayerActivity;->inZone(Landroid/view/View;Landroid/view/MotionEvent;Z)Z

    .line 525
    .line 526
    .line 527
    move-result p1

    .line 528
    iput-boolean p1, p0, Lcom/qingying/PlayerActivity;->leftZone:Z

    .line 529
    .line 530
    iget-boolean p2, p0, Lcom/qingying/PlayerActivity;->rightZone:Z

    .line 531
    .line 532
    const-wide/16 v0, 0x15e

    .line 533
    .line 534
    if-eqz p2, :cond_12

    .line 535
    .line 536
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 537
    .line 538
    iget-object p2, p0, Lcom/qingying/PlayerActivity;->startBoost:Ljava/lang/Runnable;

    .line 539
    .line 540
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 541
    .line 542
    .line 543
    goto :goto_2

    .line 544
    :cond_12
    if-eqz p1, :cond_13

    .line 545
    .line 546
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 547
    .line 548
    iget-object p2, p0, Lcom/qingying/PlayerActivity;->startRewind:Ljava/lang/Runnable;

    .line 549
    .line 550
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 551
    .line 552
    .line 553
    :cond_13
    :goto_2
    return v2
.end method

.method public static synthetic p(Lcom/qingying/PlayerActivity;Landroid/media/MediaPlayer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$initPlayer$30(Landroid/media/MediaPlayer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private persistSpeed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->prefs:Landroid/content/SharedPreferences;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "speed"

    .line 10
    .line 11
    iget v2, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 12
    .line 13
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private playAt(I)V
    .locals 3

    .line 1
    if-ltz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ge p1, v0, :cond_2

    .line 10
    .line 11
    iget v0, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->recordHistory()V

    .line 17
    .line 18
    .line 19
    iput p1, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 20
    .line 21
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/qingying/Video;

    .line 28
    .line 29
    iget-wide v0, p1, Lcom/qingying/Video;->id:J

    .line 30
    .line 31
    iput-wide v0, p0, Lcom/qingying/PlayerActivity;->currentId:J

    .line 32
    .line 33
    sget-object v2, Landroid/provider/MediaStore$Video$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 34
    .line 35
    invoke-static {v2, v0, v1}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->videoUri:Landroid/net/Uri;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->titleView:Landroid/widget/TextView;

    .line 42
    .line 43
    iget-object p1, p1, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updateFavoriteIcon()V

    .line 49
    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    iput-boolean p1, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 53
    .line 54
    iput-boolean p1, p0, Lcom/qingying/PlayerActivity;->finished:Z

    .line 55
    .line 56
    iget-wide v0, p0, Lcom/qingying/PlayerActivity;->currentId:J

    .line 57
    .line 58
    invoke-static {p0, v0, v1}, Lcom/qingying/PlayHistoryStore;->position(Landroid/content/Context;J)J

    .line 59
    .line 60
    .line 61
    move-result-wide v0

    .line 62
    long-to-int v0, v0

    .line 63
    iput v0, p0, Lcom/qingying/PlayerActivity;->lastPosition:I

    .line 64
    .line 65
    const-wide/16 v0, -0x1

    .line 66
    .line 67
    iput-wide v0, p0, Lcom/qingying/PlayerActivity;->lastSavedBucket:J

    .line 68
    .line 69
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->releasePlayer()V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->seekBar:Landroid/widget/SeekBar;

    .line 73
    .line 74
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->timeView:Landroid/widget/TextView;

    .line 78
    .line 79
    const-string v0, "00:00 / 00:00"

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->playlistAdapter:Lcom/qingying/PlayerActivity$PlaylistAdapter;

    .line 85
    .line 86
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 87
    .line 88
    .line 89
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updateNavButtons()V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->surface:Landroid/view/SurfaceView;

    .line 93
    .line 94
    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p1}, Landroid/view/Surface;->isValid()Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_1

    .line 107
    .line 108
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->surface:Landroid/view/SurfaceView;

    .line 109
    .line 110
    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->initPlayer(Landroid/view/SurfaceHolder;)V

    .line 115
    .line 116
    .line 117
    :cond_1
    const/4 p1, 0x1

    .line 118
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 119
    .line 120
    .line 121
    :cond_2
    :goto_0
    return-void
.end method

.method public static synthetic q(Lcom/qingying/PlayerActivity;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/PlayerActivity;->onGesture(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic r(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$11(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private recordHistory()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    iget-wide v3, p0, Lcom/qingying/PlayerActivity;->currentId:J

    .line 10
    .line 11
    const-wide/16 v1, 0x0

    .line 12
    .line 13
    cmp-long v1, v3, v1

    .line 14
    .line 15
    if-gez v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    int-to-long v5, v0

    .line 23
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getDuration()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    int-to-long v7, v0

    .line 30
    move-object v2, p0

    .line 31
    invoke-static/range {v2 .. v8}, Lcom/qingying/PlayHistoryStore;->record(Landroid/content/Context;JJJ)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method private refreshSpeedView()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->speedView:Landroid/widget/TextView;

    .line 2
    .line 3
    iget v1, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 4
    .line 5
    invoke-direct {p0, v1}, Lcom/qingying/PlayerActivity;->speedText(F)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->speedView:Landroid/widget/TextView;

    .line 13
    .line 14
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->speedLockIcon:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v1, v2

    .line 23
    :goto_0
    invoke-virtual {v0, v1, v2, v2, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private releasePlayer()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->tick:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->cancelLongPress()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->stopBoost()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->stopRewind()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    :try_start_0
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->release()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    :catch_0
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public static synthetic s(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$17(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private saveFrame(Landroid/graphics/Bitmap;)Z
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "QY_"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, ".jpg"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    :try_start_0
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 26
    .line 27
    const/16 v3, 0x1d

    .line 28
    .line 29
    const/4 v4, 0x1

    .line 30
    const/16 v5, 0x5f

    .line 31
    .line 32
    if-lt v2, v3, :cond_3

    .line 33
    .line 34
    new-instance v2, Landroid/content/ContentValues;

    .line 35
    .line 36
    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v3, "_display_name"

    .line 40
    .line 41
    invoke-virtual {v2, v3, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v0, "mime_type"

    .line 45
    .line 46
    const-string v3, "image/jpeg"

    .line 47
    .line 48
    invoke-virtual {v2, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v0, "relative_path"

    .line 52
    .line 53
    const-string v3, "Pictures/\u8f7b\u5f71"

    .line 54
    .line 55
    invoke-virtual {v2, v0, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget-object v3, Landroid/provider/MediaStore$Images$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 63
    .line 64
    invoke-virtual {v0, v3, v2}, Landroid/content/ContentResolver;->insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-nez v0, :cond_0

    .line 69
    .line 70
    return v1

    .line 71
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v2, v0}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    .line 76
    .line 77
    .line 78
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    if-eqz v0, :cond_1

    .line 80
    .line 81
    :try_start_1
    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 82
    .line 83
    invoke-virtual {p1, v2, v5, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 84
    .line 85
    .line 86
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 87
    if-eqz p1, :cond_1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :catchall_0
    move-exception p1

    .line 91
    :try_start_2
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :catchall_1
    move-exception v0

    .line 96
    :try_start_3
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 97
    .line 98
    .line 99
    :goto_0
    throw p1

    .line 100
    :cond_1
    move v4, v1

    .line 101
    :goto_1
    if-eqz v0, :cond_2

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 104
    .line 105
    .line 106
    :cond_2
    return v4

    .line 107
    :cond_3
    new-instance v2, Ljava/io/File;

    .line 108
    .line 109
    sget-object v3, Landroid/os/Environment;->DIRECTORY_PICTURES:Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {v3}, Landroid/os/Environment;->getExternalStoragePublicDirectory(Ljava/lang/String;)Ljava/io/File;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    const-string v6, "\u8f7b\u5f71"

    .line 116
    .line 117
    invoke-direct {v2, v3, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-nez v3, :cond_4

    .line 125
    .line 126
    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    if-nez v3, :cond_4

    .line 131
    .line 132
    return v1

    .line 133
    :cond_4
    new-instance v3, Ljava/io/File;

    .line 134
    .line 135
    invoke-direct {v3, v2, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    new-instance v0, Ljava/io/FileOutputStream;

    .line 139
    .line 140
    invoke-direct {v0, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 141
    .line 142
    .line 143
    :try_start_4
    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 144
    .line 145
    invoke-virtual {p1, v2, v5, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 146
    .line 147
    .line 148
    move-result p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 149
    if-nez p1, :cond_5

    .line 150
    .line 151
    :try_start_5
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 152
    .line 153
    .line 154
    return v1

    .line 155
    :cond_5
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    filled-new-array {p1}, [Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    const/4 v0, 0x0

    .line 167
    invoke-static {p0, p1, v0, v0}, Landroid/media/MediaScannerConnection;->scanFile(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;Landroid/media/MediaScannerConnection$OnScanCompletedListener;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 168
    .line 169
    .line 170
    return v4

    .line 171
    :catchall_2
    move-exception p1

    .line 172
    :try_start_6
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 173
    .line 174
    .line 175
    goto :goto_2

    .line 176
    :catchall_3
    move-exception v0

    .line 177
    :try_start_7
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 178
    .line 179
    .line 180
    :goto_2
    throw p1
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 181
    :catch_0
    return v1
.end method

.method private seek(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 7
    .line 8
    const/16 v2, 0x1a

    .line 9
    .line 10
    if-lt v1, v2, :cond_1

    .line 11
    .line 12
    int-to-long v1, p1

    .line 13
    invoke-static {v0, v1, v2}, Lcom/qingying/u;->a(Landroid/media/MediaPlayer;J)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    invoke-virtual {v0, p1}, Landroid/media/MediaPlayer;->seekTo(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    :catch_0
    :goto_0
    return-void
.end method

.method private setControlsVisible(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/16 v0, 0x8

    .line 6
    .line 7
    :goto_0
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->controls:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->lockBtn:Landroid/widget/ImageView;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->hideControls:Ljava/lang/Runnable;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 22
    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 27
    .line 28
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->hideControls:Ljava/lang/Runnable;

    .line 29
    .line 30
    const-wide/16 v1, 0xfa0

    .line 31
    .line 32
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method private setupSpeedLockIcon()V
    .locals 3

    .line 1
    sget v0, Lcom/qingying/R$drawable;->ic_lock_closed:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->speedLockIcon:Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    const/16 v0, 0xe

    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->dp(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->speedLockIcon:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v1, v2, v2, v0, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->speedView:Landroid/widget/TextView;

    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    invoke-direct {p0, v1}, Lcom/qingying/PlayerActivity;->dp(I)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setCompoundDrawablePadding(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private showBadge(Ljava/lang/String;J)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->badge:Landroid/view/View;

    .line 2
    .line 3
    check-cast v0, Landroid/widget/TextView;

    .line 4
    .line 5
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->badgeText:Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->badge:Landroid/view/View;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->hideBadge:Ljava/lang/Runnable;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    const-wide/16 v0, 0x0

    .line 24
    .line 25
    cmp-long p1, p2, v0

    .line 26
    .line 27
    if-lez p1, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->hideBadge:Ljava/lang/Runnable;

    .line 32
    .line 33
    invoke-virtual {p1, v0, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method private showPlaylist()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->playlistPanel:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->controls:Landroid/view/View;

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->lockBtn:Landroid/widget/ImageView;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->hideControls:Ljava/lang/Runnable;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->playlistAdapter:Lcom/qingying/PlayerActivity$PlaylistAdapter;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private speedText(F)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, ".0"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    add-int/lit8 v0, v0, -0x2

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p1, "x"

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    return-object p1
.end method

.method private stepFrame(I)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->pause()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updatePlayIcon()V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    int-to-long v0, v0

    .line 32
    int-to-long v2, p1

    .line 33
    iget-wide v4, p0, Lcom/qingying/PlayerActivity;->frameMs:J

    .line 34
    .line 35
    mul-long/2addr v2, v4

    .line 36
    add-long/2addr v2, v0

    .line 37
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/media/MediaPlayer;->getDuration()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    int-to-long v0, p1

    .line 44
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    const-wide/16 v2, 0x0

    .line 49
    .line 50
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    :try_start_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 55
    .line 56
    const/16 v2, 0x1a

    .line 57
    .line 58
    if-lt p1, v2, :cond_2

    .line 59
    .line 60
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 61
    .line 62
    long-to-int v2, v0

    .line 63
    int-to-long v2, v2

    .line 64
    invoke-static {p1, v2, v3}, Lcom/qingying/u;->b(Landroid/media/MediaPlayer;J)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 69
    .line 70
    long-to-int v2, v0

    .line 71
    invoke-virtual {p1, v2}, Landroid/media/MediaPlayer;->seekTo(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    .line 74
    :catch_0
    :goto_0
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->seekBar:Landroid/widget/SeekBar;

    .line 75
    .line 76
    long-to-int v0, v0

    .line 77
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->timeView:Landroid/widget/TextView;

    .line 81
    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    int-to-long v2, v0

    .line 88
    invoke-static {v2, v3}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v0, " / "

    .line 96
    .line 97
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 101
    .line 102
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getDuration()I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    int-to-long v4, v0

    .line 107
    invoke-static {v4, v5}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 119
    .line 120
    .line 121
    new-instance p1, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-string v0, "\u9010\u5e27 \u00b7 "

    .line 124
    .line 125
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v2, v3}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    const-wide/16 v0, 0x2bc

    .line 140
    .line 141
    invoke-direct {p0, p1, v0, v1}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 142
    .line 143
    .line 144
    const/4 p1, 0x1

    .line 145
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 146
    .line 147
    .line 148
    :cond_3
    :goto_1
    return-void
.end method

.method private stopBoost()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->boosting:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->boosting:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->hideBadge:Ljava/lang/Runnable;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->badge:Landroid/view/View;

    .line 17
    .line 18
    const/16 v1, 0x8

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    iget v0, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 24
    .line 25
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->applySpeed(F)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private stopRewind()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->rewinding:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->rewinding:Z

    .line 8
    .line 9
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->rewindStep:Ljava/lang/Runnable;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->hideBadge:Ljava/lang/Runnable;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->badge:Landroid/view/View;

    .line 24
    .line 25
    const/16 v1, 0x8

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static synthetic t(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->lambda$new$1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private toggleFavorite()V
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/qingying/PlayerActivity;->currentId:J

    .line 2
    .line 3
    invoke-static {p0, v0, v1}, Lcom/qingying/FavoritesStore;->toggle(Landroid/content/Context;J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updateFavoriteIcon()V

    .line 8
    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-string v0, "\u5df2\u6536\u85cf \u2605"

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v0, "\u5df2\u53d6\u6d88\u6536\u85cf"

    .line 16
    .line 17
    :goto_0
    const-wide/16 v1, 0x384

    .line 18
    .line 19
    invoke-direct {p0, v0, v1, v2}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private togglePlay()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->pause()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0, v1}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->finished:Z

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->seek(I)V

    .line 32
    .line 33
    .line 34
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->finished:Z

    .line 35
    .line 36
    :cond_2
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->start()V

    .line 39
    .line 40
    .line 41
    iget v0, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 42
    .line 43
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->applySpeed(F)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0, v1}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 50
    .line 51
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->hideControls:Ljava/lang/Runnable;

    .line 52
    .line 53
    const-wide/16 v2, 0xbb8

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 56
    .line 57
    .line 58
    :goto_0
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updatePlayIcon()V

    .line 59
    .line 60
    .line 61
    :cond_3
    :goto_1
    return-void
.end method

.method private toggleRotationLock()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->rotationLocked:Z

    .line 2
    .line 3
    xor-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput-boolean v1, p0, Lcom/qingying/PlayerActivity;->rotationLocked:Z

    .line 6
    .line 7
    const-wide/16 v1, 0x384

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/16 v0, 0xe

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->lockBtn:Landroid/widget/ImageView;

    .line 17
    .line 18
    sget v3, Lcom/qingying/R$drawable;->ic_lock_closed:I

    .line 19
    .line 20
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 21
    .line 22
    .line 23
    const-string v0, "\u5df2\u9501\u5b9a\u5c4f\u5e55\u65b9\u5411"

    .line 24
    .line 25
    invoke-direct {p0, v0, v1, v2}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    const/16 v0, 0xa

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->lockBtn:Landroid/widget/ImageView;

    .line 35
    .line 36
    sget v3, Lcom/qingying/R$drawable;->ic_lock_open:I

    .line 37
    .line 38
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 39
    .line 40
    .line 41
    const-string v0, "\u5df2\u6062\u590d\u81ea\u52a8\u65cb\u8f6c"

    .line 42
    .line 43
    invoke-direct {p0, v0, v1, v2}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method private toggleSpeedLock()V
    .locals 5

    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    move-result v4

    if-nez v4, :member_ok

    const-string v4, "\u500d\u901f\u64ad\u653e"

    invoke-static {p0, v4}, Lcom/qingying/MemberGate;->show(Landroid/app/Activity;Ljava/lang/String;)V

    return-void

    :member_ok
    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z

    .line 6
    .line 7
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->prefs:Landroid/content/SharedPreferences;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v2, "speedLocked"

    .line 16
    .line 17
    iget-boolean v3, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z

    .line 18
    .line 19
    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->refreshSpeedView()V

    .line 27
    .line 28
    .line 29
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const-string v0, "\u500d\u901f\u5df2\u9501\u5b9a"

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const-string v0, "\u500d\u901f\u5df2\u89e3\u9501"

    .line 37
    .line 38
    :goto_0
    const-wide/16 v2, 0x384

    .line 39
    .line 40
    invoke-direct {p0, v0, v2, v3}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0, v1}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public static synthetic u(Lcom/qingying/PlayerActivity;Landroid/media/MediaPlayer;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qingying/PlayerActivity;->lambda$initPlayer$27(Landroid/media/MediaPlayer;II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private updateBrightness(Landroid/view/View;F)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget v0, p0, Lcom/qingying/PlayerActivity;->brightnessStart:F

    .line 11
    .line 12
    int-to-float p1, p1

    .line 13
    const v1, 0x3f4ccccd    # 0.8f

    .line 14
    .line 15
    .line 16
    mul-float/2addr p1, v1

    .line 17
    div-float/2addr p2, p1

    .line 18
    sub-float/2addr v0, p2

    .line 19
    const/high16 p1, 0x3f800000    # 1.0f

    .line 20
    .line 21
    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const p2, 0x3c23d70a    # 0.01f

    .line 26
    .line 27
    .line 28
    invoke-static {p2, p1}, Ljava/lang/Math;->max(FF)F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    iput p1, p2, Landroid/view/WindowManager$LayoutParams;->screenBrightness:F

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, p2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, Lcom/qingying/PlayerActivity;->brightnessProgress:Landroid/widget/ProgressBar;

    .line 50
    .line 51
    const/high16 v0, 0x447a0000    # 1000.0f

    .line 52
    .line 53
    mul-float/2addr p1, v0

    .line 54
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-virtual {p2, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->brightnessPanel:Landroid/view/View;

    .line 62
    .line 63
    const/4 p2, 0x0

    .line 64
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 68
    .line 69
    iget-object p2, p0, Lcom/qingying/PlayerActivity;->hideBrightnessPanel:Ljava/lang/Runnable;

    .line 70
    .line 71
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method private updateFavoriteIcon()V
    .locals 3

    .line 1
    iget-wide v0, p0, Lcom/qingying/PlayerActivity;->currentId:J

    .line 2
    .line 3
    invoke-static {p0, v0, v1}, Lcom/qingying/FavoritesStore;->isFavorite(Landroid/content/Context;J)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->favBtn:Landroid/widget/TextView;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v2, "\u2605"

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v2, "\u2606"

    .line 15
    .line 16
    :goto_0
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->favBtn:Landroid/widget/TextView;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    const/16 v0, -0x36b3

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 v0, -0x1

    .line 27
    :goto_1
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private updateNavButtons()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->prevBtn:Landroid/widget/TextView;

    .line 2
    .line 3
    iget v1, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 4
    .line 5
    const v2, 0x3e99999a    # 0.3f

    .line 6
    .line 7
    .line 8
    const/high16 v3, 0x3f800000    # 1.0f

    .line 9
    .line 10
    if-lez v1, :cond_0

    .line 11
    .line 12
    move v1, v3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v2

    .line 15
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->nextBtn:Landroid/widget/TextView;

    .line 19
    .line 20
    iget v1, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 21
    .line 22
    iget-object v4, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    const/4 v5, 0x1

    .line 29
    sub-int/2addr v4, v5

    .line 30
    if-ge v1, v4, :cond_1

    .line 31
    .line 32
    move v2, v3

    .line 33
    :cond_1
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->playlistTitle:Landroid/widget/TextView;

    .line 37
    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v2, "\u64ad\u653e\u5217\u8868 "

    .line 41
    .line 42
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget v2, p0, Lcom/qingying/PlayerActivity;->index:I

    .line 46
    .line 47
    add-int/2addr v2, v5

    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v2, "/"

    .line 52
    .line 53
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v2, p0, Lcom/qingying/PlayerActivity;->playlist:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method private updatePlayIcon()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->playView:Landroid/widget/TextView;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const-string v0, "\u275a\u275a"

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const-string v0, "\u25b6"

    .line 22
    .line 23
    :goto_1
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private updateScrub(Landroid/view/View;F)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getDuration()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-static {v1, p1}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    int-to-long v0, v0

    .line 24
    const-wide/16 v2, 0x5

    .line 25
    .line 26
    div-long v2, v0, v2

    .line 27
    .line 28
    const-wide/32 v4, 0x1d4c0

    .line 29
    .line 30
    .line 31
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    const-wide/16 v4, 0x3e8

    .line 36
    .line 37
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 38
    .line 39
    .line 40
    move-result-wide v2

    .line 41
    int-to-float p1, p1

    .line 42
    div-float/2addr p2, p1

    .line 43
    long-to-float p1, v2

    .line 44
    mul-float/2addr p2, p1

    .line 45
    float-to-long p1, p2

    .line 46
    iget v2, p0, Lcom/qingying/PlayerActivity;->scrubStartMs:I

    .line 47
    .line 48
    int-to-long v2, v2

    .line 49
    add-long/2addr v2, p1

    .line 50
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide v2

    .line 54
    const-wide/16 v4, 0x0

    .line 55
    .line 56
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 57
    .line 58
    .line 59
    move-result-wide v2

    .line 60
    long-to-int v2, v2

    .line 61
    iput v2, p0, Lcom/qingying/PlayerActivity;->scrubTargetMs:I

    .line 62
    .line 63
    iget-object v3, p0, Lcom/qingying/PlayerActivity;->seekBar:Landroid/widget/SeekBar;

    .line 64
    .line 65
    invoke-virtual {v3, v2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 66
    .line 67
    .line 68
    cmp-long v2, p1, v4

    .line 69
    .line 70
    if-ltz v2, :cond_1

    .line 71
    .line 72
    const-string v2, "\u25b6 +"

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    const-string v2, "\u25c0 \u2212"

    .line 76
    .line 77
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    long-to-int p1, p1

    .line 86
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    int-to-long p1, p1

    .line 91
    invoke-static {p1, p2}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p1, "\n"

    .line 99
    .line 100
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    iget p1, p0, Lcom/qingying/PlayerActivity;->scrubTargetMs:I

    .line 104
    .line 105
    int-to-long p1, p1

    .line 106
    invoke-static {p1, p2}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string p1, " / "

    .line 114
    .line 115
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-static {v0, v1}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-direct {p0, p1, v4, v5}, Lcom/qingying/PlayerActivity;->showBadge(Ljava/lang/String;J)V

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method private updateVolume(Landroid/view/View;F)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/qingying/PlayerActivity;->volumeMax:I

    .line 2
    .line 3
    if-gtz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    neg-float p2, p2

    .line 16
    int-to-float p1, p1

    .line 17
    const v0, 0x3f4ccccd    # 0.8f

    .line 18
    .line 19
    .line 20
    mul-float/2addr p1, v0

    .line 21
    div-float/2addr p2, p1

    .line 22
    iget p1, p0, Lcom/qingying/PlayerActivity;->volumeMax:I

    .line 23
    .line 24
    int-to-float p1, p1

    .line 25
    mul-float/2addr p2, p1

    .line 26
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iget p2, p0, Lcom/qingying/PlayerActivity;->volumeMax:I

    .line 31
    .line 32
    iget v0, p0, Lcom/qingying/PlayerActivity;->volumeStart:I

    .line 33
    .line 34
    add-int/2addr v0, p1

    .line 35
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const/4 p2, 0x0

    .line 40
    invoke-static {p2, p1}, Ljava/lang/Math;->max(II)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->audioManager:Landroid/media/AudioManager;

    .line 45
    .line 46
    const/4 v1, 0x3

    .line 47
    invoke-virtual {v0, v1, p1, p2}, Landroid/media/AudioManager;->setStreamVolume(III)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->audioManager:Landroid/media/AudioManager;

    .line 51
    .line 52
    invoke-virtual {p1, v1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->volumeProgress:Landroid/widget/ProgressBar;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->volumePanel:Landroid/view/View;

    .line 62
    .line 63
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 67
    .line 68
    iget-object p2, p0, Lcom/qingying/PlayerActivity;->hideVolumePanel:Ljava/lang/Runnable;

    .line 69
    .line 70
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public static synthetic v(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->lambda$onCreate$22()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Lcom/qingying/PlayerActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$onCreate$8(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->lambda$new$2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y(Lcom/qingying/PlayerActivity;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/qingying/PlayerActivity;->lambda$onCreate$21(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z(Lcom/qingying/PlayerActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->lambda$handleTap$32(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/16 v0, 0x80

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    .line 11
    .line 12
    .line 13
    sget p1, Lcom/qingying/R$layout;->activity_player:I

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setContentView(I)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setVolumeControlStream(I)V

    .line 20
    .line 21
    .line 22
    const-string p1, "audio"

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Landroid/media/AudioManager;

    .line 29
    .line 30
    iput-object p1, p0, Lcom/qingying/PlayerActivity;->audioManager:Landroid/media/AudioManager;

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->hideSystemBars()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-string v0, "id"

    .line 40
    .line 41
    const-wide/16 v1, -0x1

    .line 42
    .line 43
    invoke-virtual {p1, v0, v1, v2}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    iput-wide v0, p0, Lcom/qingying/PlayerActivity;->currentId:J

    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v0, "bucketId"

    .line 54
    .line 55
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/qingying/PlayerActivity;->bucketId:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const-string v0, "name"

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v1, "startMs"

    .line 76
    .line 77
    const-wide/16 v2, 0x0

    .line 78
    .line 79
    invoke-virtual {v0, v1, v2, v3}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 80
    .line 81
    .line 82
    move-result-wide v0

    .line 83
    long-to-int v0, v0

    .line 84
    iput v0, p0, Lcom/qingying/PlayerActivity;->lastPosition:I

    .line 85
    .line 86
    if-gtz v0, :cond_0

    .line 87
    .line 88
    iget-wide v0, p0, Lcom/qingying/PlayerActivity;->currentId:J

    .line 89
    .line 90
    cmp-long v2, v0, v2

    .line 91
    .line 92
    if-ltz v2, :cond_0

    .line 93
    .line 94
    invoke-static {p0, v0, v1}, Lcom/qingying/PlayHistoryStore;->position(Landroid/content/Context;J)J

    .line 95
    .line 96
    .line 97
    move-result-wide v0

    .line 98
    long-to-int v0, v0

    .line 99
    iput v0, p0, Lcom/qingying/PlayerActivity;->lastPosition:I

    .line 100
    .line 101
    :cond_0
    sget-object v0, Landroid/provider/MediaStore$Video$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 102
    .line 103
    iget-wide v1, p0, Lcom/qingying/PlayerActivity;->currentId:J

    .line 104
    .line 105
    invoke-static {v0, v1, v2}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->videoUri:Landroid/net/Uri;

    .line 110
    .line 111
    const-string v0, "qingying_prefs"

    .line 112
    .line 113
    invoke-static {p0, v0}, Lcom/qingying/Space;->of(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const/4 v1, 0x0

    .line 118
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->prefs:Landroid/content/SharedPreferences;

    .line 123
    .line 124
    const-string v2, "speed"

    .line 125
    .line 126
    const/high16 v3, 0x3f800000    # 1.0f

    .line 127
    .line 128
    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    iput v0, p0, Lcom/qingying/PlayerActivity;->speed:F

    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    move-result v4

    if-nez v4, :speed_member_ok

    const/high16 v4, 0x3f800000    # 1.0f

    iput v4, p0, Lcom/qingying/PlayerActivity;->speed:F

    :speed_member_ok
    .line 133
    .line 134
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->prefs:Landroid/content/SharedPreferences;

    .line 135
    .line 136
    const-string v2, "speedLocked"

    .line 137
    .line 138
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    iput-boolean v0, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z

    .line 143
    .line 144
    sget v0, Lcom/qingying/R$id;->surface:I

    .line 145
    .line 146
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Landroid/view/SurfaceView;

    .line 151
    .line 152
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->surface:Landroid/view/SurfaceView;

    .line 153
    .line 154
    sget v0, Lcom/qingying/R$id;->controls:I

    .line 155
    .line 156
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->controls:Landroid/view/View;

    .line 161
    .line 162
    sget v0, Lcom/qingying/R$id;->badge:I

    .line 163
    .line 164
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->badge:Landroid/view/View;

    .line 169
    .line 170
    sget v0, Lcom/qingying/R$id;->volumePanel:I

    .line 171
    .line 172
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->volumePanel:Landroid/view/View;

    .line 177
    .line 178
    sget v0, Lcom/qingying/R$id;->volumeProgress:I

    .line 179
    .line 180
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Landroid/widget/ProgressBar;

    .line 185
    .line 186
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->volumeProgress:Landroid/widget/ProgressBar;

    .line 187
    .line 188
    sget v0, Lcom/qingying/R$id;->brightnessPanel:I

    .line 189
    .line 190
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->brightnessPanel:Landroid/view/View;

    .line 195
    .line 196
    sget v0, Lcom/qingying/R$id;->brightnessProgress:I

    .line 197
    .line 198
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    check-cast v0, Landroid/widget/ProgressBar;

    .line 203
    .line 204
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->brightnessProgress:Landroid/widget/ProgressBar;

    .line 205
    .line 206
    sget v0, Lcom/qingying/R$id;->title:I

    .line 207
    .line 208
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    check-cast v0, Landroid/widget/TextView;

    .line 213
    .line 214
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->titleView:Landroid/widget/TextView;

    .line 215
    .line 216
    sget v0, Lcom/qingying/R$id;->time:I

    .line 217
    .line 218
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, Landroid/widget/TextView;

    .line 223
    .line 224
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->timeView:Landroid/widget/TextView;

    .line 225
    .line 226
    sget v0, Lcom/qingying/R$id;->playBtn:I

    .line 227
    .line 228
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    check-cast v0, Landroid/widget/TextView;

    .line 233
    .line 234
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->playView:Landroid/widget/TextView;

    .line 235
    .line 236
    sget v0, Lcom/qingying/R$id;->speedBtn:I

    .line 237
    .line 238
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    check-cast v0, Landroid/widget/TextView;

    .line 243
    .line 244
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->speedView:Landroid/widget/TextView;

    .line 245
    .line 246
    sget v0, Lcom/qingying/R$id;->hint:I

    .line 247
    .line 248
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    check-cast v0, Landroid/widget/TextView;

    .line 253
    .line 254
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->hint:Landroid/widget/TextView;

    .line 255
    .line 256
    sget v0, Lcom/qingying/R$id;->favBtn:I

    .line 257
    .line 258
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    check-cast v0, Landroid/widget/TextView;

    .line 263
    .line 264
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->favBtn:Landroid/widget/TextView;

    .line 265
    .line 266
    sget v0, Lcom/qingying/R$id;->lockBtn:I

    .line 267
    .line 268
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    check-cast v0, Landroid/widget/ImageView;

    .line 273
    .line 274
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->lockBtn:Landroid/widget/ImageView;

    .line 275
    .line 276
    sget v0, Lcom/qingying/R$id;->prevBtn:I

    .line 277
    .line 278
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    check-cast v0, Landroid/widget/TextView;

    .line 283
    .line 284
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->prevBtn:Landroid/widget/TextView;

    .line 285
    .line 286
    sget v0, Lcom/qingying/R$id;->nextBtn:I

    .line 287
    .line 288
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    check-cast v0, Landroid/widget/TextView;

    .line 293
    .line 294
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->nextBtn:Landroid/widget/TextView;

    .line 295
    .line 296
    sget v0, Lcom/qingying/R$id;->seekBar:I

    .line 297
    .line 298
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    check-cast v0, Landroid/widget/SeekBar;

    .line 303
    .line 304
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->seekBar:Landroid/widget/SeekBar;

    .line 305
    .line 306
    sget v0, Lcom/qingying/R$id;->playlistPanel:I

    .line 307
    .line 308
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->playlistPanel:Landroid/view/View;

    .line 313
    .line 314
    sget v0, Lcom/qingying/R$id;->playlistTitle:I

    .line 315
    .line 316
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    check-cast v0, Landroid/widget/TextView;

    .line 321
    .line 322
    iput-object v0, p0, Lcom/qingying/PlayerActivity;->playlistTitle:Landroid/widget/TextView;

    .line 323
    .line 324
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->titleView:Landroid/widget/TextView;

    .line 325
    .line 326
    if-eqz p1, :cond_1

    .line 327
    .line 328
    move-object v1, p1

    .line 329
    goto :goto_0

    .line 330
    :cond_1
    const-string v1, "\u89c6\u9891"

    .line 331
    .line 332
    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 333
    .line 334
    .line 335
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->setupSpeedLockIcon()V

    .line 336
    .line 337
    .line 338
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->refreshSpeedView()V

    .line 339
    .line 340
    .line 341
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->surface:Landroid/view/SurfaceView;

    .line 342
    .line 343
    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    invoke-interface {v0, p0}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 348
    .line 349
    .line 350
    sget v0, Lcom/qingying/R$id;->root:I

    .line 351
    .line 352
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    new-instance v1, Lcom/qingying/c0;

    .line 357
    .line 358
    invoke-direct {v1, p0}, Lcom/qingying/c0;-><init>(Lcom/qingying/PlayerActivity;)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {v0, v1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 362
    .line 363
    .line 364
    sget v0, Lcom/qingying/R$id;->gesture:I

    .line 365
    .line 366
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    new-instance v1, Lcom/qingying/e0;

    .line 371
    .line 372
    invoke-direct {v1, p0}, Lcom/qingying/e0;-><init>(Lcom/qingying/PlayerActivity;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 376
    .line 377
    .line 378
    sget v0, Lcom/qingying/R$id;->back:I

    .line 379
    .line 380
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    new-instance v1, Lcom/qingying/d0;

    .line 385
    .line 386
    const/4 v2, 0x6

    .line 387
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 391
    .line 392
    .line 393
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->playView:Landroid/widget/TextView;

    .line 394
    .line 395
    new-instance v1, Lcom/qingying/d0;

    .line 396
    .line 397
    const/4 v2, 0x7

    .line 398
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 402
    .line 403
    .line 404
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->speedView:Landroid/widget/TextView;

    .line 405
    .line 406
    new-instance v1, Lcom/qingying/d0;

    .line 407
    .line 408
    const/16 v2, 0x8

    .line 409
    .line 410
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 414
    .line 415
    .line 416
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->speedView:Landroid/widget/TextView;

    .line 417
    .line 418
    new-instance v1, Lcom/qingying/f0;

    .line 419
    .line 420
    invoke-direct {v1, p0}, Lcom/qingying/f0;-><init>(Lcom/qingying/PlayerActivity;)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 424
    .line 425
    .line 426
    sget v0, Lcom/qingying/R$id;->back10:I

    .line 427
    .line 428
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    new-instance v1, Lcom/qingying/d0;

    .line 433
    .line 434
    const/16 v2, 0x9

    .line 435
    .line 436
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 440
    .line 441
    .line 442
    sget v0, Lcom/qingying/R$id;->forward10:I

    .line 443
    .line 444
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    new-instance v1, Lcom/qingying/d0;

    .line 449
    .line 450
    const/16 v2, 0xa

    .line 451
    .line 452
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 456
    .line 457
    .line 458
    sget v0, Lcom/qingying/R$id;->framePrev:I

    .line 459
    .line 460
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    new-instance v1, Lcom/qingying/d0;

    .line 465
    .line 466
    const/16 v2, 0xb

    .line 467
    .line 468
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 472
    .line 473
    .line 474
    sget v0, Lcom/qingying/R$id;->frameNext:I

    .line 475
    .line 476
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    new-instance v1, Lcom/qingying/d0;

    .line 481
    .line 482
    const/16 v2, 0xc

    .line 483
    .line 484
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 488
    .line 489
    .line 490
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->prevBtn:Landroid/widget/TextView;

    .line 491
    .line 492
    new-instance v1, Lcom/qingying/d0;

    .line 493
    .line 494
    const/4 v2, 0x0

    .line 495
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 496
    .line 497
    .line 498
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 499
    .line 500
    .line 501
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->nextBtn:Landroid/widget/TextView;

    .line 502
    .line 503
    new-instance v1, Lcom/qingying/d0;

    .line 504
    .line 505
    const/4 v2, 0x1

    .line 506
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 510
    .line 511
    .line 512
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->favBtn:Landroid/widget/TextView;

    .line 513
    .line 514
    new-instance v1, Lcom/qingying/d0;

    .line 515
    .line 516
    const/4 v2, 0x2

    .line 517
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 521
    .line 522
    .line 523
    sget v0, Lcom/qingying/R$id;->captureBtn:I

    .line 524
    .line 525
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 526
    .line 527
    .line 528
    move-result-object v0

    .line 529
    new-instance v1, Lcom/qingying/d0;

    .line 530
    .line 531
    const/4 v2, 0x3

    .line 532
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 533
    .line 534
    .line 535
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 536
    .line 537
    .line 538
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->lockBtn:Landroid/widget/ImageView;

    .line 539
    .line 540
    new-instance v1, Lcom/qingying/d0;

    .line 541
    .line 542
    const/4 v2, 0x4

    .line 543
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 544
    .line 545
    .line 546
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 547
    .line 548
    .line 549
    sget v0, Lcom/qingying/R$id;->playlistClose:I

    .line 550
    .line 551
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    new-instance v1, Lcom/qingying/d0;

    .line 556
    .line 557
    const/4 v2, 0x5

    .line 558
    invoke-direct {v1, p0, v2}, Lcom/qingying/d0;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 559
    .line 560
    .line 561
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 562
    .line 563
    .line 564
    sget v0, Lcom/qingying/R$id;->playlist:I

    .line 565
    .line 566
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 567
    .line 568
    .line 569
    move-result-object v0

    .line 570
    check-cast v0, Landroid/widget/ListView;

    .line 571
    .line 572
    new-instance v1, Lcom/qingying/PlayerActivity$PlaylistAdapter;

    .line 573
    .line 574
    const/4 v2, 0x0

    .line 575
    invoke-direct {v1, p0, v2}, Lcom/qingying/PlayerActivity$PlaylistAdapter;-><init>(Lcom/qingying/PlayerActivity;Lcom/qingying/PlayerActivity$1;)V

    .line 576
    .line 577
    .line 578
    iput-object v1, p0, Lcom/qingying/PlayerActivity;->playlistAdapter:Lcom/qingying/PlayerActivity$PlaylistAdapter;

    .line 579
    .line 580
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 581
    .line 582
    .line 583
    new-instance v1, Lcom/qingying/l;

    .line 584
    .line 585
    const/4 v2, 0x1

    .line 586
    invoke-direct {v1, p0, v2}, Lcom/qingying/l;-><init>(Landroid/app/Activity;I)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 590
    .line 591
    .line 592
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->seekBar:Landroid/widget/SeekBar;

    .line 593
    .line 594
    new-instance v1, Lcom/qingying/PlayerActivity$3;

    .line 595
    .line 596
    invoke-direct {v1, p0}, Lcom/qingying/PlayerActivity$3;-><init>(Lcom/qingying/PlayerActivity;)V

    .line 597
    .line 598
    .line 599
    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 600
    .line 601
    .line 602
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->updateFavoriteIcon()V

    .line 603
    .line 604
    .line 605
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->loadPlaylist(Ljava/lang/String;)V

    .line 606
    .line 607
    .line 608
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 609
    .line 610
    new-instance v0, Lcom/qingying/w;

    .line 611
    .line 612
    const/4 v1, 0x7

    .line 613
    invoke-direct {v0, p0, v1}, Lcom/qingying/w;-><init>(Lcom/qingying/PlayerActivity;I)V

    .line 614
    .line 615
    .line 616
    const-wide/16 v1, 0x1388

    .line 617
    .line 618
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 619
    .line 620
    .line 621
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 622
    .line 623
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->hideControls:Ljava/lang/Runnable;

    .line 624
    .line 625
    const-wide/16 v1, 0xfa0

    .line 626
    .line 627
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 628
    .line 629
    .line 630
    return-void
.end method

.method public onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->recordHistory()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->releasePlayer()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->executor:Ljava/util/concurrent/ExecutorService;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onPause()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iput v0, p0, Lcom/qingying/PlayerActivity;->lastPosition:I

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/qingying/PlayerActivity;->recordHistory()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->isPlaying()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->pause()V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->ui:Landroid/os/Handler;

    .line 35
    .line 36
    iget-object v1, p0, Lcom/qingying/PlayerActivity;->hideControls:Ljava/lang/Runnable;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->surface:Landroid/view/SurfaceView;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->surface:Landroid/view/SurfaceView;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-direct {p0, v0}, Lcom/qingying/PlayerActivity;->initPlayer(Landroid/view/SurfaceHolder;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-boolean p3, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    :try_start_0
    invoke-virtual {p2, p1}, Landroid/media/MediaPlayer;->setDisplay(Landroid/view/SurfaceHolder;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    :catch_0
    :cond_0
    return-void
.end method

.method public surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity;->initPlayer(Landroid/view/SurfaceHolder;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-boolean v1, p0, Lcom/qingying/PlayerActivity;->prepared:Z

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    :try_start_0
    invoke-virtual {v0, p1}, Landroid/media/MediaPlayer;->setDisplay(Landroid/view/SurfaceHolder;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    :catch_0
    :cond_1
    return-void
.end method

.method public surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    :try_start_0
    invoke-virtual {p1, v0}, Landroid/media/MediaPlayer;->setDisplay(Landroid/view/SurfaceHolder;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    :catch_0
    :cond_0
    return-void
.end method
