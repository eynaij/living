.class public Lcom/qingying/MainActivity;
.super Landroid/app/Activity;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qingying/MainActivity$FolderAdapter;,
        Lcom/qingying/MainActivity$LiftedShadow;
    }
.end annotation


# static fields
.field private static final REQ_PERM:I = 0x64


# instance fields
.field private adapter:Lcom/qingying/MainActivity$FolderAdapter;

.field private dragFrom:I

.field private dragMoved:Z

.field private dragRowHeight:I

.field private dragging:Z

.field private dropPos:I

.field private empty:Landroid/widget/LinearLayout;

.field private emptyText:Landroid/widget/TextView;

.field private final executor:Ljava/util/concurrent/ExecutorService;

.field private folderCount:Landroid/widget/TextView;

.field private final folders:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/qingying/Folder;",
            ">;"
        }
    .end annotation
.end field

.field private grantBtn:Landroid/widget/TextView;

.field private hoverBg:Landroid/graphics/drawable/GradientDrawable;

.field private hoverInto:I

.field private list:Landroid/widget/ListView;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 10
    .line 11
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/qingying/MainActivity;->executor:Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-boolean v0, p0, Lcom/qingying/MainActivity;->dragging:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Lcom/qingying/MainActivity;->dragMoved:Z

    .line 21
    .line 22
    const/4 v1, -0x1

    .line 23
    iput v1, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 24
    .line 25
    iput v1, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 26
    .line 27
    iput v0, p0, Lcom/qingying/MainActivity;->dragRowHeight:I

    .line 28
    .line 29
    iput v1, p0, Lcom/qingying/MainActivity;->hoverInto:I

    .line 30
    .line 31
    return-void
.end method

.method public static synthetic a(Lcom/qingying/MainActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->lambda$finishDrag$10(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/qingying/MainActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/qingying/MainActivity;Lcom/qingying/Folder;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->isFixed(Lcom/qingying/Folder;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$300(Lcom/qingying/MainActivity;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/qingying/MainActivity;->dragging:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$400(Lcom/qingying/MainActivity;I)F
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->targetOffset(I)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$500(Lcom/qingying/MainActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$600(Lcom/qingying/MainActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/qingying/MainActivity;->hoverInto:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$700(Lcom/qingying/MainActivity;Lcom/qingying/Folder;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->showFolderMenu(Lcom/qingying/Folder;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private animateVisibleRows()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_1

    .line 15
    .line 16
    iget-object v3, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 17
    .line 18
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    add-int v4, v0, v2

    .line 23
    .line 24
    invoke-direct {p0, v4}, Lcom/qingying/MainActivity;->targetOffset(I)F

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    sub-float/2addr v5, v4

    .line 33
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    const/high16 v6, 0x3f000000    # 0.5f

    .line 38
    .line 39
    cmpg-float v5, v5, v6

    .line 40
    .line 41
    if-gez v5, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-virtual {v3}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v3, v4}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    const-wide/16 v4, 0x96

    .line 53
    .line 54
    invoke-virtual {v3, v4, v5}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    new-instance v4, Landroid/view/animation/DecelerateInterpolator;

    .line 59
    .line 60
    invoke-direct {v4}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v4}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v3}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 68
    .line 69
    .line 70
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    return-void
.end method

.method public static synthetic b(Lcom/qingying/MainActivity;Landroid/view/View;Landroid/view/DragEvent;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity;->lambda$onCreate$5(Landroid/view/View;Landroid/view/DragEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Lcom/qingying/MainActivity;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity;->lambda$showAccountPanel$6(Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private clampSlot(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 8
    .line 9
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/4 v0, 0x2

    .line 14
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method private confirmDeleteCustomFolder(Lcom/qingying/Folder;)V
    .locals 4

    .line 1
    iget-object v0, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/qingying/CustomFolders;->idOf(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroid/app/AlertDialog$Builder;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "\u5220\u9664\u6587\u4ef6\u5939"

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v3, "\u786e\u5b9a\u5220\u9664\u81ea\u5efa\u6587\u4ef6\u5939\u300c"

    .line 21
    .line 22
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object v3, p1, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v3, "\u300d\u5417\uff1f\u4e0d\u4f1a\u5220\u9664\u624b\u673a\u91cc\u7684\u89c6\u9891\u3002"

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    new-instance v2, Lcom/qingying/d;

    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-direct {v2, p0, v0, p1, v3}, Lcom/qingying/d;-><init>(Landroid/app/Activity;Ljava/io/Serializable;Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    const-string p1, "\u5220\u9664"

    .line 50
    .line 51
    invoke-virtual {v1, p1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const-string v0, "\u53d6\u6d88"

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method private confirmLogout()V
    .locals 3

    .line 1
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "\u9000\u51fa\u767b\u5f55"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "\u9000\u51fa\u540e\u672c\u8d26\u53f7\u7684\u8bb0\u5f55\u4ecd\u4fdd\u7559\u5728\u672c\u673a\uff0c\u4e0b\u6b21\u7528\u540c\u4e00\u90ae\u7bb1\u767b\u5f55\u5373\u53ef\u6062\u590d\u3002"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    new-instance v1, Lcom/qingying/g;

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    invoke-direct {v1, p0, v2}, Lcom/qingying/g;-><init>(Lcom/qingying/MainActivity;I)V

    .line 22
    .line 23
    .line 24
    const-string v2, "\u9000\u51fa"

    .line 25
    .line 26
    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "\u53d6\u6d88"

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static synthetic d(Lcom/qingying/MainActivity;Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity;->lambda$resetHoverScale$9(Landroid/view/View;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private dp(I)I
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 11
    .line 12
    mul-float/2addr p1, v0

    .line 13
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public static synthetic e(Lcom/qingying/MainActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/MainActivity;->lambda$loadFolders$13()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/qingying/MainActivity;->lambda$loadFolders$11(Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private finishDrag()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/qingying/MainActivity;->dragging:Z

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
    iput-boolean v0, p0, Lcom/qingying/MainActivity;->dragging:Z

    .line 8
    .line 9
    iget v1, p0, Lcom/qingying/MainActivity;->hoverInto:I

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/qingying/MainActivity;->resetHoverScale()V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    const/4 v3, -0x1

    .line 16
    if-lt v1, v2, :cond_5

    .line 17
    .line 18
    iget-object v4, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-ge v1, v4, :cond_5

    .line 25
    .line 26
    iget v4, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 27
    .line 28
    if-eq v1, v4, :cond_5

    .line 29
    .line 30
    if-lt v4, v2, :cond_5

    .line 31
    .line 32
    iget-object v5, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-ge v4, v5, :cond_5

    .line 39
    .line 40
    iget-object v2, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 41
    .line 42
    iget v4, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 43
    .line 44
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Lcom/qingying/Folder;

    .line 49
    .line 50
    iget-object v4, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Lcom/qingying/Folder;

    .line 57
    .line 58
    iget-object v4, v1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v5, v2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p0, v4, v5}, Lcom/qingying/FolderParents;->wouldCycle(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_1

    .line 67
    .line 68
    const-string v1, "\u4e0d\u80fd\u628a\u6587\u4ef6\u5939\u79fb\u5165\u5b83\u81ea\u5df1\u6216\u5b83\u7684\u5b50\u6587\u4ef6\u5939"

    .line 69
    .line 70
    invoke-static {p0, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 75
    .line 76
    .line 77
    iput v3, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 78
    .line 79
    iput v3, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 80
    .line 81
    iput v0, p0, Lcom/qingying/MainActivity;->dragRowHeight:I

    .line 82
    .line 83
    iput-boolean v0, p0, Lcom/qingying/MainActivity;->dragMoved:Z

    .line 84
    .line 85
    iget-object v0, p0, Lcom/qingying/MainActivity;->adapter:Lcom/qingying/MainActivity$FolderAdapter;

    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 88
    .line 89
    .line 90
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_1
    iget-object v4, v2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 95
    .line 96
    iget-object v5, v1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {p0, v4, v5}, Lcom/qingying/FolderParents;->set(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iget-object v4, v2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 102
    .line 103
    invoke-static {p0, v4}, Lcom/qingying/FolderOrder;->remove(Landroid/content/Context;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object v4, v2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 107
    .line 108
    invoke-static {p0, v4}, Lcom/qingying/PinnedFolders;->isPinned(Landroid/content/Context;Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    if-eqz v4, :cond_2

    .line 113
    .line 114
    iget-object v4, v2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 115
    .line 116
    invoke-static {p0, v4}, Lcom/qingying/PinnedFolders;->toggle(Landroid/content/Context;Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    :cond_2
    iget-object v4, v1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {p0, v4}, Lcom/qingying/FolderNames;->get(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    if-eqz v5, :cond_3

    .line 130
    .line 131
    iget-object v4, v1, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 132
    .line 133
    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    const-string v5, "\u5df2\u628a\u300c"

    .line 136
    .line 137
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget-object v2, v2, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v2, "\u300d\u79fb\u5165\u300c"

    .line 146
    .line 147
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v2, "\u300d"

    .line 154
    .line 155
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-static {p0, v1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 167
    .line 168
    .line 169
    iget v1, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 170
    .line 171
    invoke-direct {p0, v1}, Lcom/qingying/MainActivity;->rowAt(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    if-eqz v1, :cond_4

    .line 176
    .line 177
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 178
    .line 179
    .line 180
    const/high16 v2, 0x3f800000    # 1.0f

    .line 181
    .line 182
    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    const/4 v2, 0x0

    .line 190
    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    const/16 v2, 0x1e

    .line 195
    .line 196
    invoke-direct {p0, v2}, Lcom/qingying/MainActivity;->dp(I)I

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    int-to-float v2, v2

    .line 201
    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->translationX(F)Landroid/view/ViewPropertyAnimator;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    const v2, 0x3f70a3d7    # 0.94f

    .line 206
    .line 207
    .line 208
    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    const-wide/16 v4, 0xaa

    .line 217
    .line 218
    invoke-virtual {v1, v4, v5}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    new-instance v2, Landroid/view/animation/DecelerateInterpolator;

    .line 223
    .line 224
    invoke-direct {v2}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v1, v2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 232
    .line 233
    .line 234
    :cond_4
    iput v3, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 235
    .line 236
    iput v3, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 237
    .line 238
    iput v0, p0, Lcom/qingying/MainActivity;->dragRowHeight:I

    .line 239
    .line 240
    iput-boolean v0, p0, Lcom/qingying/MainActivity;->dragMoved:Z

    .line 241
    .line 242
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 243
    .line 244
    new-instance v1, Lcom/qingying/c;

    .line 245
    .line 246
    const/4 v2, 0x1

    .line 247
    invoke-direct {v1, p0, v2}, Lcom/qingying/c;-><init>(Lcom/qingying/MainActivity;I)V

    .line 248
    .line 249
    .line 250
    const-wide/16 v2, 0xa0

    .line 251
    .line 252
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :cond_5
    iget v1, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 257
    .line 258
    if-lt v1, v2, :cond_6

    .line 259
    .line 260
    iget-object v4, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 261
    .line 262
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    if-lt v1, v4, :cond_7

    .line 267
    .line 268
    :cond_6
    iget v1, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 269
    .line 270
    :cond_7
    iget v4, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 271
    .line 272
    if-eq v1, v4, :cond_8

    .line 273
    .line 274
    if-lt v4, v2, :cond_8

    .line 275
    .line 276
    iget-object v2, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 277
    .line 278
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    if-ge v4, v2, :cond_8

    .line 283
    .line 284
    iget-object v2, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 285
    .line 286
    iget v4, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 287
    .line 288
    invoke-interface {v2, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    check-cast v2, Lcom/qingying/Folder;

    .line 293
    .line 294
    iget-object v4, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 295
    .line 296
    invoke-interface {v4, v1, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    const/4 v2, 0x1

    .line 300
    iput-boolean v2, p0, Lcom/qingying/MainActivity;->dragMoved:Z

    .line 301
    .line 302
    :cond_8
    iget-boolean v2, p0, Lcom/qingying/MainActivity;->dragMoved:Z

    .line 303
    .line 304
    iput v3, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 305
    .line 306
    iput v3, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 307
    .line 308
    iput v0, p0, Lcom/qingying/MainActivity;->dragRowHeight:I

    .line 309
    .line 310
    iput-boolean v0, p0, Lcom/qingying/MainActivity;->dragMoved:Z

    .line 311
    .line 312
    iget-object v0, p0, Lcom/qingying/MainActivity;->adapter:Lcom/qingying/MainActivity$FolderAdapter;

    .line 313
    .line 314
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 315
    .line 316
    .line 317
    if-eqz v2, :cond_9

    .line 318
    .line 319
    invoke-direct {p0}, Lcom/qingying/MainActivity;->saveFolderOrder()V

    .line 320
    .line 321
    .line 322
    :cond_9
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 323
    .line 324
    new-instance v2, Lcom/qingying/h;

    .line 325
    .line 326
    invoke-direct {v2, p0, v1}, Lcom/qingying/h;-><init>(Lcom/qingying/MainActivity;I)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 330
    .line 331
    .line 332
    return-void
.end method

.method public static synthetic g(Lcom/qingying/MainActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(Lcom/qingying/MainActivity;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity;->lambda$confirmLogout$7(Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private handleDragLocation(II)V
    .locals 2

    .line 1
    const/16 p1, 0x50

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->dp(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/16 v0, 0xe

    .line 8
    .line 9
    if-ge p2, p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 12
    .line 13
    invoke-direct {p0, v0}, Lcom/qingying/MainActivity;->dp(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    neg-int v0, v0

    .line 18
    invoke-virtual {p1, v0}, Landroid/widget/AbsListView;->scrollListBy(I)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v1, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    sub-int/2addr v1, p1

    .line 29
    if-le p2, v1, :cond_1

    .line 30
    .line 31
    iget-object p1, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 32
    .line 33
    invoke-direct {p0, v0}, Lcom/qingying/MainActivity;->dp(I)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p1, v0}, Landroid/widget/AbsListView;->scrollListBy(I)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    invoke-direct {p0, p2}, Lcom/qingying/MainActivity;->insertTargetAt(I)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iget v0, p0, Lcom/qingying/MainActivity;->hoverInto:I

    .line 45
    .line 46
    if-eq p1, v0, :cond_2

    .line 47
    .line 48
    invoke-direct {p0}, Lcom/qingying/MainActivity;->resetHoverScale()V

    .line 49
    .line 50
    .line 51
    iput p1, p0, Lcom/qingying/MainActivity;->hoverInto:I

    .line 52
    .line 53
    if-ltz p1, :cond_2

    .line 54
    .line 55
    iget p1, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 56
    .line 57
    iput p1, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 58
    .line 59
    invoke-direct {p0}, Lcom/qingying/MainActivity;->animateVisibleRows()V

    .line 60
    .line 61
    .line 62
    iget p1, p0, Lcom/qingying/MainActivity;->hoverInto:I

    .line 63
    .line 64
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->highlightHoverRow(I)V

    .line 65
    .line 66
    .line 67
    iget p1, p0, Lcom/qingying/MainActivity;->hoverInto:I

    .line 68
    .line 69
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->rowAt(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    const/4 v0, 0x4

    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 77
    .line 78
    .line 79
    :cond_2
    iget p1, p0, Lcom/qingying/MainActivity;->hoverInto:I

    .line 80
    .line 81
    if-ltz p1, :cond_3

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    invoke-direct {p0, p2}, Lcom/qingying/MainActivity;->targetSlotAt(I)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    iget p2, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 89
    .line 90
    if-eq p1, p2, :cond_5

    .line 91
    .line 92
    iput p1, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 93
    .line 94
    iget p2, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 95
    .line 96
    if-eq p1, p2, :cond_4

    .line 97
    .line 98
    const/4 p1, 0x1

    .line 99
    iput-boolean p1, p0, Lcom/qingying/MainActivity;->dragMoved:Z

    .line 100
    .line 101
    :cond_4
    invoke-direct {p0}, Lcom/qingying/MainActivity;->animateVisibleRows()V

    .line 102
    .line 103
    .line 104
    :cond_5
    :goto_1
    return-void
.end method

.method private hasPermission()Z
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-lt v0, v1, :cond_2

    .line 8
    .line 9
    const-string v1, "android.permission.READ_MEDIA_VIDEO"

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    return v3

    .line 18
    :cond_0
    const/16 v1, 0x22

    .line 19
    .line 20
    if-lt v0, v1, :cond_1

    .line 21
    .line 22
    const-string v0, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    return v3

    .line 31
    :cond_1
    return v2

    .line 32
    :cond_2
    const-string v0, "android.permission.READ_EXTERNAL_STORAGE"

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_3

    .line 39
    .line 40
    return v3

    .line 41
    :cond_3
    return v2
.end method

.method private highlightHoverRow(I)V
    .locals 5

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->rowAt(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget v0, Lcom/qingying/R$id;->card:I

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    :goto_0
    return-void

    .line 17
    :cond_1
    iget-object v1, p0, Lcom/qingying/MainActivity;->hoverBg:Landroid/graphics/drawable/GradientDrawable;

    .line 18
    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    .line 22
    .line 23
    invoke-direct {v1}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lcom/qingying/MainActivity;->hoverBg:Landroid/graphics/drawable/GradientDrawable;

    .line 27
    .line 28
    const/16 v2, 0x10

    .line 29
    .line 30
    invoke-direct {p0, v2}, Lcom/qingying/MainActivity;->dp(I)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    int-to-float v2, v2

    .line 35
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/qingying/MainActivity;->hoverBg:Landroid/graphics/drawable/GradientDrawable;

    .line 39
    .line 40
    const v2, 0x2614b8a6

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcom/qingying/MainActivity;->hoverBg:Landroid/graphics/drawable/GradientDrawable;

    .line 47
    .line 48
    const/4 v2, 0x2

    .line 49
    invoke-direct {p0, v2}, Lcom/qingying/MainActivity;->dp(I)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    const v3, -0xeb475a

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2, v3}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 61
    .line 62
    .line 63
    :cond_2
    iget-object v1, p0, Lcom/qingying/MainActivity;->hoverBg:Landroid/graphics/drawable/GradientDrawable;

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setAlpha(I)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/qingying/MainActivity;->hoverBg:Landroid/graphics/drawable/GradientDrawable;

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const v1, 0x3f828f5c    # 1.02f

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    const-wide/16 v3, 0x8c

    .line 90
    .line 91
    invoke-virtual {p1, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 96
    .line 97
    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 105
    .line 106
    .line 107
    const/16 p1, 0xff

    .line 108
    .line 109
    filled-new-array {v2, p1}, [I

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-static {p1}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const-wide/16 v1, 0x96

    .line 118
    .line 119
    invoke-virtual {p1, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 120
    .line 121
    .line 122
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 123
    .line 124
    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 128
    .line 129
    .line 130
    new-instance v1, Lcom/qingying/j;

    .line 131
    .line 132
    const/4 v2, 0x1

    .line 133
    invoke-direct {v1, p0, v0, v2}, Lcom/qingying/j;-><init>(Lcom/qingying/MainActivity;Landroid/view/View;I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 140
    .line 141
    .line 142
    return-void
.end method

.method public static synthetic i(Lcom/qingying/MainActivity;Ljava/util/ArrayList;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity;->lambda$loadFolders$12(Ljava/util/List;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private insertTargetAt(I)I
    .locals 9

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-object v2, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v2, :cond_3

    .line 23
    .line 24
    add-int v4, v0, v3

    .line 25
    .line 26
    iget v5, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 27
    .line 28
    if-eq v4, v5, :cond_2

    .line 29
    .line 30
    const/4 v5, 0x2

    .line 31
    if-ge v4, v5, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object v5, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 35
    .line 36
    invoke-virtual {v5, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    int-to-float v6, v6

    .line 45
    invoke-virtual {v5}, Landroid/view/View;->getTranslationY()F

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    add-float/2addr v7, v6

    .line 50
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    int-to-float v5, v5

    .line 55
    int-to-float v6, p1

    .line 56
    const v8, 0x3e99999a    # 0.3f

    .line 57
    .line 58
    .line 59
    mul-float/2addr v8, v5

    .line 60
    add-float/2addr v8, v7

    .line 61
    cmpl-float v8, v6, v8

    .line 62
    .line 63
    if-ltz v8, :cond_2

    .line 64
    .line 65
    const v8, 0x3f333333    # 0.7f

    .line 66
    .line 67
    .line 68
    mul-float/2addr v5, v8

    .line 69
    add-float/2addr v5, v7

    .line 70
    cmpg-float v5, v6, v5

    .line 71
    .line 72
    if-gtz v5, :cond_2

    .line 73
    .line 74
    return v4

    .line 75
    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    return v1
.end method

.method private isFixed(Lcom/qingying/Folder;)Z
    .locals 2

    .line 1
    const-string v0, "__favorites__"

    .line 2
    .line 3
    iget-object v1, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    const-string v0, "__history__"

    .line 12
    .line 13
    iget-object p1, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1

    .line 24
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 25
    return p1
.end method

.method public static synthetic j(Lcom/qingying/MainActivity;Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity;->lambda$highlightHoverRow$8(Landroid/view/View;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/qingying/MainActivity;Ljava/util/ArrayList;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qingying/MainActivity;->lambda$showFolderMenu$16(Ljava/util/List;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/qingying/MainActivity;Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qingying/MainActivity;->lambda$showRenameDialog$19(Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$confirmDeleteCustomFolder$17(Ljava/lang/String;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/qingying/CustomFolders;->delete(Landroid/content/Context;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    iget-object p1, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/qingying/FolderOrder;->remove(Landroid/content/Context;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/qingying/FolderParents;->deleteFolder(Landroid/content/Context;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 15
    .line 16
    const/4 p3, 0x0

    .line 17
    invoke-static {p0, p1, p3}, Lcom/qingying/FolderNames;->set(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance p1, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string p3, "\u5df2\u5220\u9664\u6587\u4ef6\u5939\u300c"

    .line 23
    .line 24
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p2, p2, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p2, "\u300d"

    .line 33
    .line 34
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 p2, 0x0

    .line 42
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 47
    .line 48
    .line 49
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private synthetic lambda$confirmLogout$7(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/MainActivity;->leaveAccount()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$finishDrag$10(I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->settleRow(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$highlightHoverRow$8(Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity;->hoverBg:Landroid/graphics/drawable/GradientDrawable;

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/GradientDrawable;->setAlpha(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private static synthetic lambda$loadFolders$11(Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method private synthetic lambda$loadFolders$12(Ljava/util/List;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/qingying/MainActivity;->adapter:Lcom/qingying/MainActivity$FolderAdapter;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-direct {p0}, Lcom/qingying/MainActivity;->hasPermission()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    const-string p1, "\u6ca1\u6709\u627e\u5230\u89c6\u9891"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string p1, "\u9700\u8981\u89c6\u9891\u8bbf\u95ee\u6743\u9650\u624d\u80fd\u8bfb\u53d6\u89c6\u9891"

    .line 34
    .line 35
    :goto_0
    invoke-direct {p0}, Lcom/qingying/MainActivity;->hasPermission()Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    xor-int/lit8 p2, p2, 0x1

    .line 40
    .line 41
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity;->showEmpty(Ljava/lang/String;Z)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    iget-object p1, p0, Lcom/qingying/MainActivity;->empty:Landroid/widget/LinearLayout;

    .line 46
    .line 47
    const/16 v0, 0x8

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/qingying/MainActivity;->folderCount:Landroid/widget/TextView;

    .line 53
    .line 54
    new-instance v0, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    const-string v1, "\u5171 "

    .line 57
    .line 58
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string p2, " \u4e2a\u6587\u4ef6\u5939 \u00b7 \u957f\u6309\u62d6\u52a8\u6216\u53e0\u653e"

    .line 65
    .line 66
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method private synthetic lambda$loadFolders$13()V
    .locals 11

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/qingying/VideoStore;->effectiveFolders(Landroid/content/Context;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/qingying/Folder;

    .line 25
    .line 26
    new-instance v3, Lcom/qingying/Folder;

    .line 27
    .line 28
    invoke-direct {v3}, Lcom/qingying/Folder;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-object v4, v2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 32
    .line 33
    iput-object v4, v3, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v4, v2, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v4, v3, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v4, v2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {p0, v4}, Lcom/qingying/FolderNames;->get(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_0

    .line 50
    .line 51
    iget-object v4, v2, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 52
    .line 53
    :cond_0
    iput-object v4, v3, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 54
    .line 55
    iget v4, v2, Lcom/qingying/Folder;->count:I

    .line 56
    .line 57
    iput v4, v3, Lcom/qingying/Folder;->count:I

    .line 58
    .line 59
    iget-wide v4, v2, Lcom/qingying/Folder;->totalMs:J

    .line 60
    .line 61
    iput-wide v4, v3, Lcom/qingying/Folder;->totalMs:J

    .line 62
    .line 63
    iget-wide v4, v2, Lcom/qingying/Folder;->coverId:J

    .line 64
    .line 65
    iput-wide v4, v3, Lcom/qingying/Folder;->coverId:J

    .line 66
    .line 67
    iget-object v2, v3, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 68
    .line 69
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    invoke-static {p0}, Lcom/qingying/CustomFolders;->list(Landroid/content/Context;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    const-wide/16 v3, -0x1

    .line 86
    .line 87
    if-eqz v2, :cond_6

    .line 88
    .line 89
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Lcom/qingying/CustomFolders$CustomFolder;

    .line 94
    .line 95
    new-instance v5, Lcom/qingying/Folder;

    .line 96
    .line 97
    invoke-direct {v5}, Lcom/qingying/Folder;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2}, Lcom/qingying/CustomFolders$CustomFolder;->bucketId()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    iput-object v6, v5, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 105
    .line 106
    iget-object v7, v2, Lcom/qingying/CustomFolders$CustomFolder;->name:Ljava/lang/String;

    .line 107
    .line 108
    iput-object v7, v5, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 109
    .line 110
    invoke-static {p0, v6}, Lcom/qingying/FolderNames;->get(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    if-eqz v7, :cond_2

    .line 119
    .line 120
    iget-object v6, v2, Lcom/qingying/CustomFolders$CustomFolder;->name:Ljava/lang/String;

    .line 121
    .line 122
    :cond_2
    iput-object v6, v5, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 123
    .line 124
    const/4 v6, 0x1

    .line 125
    iput-boolean v6, v5, Lcom/qingying/Folder;->custom:Z

    .line 126
    .line 127
    iput-wide v3, v5, Lcom/qingying/Folder;->coverId:J

    .line 128
    .line 129
    iget-object v2, v2, Lcom/qingying/CustomFolders$CustomFolder;->videoIds:Ljava/util/List;

    .line 130
    .line 131
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    :catch_0
    :cond_3
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-eqz v3, :cond_5

    .line 140
    .line 141
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    check-cast v3, Ljava/lang/String;

    .line 146
    .line 147
    :try_start_0
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 148
    .line 149
    .line 150
    move-result-wide v3

    .line 151
    invoke-static {p0, v3, v4}, Lcom/qingying/VideoFolders;->targetOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v7

    .line 155
    if-eqz v7, :cond_4

    .line 156
    .line 157
    iget-object v8, v5, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 158
    .line 159
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v7

    .line 163
    if-nez v7, :cond_4

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_4
    iget v7, v5, Lcom/qingying/Folder;->count:I

    .line 167
    .line 168
    add-int/2addr v7, v6

    .line 169
    iput v7, v5, Lcom/qingying/Folder;->count:I

    .line 170
    .line 171
    iget-wide v7, v5, Lcom/qingying/Folder;->coverId:J

    .line 172
    .line 173
    const-wide/16 v9, 0x0

    .line 174
    .line 175
    cmp-long v7, v7, v9

    .line 176
    .line 177
    if-gtz v7, :cond_3

    .line 178
    .line 179
    iput-wide v3, v5, Lcom/qingying/Folder;->coverId:J
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_5
    iget-object v2, v5, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 183
    .line 184
    invoke-interface {v0, v2, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    goto :goto_1

    .line 188
    :cond_6
    invoke-static {p0}, Lcom/qingying/FolderParents;->map(Landroid/content/Context;)Ljava/util/Map;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 193
    .line 194
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    :cond_7
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    if-eqz v6, :cond_8

    .line 210
    .line 211
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    check-cast v6, Lcom/qingying/Folder;

    .line 216
    .line 217
    iget-object v7, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 218
    .line 219
    invoke-interface {v1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    check-cast v7, Ljava/lang/String;

    .line 224
    .line 225
    if-eqz v7, :cond_7

    .line 226
    .line 227
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    if-nez v8, :cond_7

    .line 232
    .line 233
    invoke-interface {v0, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v8

    .line 237
    if-eqz v8, :cond_7

    .line 238
    .line 239
    new-instance v8, Lcom/qingying/e;

    .line 240
    .line 241
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 242
    .line 243
    .line 244
    invoke-interface {v2, v7, v8}, Ljava/util/Map;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v7

    .line 248
    check-cast v7, Ljava/util/List;

    .line 249
    .line 250
    invoke-interface {v7, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    goto :goto_3

    .line 254
    :cond_8
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    :cond_9
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 263
    .line 264
    .line 265
    move-result v6

    .line 266
    if-eqz v6, :cond_a

    .line 267
    .line 268
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v6

    .line 272
    check-cast v6, Lcom/qingying/Folder;

    .line 273
    .line 274
    iget-object v7, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 275
    .line 276
    invoke-virtual {v2, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v7

    .line 280
    check-cast v7, Ljava/util/List;

    .line 281
    .line 282
    if-eqz v7, :cond_9

    .line 283
    .line 284
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 285
    .line 286
    .line 287
    move-result v7

    .line 288
    iput v7, v6, Lcom/qingying/Folder;->subfolders:I

    .line 289
    .line 290
    goto :goto_4

    .line 291
    :cond_a
    new-instance v2, Ljava/util/ArrayList;

    .line 292
    .line 293
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 294
    .line 295
    .line 296
    invoke-static {p0}, Lcom/qingying/PlayHistoryStore;->orderedIds(Landroid/content/Context;)Ljava/util/List;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    new-instance v6, Lcom/qingying/Folder;

    .line 301
    .line 302
    invoke-direct {v6}, Lcom/qingying/Folder;-><init>()V

    .line 303
    .line 304
    .line 305
    const-string v7, "__history__"

    .line 306
    .line 307
    iput-object v7, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 308
    .line 309
    const-string v7, "\u6700\u8fd1\u64ad\u653e"

    .line 310
    .line 311
    iput-object v7, v6, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 312
    .line 313
    iput-object v7, v6, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 314
    .line 315
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 316
    .line 317
    .line 318
    move-result v7

    .line 319
    iput v7, v6, Lcom/qingying/Folder;->count:I

    .line 320
    .line 321
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 322
    .line 323
    .line 324
    move-result v7

    .line 325
    if-nez v7, :cond_b

    .line 326
    .line 327
    const/4 v7, 0x0

    .line 328
    :try_start_1
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v5

    .line 332
    check-cast v5, Ljava/lang/String;

    .line 333
    .line 334
    invoke-static {v5}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 335
    .line 336
    .line 337
    move-result-wide v7

    .line 338
    iput-wide v7, v6, Lcom/qingying/Folder;->coverId:J
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 339
    .line 340
    :catch_1
    :cond_b
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    new-instance v5, Lcom/qingying/Folder;

    .line 344
    .line 345
    invoke-direct {v5}, Lcom/qingying/Folder;-><init>()V

    .line 346
    .line 347
    .line 348
    const-string v6, "__favorites__"

    .line 349
    .line 350
    iput-object v6, v5, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 351
    .line 352
    const-string v6, "\u6211\u7684\u6536\u85cf"

    .line 353
    .line 354
    iput-object v6, v5, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 355
    .line 356
    iput-object v6, v5, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 357
    .line 358
    invoke-static {p0}, Lcom/qingying/FavoritesStore;->get(Landroid/content/Context;)Ljava/util/Set;

    .line 359
    .line 360
    .line 361
    move-result-object v6

    .line 362
    invoke-interface {v6}, Ljava/util/Set;->size()I

    .line 363
    .line 364
    .line 365
    move-result v6

    .line 366
    iput v6, v5, Lcom/qingying/Folder;->count:I

    .line 367
    .line 368
    iput-wide v3, v5, Lcom/qingying/Folder;->coverId:J

    .line 369
    .line 370
    invoke-static {p0}, Lcom/qingying/FavoritesStore;->get(Landroid/content/Context;)Ljava/util/Set;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    :catch_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 379
    .line 380
    .line 381
    move-result v4

    .line 382
    if-eqz v4, :cond_c

    .line 383
    .line 384
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    check-cast v4, Ljava/lang/String;

    .line 389
    .line 390
    :try_start_2
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 391
    .line 392
    .line 393
    move-result-wide v6

    .line 394
    iput-wide v6, v5, Lcom/qingying/Folder;->coverId:J
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 395
    .line 396
    :cond_c
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    invoke-static {p0}, Lcom/qingying/FolderOrder;->get(Landroid/content/Context;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v3

    .line 403
    invoke-static {p0}, Lcom/qingying/PinnedFolders;->get(Landroid/content/Context;)Ljava/util/Set;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    new-instance v5, Ljava/util/HashSet;

    .line 408
    .line 409
    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 410
    .line 411
    .line 412
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    :cond_d
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 417
    .line 418
    .line 419
    move-result v6

    .line 420
    if-eqz v6, :cond_e

    .line 421
    .line 422
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v6

    .line 426
    check-cast v6, Ljava/lang/String;

    .line 427
    .line 428
    invoke-virtual {v0, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v7

    .line 432
    check-cast v7, Lcom/qingying/Folder;

    .line 433
    .line 434
    if-eqz v7, :cond_d

    .line 435
    .line 436
    invoke-interface {v1, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 437
    .line 438
    .line 439
    move-result v8

    .line 440
    if-nez v8, :cond_d

    .line 441
    .line 442
    invoke-virtual {v5, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    move-result v6

    .line 446
    if-eqz v6, :cond_d

    .line 447
    .line 448
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    goto :goto_5

    .line 452
    :cond_e
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 453
    .line 454
    .line 455
    move-result-object v3

    .line 456
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 457
    .line 458
    .line 459
    move-result-object v3

    .line 460
    :cond_f
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 461
    .line 462
    .line 463
    move-result v6

    .line 464
    if-eqz v6, :cond_10

    .line 465
    .line 466
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v6

    .line 470
    check-cast v6, Lcom/qingying/Folder;

    .line 471
    .line 472
    iget-object v7, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 473
    .line 474
    invoke-interface {v4, v7}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 475
    .line 476
    .line 477
    move-result v7

    .line 478
    if-eqz v7, :cond_f

    .line 479
    .line 480
    iget-object v7, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 481
    .line 482
    invoke-interface {v1, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 483
    .line 484
    .line 485
    move-result v7

    .line 486
    if-nez v7, :cond_f

    .line 487
    .line 488
    iget-object v7, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 489
    .line 490
    invoke-virtual {v5, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result v7

    .line 494
    if-eqz v7, :cond_f

    .line 495
    .line 496
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    goto :goto_6

    .line 500
    :cond_10
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 501
    .line 502
    .line 503
    move-result-object v3

    .line 504
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 505
    .line 506
    .line 507
    move-result-object v3

    .line 508
    :cond_11
    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 509
    .line 510
    .line 511
    move-result v4

    .line 512
    if-eqz v4, :cond_12

    .line 513
    .line 514
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v4

    .line 518
    check-cast v4, Lcom/qingying/Folder;

    .line 519
    .line 520
    iget-object v6, v4, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 521
    .line 522
    invoke-interface {v1, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    move-result v6

    .line 526
    if-nez v6, :cond_11

    .line 527
    .line 528
    iget-object v6, v4, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 529
    .line 530
    invoke-virtual {v5, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 531
    .line 532
    .line 533
    move-result v6

    .line 534
    if-eqz v6, :cond_11

    .line 535
    .line 536
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 537
    .line 538
    .line 539
    goto :goto_7

    .line 540
    :cond_12
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 541
    .line 542
    .line 543
    move-result v0

    .line 544
    new-instance v1, Lcom/qingying/f;

    .line 545
    .line 546
    invoke-direct {v1, p0, v2, v0}, Lcom/qingying/f;-><init>(Lcom/qingying/MainActivity;Ljava/util/ArrayList;I)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {p0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 550
    .line 551
    .line 552
    return-void
.end method

.method private synthetic lambda$onCreate$0(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/qingying/Folder;

    .line 8
    .line 9
    new-instance p2, Landroid/content/Intent;

    .line 10
    .line 11
    const-class p3, Lcom/qingying/VideoListActivity;

    .line 12
    .line 13
    invoke-direct {p2, p0, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    const-string p3, "bucketId"

    .line 17
    .line 18
    iget-object p4, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p2, p3, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    const-string p3, "bucketName"

    .line 24
    .line 25
    iget-object p1, p1, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p2, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private synthetic lambda$onCreate$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/MainActivity;->requestPermission()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$2(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/MainActivity;->showNewFolderDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$3(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/MainActivity;->showAccountPanel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$4(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/qingying/Folder;

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->isFixed(Lcom/qingying/Folder;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/4 p4, 0x1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const-string p1, "\u300c\u6700\u8fd1\u64ad\u653e\u300d\u548c\u300c\u6211\u7684\u6536\u85cf\u300d\u56fa\u5b9a\u5728\u9876\u90e8\uff0c\u4e0d\u80fd\u62d6\u52a8"

    .line 17
    .line 18
    const/4 p2, 0x0

    .line 19
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 24
    .line 25
    .line 26
    return p4

    .line 27
    :cond_0
    invoke-direct {p0, p2, p3}, Lcom/qingying/MainActivity;->startFolderDrag(Landroid/view/View;I)V

    .line 28
    .line 29
    .line 30
    return p4
.end method

.method private synthetic lambda$onCreate$5(Landroid/view/View;Landroid/view/DragEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/view/DragEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    iget-boolean p1, p0, Lcom/qingying/MainActivity;->dragging:Z

    .line 9
    .line 10
    return p1

    .line 11
    :cond_0
    const/4 v1, 0x2

    .line 12
    if-ne p1, v1, :cond_2

    .line 13
    .line 14
    iget-boolean p1, p0, Lcom/qingying/MainActivity;->dragging:Z

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p2}, Landroid/view/DragEvent;->getX()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    float-to-int p1, p1

    .line 23
    invoke-virtual {p2}, Landroid/view/DragEvent;->getY()F

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    float-to-int p2, p2

    .line 28
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity;->handleDragLocation(II)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return v0

    .line 32
    :cond_2
    const/4 p2, 0x4

    .line 33
    if-eq p1, p2, :cond_4

    .line 34
    .line 35
    const/4 v1, 0x3

    .line 36
    if-ne p1, v1, :cond_3

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    return v0

    .line 40
    :cond_4
    :goto_0
    if-ne p1, p2, :cond_5

    .line 41
    .line 42
    invoke-direct {p0}, Lcom/qingying/MainActivity;->finishDrag()V

    .line 43
    .line 44
    .line 45
    :cond_5
    return v0
.end method

.method private synthetic lambda$resetHoverScale$9(Landroid/view/View;Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity;->hoverBg:Landroid/graphics/drawable/GradientDrawable;

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    check-cast p2, Ljava/lang/Integer;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-virtual {v0, p2}, Landroid/graphics/drawable/GradientDrawable;->setAlpha(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private synthetic lambda$showAccountPanel$6(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    new-instance p1, Landroid/content/Intent;

    .line 4
    .line 5
    const-class p2, Lcom/qingying/MemberActivity;

    .line 6
    .line 7
    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const/4 p1, 0x1

    .line 15
    if-ne p2, p1, :cond_1

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/qingying/MainActivity;->leaveAccount()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    invoke-direct {p0}, Lcom/qingying/MainActivity;->confirmLogout()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private synthetic lambda$showFolderMenu$16(Ljava/util/List;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V
    .locals 1

    .line 1
    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p2}, Lcom/qingying/MainActivity;->showRenameDialog(Lcom/qingying/Folder;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const/4 p3, 0x1

    .line 18
    const/4 p4, 0x0

    .line 19
    const-string v0, "\u300d"

    .line 20
    .line 21
    if-ne p1, p3, :cond_3

    .line 22
    .line 23
    iget-object p1, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {p0, p1}, Lcom/qingying/PinnedFolders;->toggle(Landroid/content/Context;Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    iget-object p3, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 32
    .line 33
    invoke-direct {p0, p3}, Lcom/qingying/MainActivity;->moveToTopOfOrder(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    if-eqz p1, :cond_2

    .line 37
    .line 38
    new-instance p1, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string p3, "\u5df2\u7f6e\u9876\u300c"

    .line 41
    .line 42
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    iget-object p2, p2, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string p3, "\u5df2\u53d6\u6d88\u7f6e\u9876\u300c"

    .line 61
    .line 62
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :goto_1
    invoke-static {p0, p1, p4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 71
    .line 72
    .line 73
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    const/4 p3, 0x2

    .line 78
    if-ne p1, p3, :cond_4

    .line 79
    .line 80
    iget-object p1, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 81
    .line 82
    const/4 p3, 0x0

    .line 83
    invoke-static {p0, p1, p3}, Lcom/qingying/FolderNames;->set(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance p1, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    const-string p3, "\u5df2\u6062\u590d\u539f\u540d\u300c"

    .line 89
    .line 90
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object p2, p2, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-static {p0, p1, p4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 110
    .line 111
    .line 112
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_4
    const/4 p3, 0x3

    .line 117
    if-ne p1, p3, :cond_5

    .line 118
    .line 119
    invoke-direct {p0, p2}, Lcom/qingying/MainActivity;->confirmDeleteCustomFolder(Lcom/qingying/Folder;)V

    .line 120
    .line 121
    .line 122
    :cond_5
    return-void
.end method

.method private synthetic lambda$showNewFolderDialog$14(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    const-class p2, Lcom/qingying/MemberActivity;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$showNewFolderDialog$15(Landroid/widget/EditText;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    const-string v0, "\\s+"

    .line 10
    .line 11
    const-string v1, " "

    .line 12
    .line 13
    invoke-virtual {p3, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-virtual {p3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-virtual {p3}, Ljava/lang/String;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const-string p2, "\u540d\u79f0\u4e0d\u80fd\u4e3a\u7a7a"

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/16 v1, 0x18

    .line 38
    .line 39
    if-le v0, v1, :cond_1

    .line 40
    .line 41
    const-string p2, "\u540d\u79f0\u6700\u591a 24 \u4e2a\u5b57"

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    invoke-static {p0, p3}, Lcom/qingying/CustomFolders;->create(Landroid/content/Context;Ljava/lang/String;)Lcom/qingying/CustomFolders$CustomFolder;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lcom/qingying/CustomFolders$CustomFolder;->bucketId()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {p0, p1}, Lcom/qingying/FolderOrder;->moveToFront(Landroid/content/Context;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2}, Landroid/app/Dialog;->dismiss()V

    .line 59
    .line 60
    .line 61
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string p2, "\u5df2\u65b0\u5efa\u6587\u4ef6\u5939\u300c"

    .line 64
    .line 65
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p2, "\u300d"

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    const/4 p2, 0x0

    .line 81
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 86
    .line 87
    .line 88
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method private synthetic lambda$showRenameDialog$18(Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    const-string v0, "\\s+"

    .line 10
    .line 11
    const-string v1, " "

    .line 12
    .line 13
    invoke-virtual {p4, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    invoke-virtual {p4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const-string p2, "\u540d\u79f0\u4e0d\u80fd\u4e3a\u7a7a"

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/16 v1, 0x18

    .line 38
    .line 39
    if-le v0, v1, :cond_1

    .line 40
    .line 41
    const-string p2, "\u540d\u79f0\u6700\u591a 24 \u4e2a\u5b57"

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    iget-object p1, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {p0, p1, p4}, Lcom/qingying/FolderNames;->set(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p3}, Landroid/app/Dialog;->dismiss()V

    .line 53
    .line 54
    .line 55
    new-instance p1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string p2, "\u5df2\u91cd\u547d\u540d\u4e3a\u300c"

    .line 58
    .line 59
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p2, "\u300d"

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const/4 p2, 0x0

    .line 75
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 80
    .line 81
    .line 82
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method private synthetic lambda$showRenameDialog$19(Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-static {p0, p1, p3}, Lcom/qingying/FolderNames;->set(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/app/Dialog;->dismiss()V

    .line 8
    .line 9
    .line 10
    const-string p1, "\u5df2\u6062\u590d\u539f\u6587\u4ef6\u5939\u540d"

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private leaveAccount()V
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/qingying/AccountStore;->logout(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/qingying/LoginActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    const v1, 0x10008000

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private loadFolders()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity;->executor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/qingying/c;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/qingying/c;-><init>(Lcom/qingying/MainActivity;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic m(Lcom/qingying/MainActivity;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity;->lambda$showNewFolderDialog$14(Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private memberStatus()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "\u672a\u5f00\u901a"

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-static {p0}, Lcom/qingying/MemberStore;->isLifetime(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const-string v0, "\u6c38\u4e45\u4f1a\u5458"

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v1, "\u5269\u4f59 "

    .line 22
    .line 23
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Lcom/qingying/MemberStore;->daysLeft(Landroid/content/Context;)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, " \u5929"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method

.method private moveToTopOfOrder(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    :goto_0
    iget-object v2, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-ge v1, v2, :cond_1

    .line 17
    .line 18
    iget-object v2, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/qingying/Folder;

    .line 25
    .line 26
    iget-object v2, v2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-static {p0, v0}, Lcom/qingying/FolderOrder;->save(Landroid/content/Context;Ljava/util/List;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static synthetic n(Lcom/qingying/MainActivity;Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qingying/MainActivity;->lambda$showRenameDialog$18(Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/qingying/MainActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->lambda$onCreate$2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(Lcom/qingying/MainActivity;Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/qingying/MainActivity;->lambda$onCreate$4(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic q(Lcom/qingying/MainActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->lambda$onCreate$1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lcom/qingying/MainActivity;Ljava/lang/String;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qingying/MainActivity;->lambda$confirmDeleteCustomFolder$17(Ljava/lang/String;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private requestPermission()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const-string v0, "android.permission.READ_MEDIA_VIDEO"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, "android.permission.READ_EXTERNAL_STORAGE"

    .line 11
    .line 12
    :goto_0
    filled-new-array {v0}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/16 v1, 0x64

    .line 17
    .line 18
    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private resetHoverScale()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/qingying/MainActivity;->hoverInto:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0, v0}, Lcom/qingying/MainActivity;->rowAt(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    sget v1, Lcom/qingying/R$id;->card:I

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/high16 v2, 0x3f800000    # 1.0f

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, v2}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-wide/16 v2, 0x78

    .line 33
    .line 34
    invoke-virtual {v0, v2, v3}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v2, Landroid/view/animation/DecelerateInterpolator;

    .line 39
    .line 40
    invoke-direct {v2}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v2}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 48
    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    iget-object v0, p0, Lcom/qingying/MainActivity;->hoverBg:Landroid/graphics/drawable/GradientDrawable;

    .line 53
    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/graphics/drawable/GradientDrawable;->getAlpha()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    const/4 v2, 0x0

    .line 61
    filled-new-array {v0, v2}, [I

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-wide/16 v2, 0x6e

    .line 70
    .line 71
    invoke-virtual {v0, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 72
    .line 73
    .line 74
    new-instance v2, Lcom/qingying/j;

    .line 75
    .line 76
    const/4 v3, 0x0

    .line 77
    invoke-direct {v2, p0, v1, v3}, Lcom/qingying/j;-><init>(Lcom/qingying/MainActivity;Landroid/view/View;I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 84
    .line 85
    .line 86
    :cond_1
    const/4 v0, -0x1

    .line 87
    iput v0, p0, Lcom/qingying/MainActivity;->hoverInto:I

    .line 88
    .line 89
    return-void
.end method

.method private rowAt(I)Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sub-int/2addr p1, v0

    .line 8
    if-ltz p1, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-lt p1, v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 27
    return-object p1
.end method

.method public static synthetic s(Lcom/qingying/MainActivity;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/qingying/MainActivity;->lambda$onCreate$0(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private saveFolderOrder()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    :goto_0
    iget-object v2, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ge v1, v2, :cond_0

    .line 14
    .line 15
    iget-object v2, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/qingying/Folder;

    .line 22
    .line 23
    iget-object v2, v2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {p0, v0}, Lcom/qingying/FolderOrder;->save(Landroid/content/Context;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private settleRow(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sub-int/2addr p1, v0

    .line 8
    if-ltz p1, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-lt p1, v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const v0, 0x3f0ccccd    # 0.55f

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 32
    .line 33
    .line 34
    const v0, 0x3f85c28f    # 1.045f

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleX(F)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleY(F)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const/high16 v0, 0x3f800000    # 1.0f

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-wide/16 v0, 0xaa

    .line 62
    .line 63
    invoke-virtual {p1, v0, v1}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 68
    .line 69
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 77
    .line 78
    .line 79
    :cond_2
    :goto_0
    return-void
.end method

.method private showAccountPanel()V
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/qingying/AccountStore;->currentEmail(Landroid/content/Context;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v2, "\u4f1a\u5458\u4e2d\u5fc3 \u00b7 "

    .line 11
    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/qingying/MainActivity;->memberStatus()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "\u5207\u6362\u8d26\u53f7"

    .line 27
    .line 28
    const-string v3, "\u9000\u51fa\u767b\u5f55"

    .line 29
    .line 30
    filled-new-array {v1, v2, v3}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    new-instance v2, Landroid/app/AlertDialog$Builder;

    .line 35
    .line 36
    invoke-direct {v2, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v0}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v2, Lcom/qingying/g;

    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    invoke-direct {v2, p0, v3}, Lcom/qingying/g;-><init>(Lcom/qingying/MainActivity;I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "\u53d6\u6d88"

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method private showEmpty(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity;->empty:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/qingying/MainActivity;->emptyText:Landroid/widget/TextView;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/qingying/MainActivity;->grantBtn:Landroid/widget/TextView;

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/16 v1, 0x8

    .line 18
    .line 19
    :goto_0
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/qingying/MainActivity;->folderCount:Landroid/widget/TextView;

    .line 23
    .line 24
    const-string p2, ""

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private showFolderMenu(Lcom/qingying/Folder;)V
    .locals 6

    .line 1
    iget-object v0, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/qingying/PinnedFolders;->isPinned(Landroid/content/Context;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {p0, v1}, Lcom/qingying/FolderNames;->has(Landroid/content/Context;Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v3, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v4, "\u91cd\u547d\u540d\u6587\u4ef6\u5939"

    .line 24
    .line 25
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const-string v0, "\u53d6\u6d88\u7f6e\u9876"

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const-string v0, "\u7f6e\u9876\u6587\u4ef6\u5939"

    .line 42
    .line 43
    :goto_0
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x1

    .line 47
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    const-string v0, "\u6062\u590d\u539f\u6587\u4ef6\u5939\u540d"

    .line 57
    .line 58
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    const/4 v0, 0x2

    .line 62
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    :cond_1
    iget-boolean v0, p1, Lcom/qingying/Folder;->custom:Z

    .line 70
    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    const-string v0, "\u5220\u9664\u6587\u4ef6\u5939"

    .line 74
    .line 75
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    const/4 v0, 0x3

    .line 79
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    :cond_2
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 87
    .line 88
    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, p1, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    new-array v1, v4, [Ljava/lang/String;

    .line 98
    .line 99
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    check-cast v1, [Ljava/lang/CharSequence;

    .line 104
    .line 105
    new-instance v2, Lcom/qingying/d;

    .line 106
    .line 107
    const/4 v4, 0x1

    .line 108
    invoke-direct {v2, p0, v3, p1, v4}, Lcom/qingying/d;-><init>(Landroid/app/Activity;Ljava/io/Serializable;Ljava/lang/Object;I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    const-string v0, "\u53d6\u6d88"

    .line 116
    .line 117
    const/4 v1, 0x0

    .line 118
    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method private showNewFolderDialog()V
    .locals 7

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->customFolderLimitReached(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "\u53d6\u6d88"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    const-string v3, "\u81ea\u5efa\u6587\u4ef6\u5939\u5df2\u6ee1"

    .line 16
    .line 17
    invoke-virtual {v0, v3}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Lcom/qingying/MemberStore;->limitMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v0, v3}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v3, Lcom/qingying/g;

    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    invoke-direct {v3, p0, v4}, Lcom/qingying/g;-><init>(Lcom/qingying/MainActivity;I)V

    .line 33
    .line 34
    .line 35
    const-string v4, "\u4e86\u89e3\u4f1a\u5458"

    .line 36
    .line 37
    invoke-virtual {v0, v4, v3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance v0, Landroid/widget/EditText;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 52
    .line 53
    .line 54
    const/4 v3, 0x1

    .line 55
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setInputType(I)V

    .line 59
    .line 60
    .line 61
    const-string v3, "\u8f93\u5165\u6587\u4ef6\u5939\u540d\u79f0"

    .line 62
    .line 63
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    const/16 v3, 0x14

    .line 67
    .line 68
    invoke-direct {p0, v3}, Lcom/qingying/MainActivity;->dp(I)I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    new-instance v4, Landroid/widget/FrameLayout;

    .line 73
    .line 74
    invoke-direct {v4, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 75
    .line 76
    .line 77
    div-int/lit8 v5, v3, 0x3

    .line 78
    .line 79
    const/4 v6, 0x0

    .line 80
    invoke-virtual {v4, v3, v5, v3, v6}, Landroid/view/View;->setPadding(IIII)V

    .line 81
    .line 82
    .line 83
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 84
    .line 85
    const/4 v5, -0x2

    .line 86
    const/4 v6, -0x1

    .line 87
    invoke-direct {v3, v6, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4, v0, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 91
    .line 92
    .line 93
    new-instance v3, Landroid/app/AlertDialog$Builder;

    .line 94
    .line 95
    invoke-direct {v3, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 96
    .line 97
    .line 98
    const-string v5, "\u65b0\u5efa\u6587\u4ef6\u5939"

    .line 99
    .line 100
    invoke-virtual {v3, v5}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    const-string v5, "\u5728\u8f7b\u5f71\u91cc\u65b0\u5efa\u4e00\u4e2a\u81ea\u5efa\u6587\u4ef6\u5939\uff0c\u53ef\u81ea\u7531\u6dfb\u52a0\u672c\u5730\u89c6\u9891\uff0c\u4e0d\u4f1a\u6539\u52a8\u624b\u673a\u91cc\u7684\u771f\u5b9e\u6587\u4ef6\u5939\u3002"

    .line 105
    .line 106
    invoke-virtual {v3, v5}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v3, v4}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    const-string v4, "\u521b\u5efa"

    .line 115
    .line 116
    invoke-virtual {v3, v4, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual {v3, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1, v6}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    new-instance v3, Lcom/qingying/k;

    .line 136
    .line 137
    const/4 v4, 0x2

    .line 138
    invoke-direct {v3, p0, v0, v1, v4}, Lcom/qingying/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroid/view/KeyEvent$Callback;I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 142
    .line 143
    .line 144
    return-void
.end method

.method private showRenameDialog(Lcom/qingying/Folder;)V
    .locals 7

    .line 1
    new-instance v2, Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-direct {v2, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setInputType(I)V

    .line 11
    .line 12
    .line 13
    const-string v0, "\u8f93\u5165\u6587\u4ef6\u5939\u663e\u793a\u540d\u79f0"

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {p0, v0}, Lcom/qingying/FolderNames;->get(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    iget-object v0, p1, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 31
    .line 32
    :cond_0
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-virtual {v2, v0}, Landroid/widget/EditText;->setSelection(I)V

    .line 44
    .line 45
    .line 46
    const/16 v0, 0x14

    .line 47
    .line 48
    invoke-direct {p0, v0}, Lcom/qingying/MainActivity;->dp(I)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    new-instance v1, Landroid/widget/FrameLayout;

    .line 53
    .line 54
    invoke-direct {v1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    div-int/lit8 v3, v0, 0x3

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-virtual {v1, v0, v3, v0, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 61
    .line 62
    .line 63
    new-instance v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 64
    .line 65
    const/4 v3, -0x2

    .line 66
    const/4 v4, -0x1

    .line 67
    invoke-direct {v0, v4, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 71
    .line 72
    .line 73
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 74
    .line 75
    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 76
    .line 77
    .line 78
    const-string v3, "\u91cd\u547d\u540d\u6587\u4ef6\u5939"

    .line 79
    .line 80
    invoke-virtual {v0, v3}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const-string v3, "\u4ec5\u4fee\u6539\u8f7b\u5f71\u5185\u7684\u663e\u793a\u540d\u79f0\uff0c\u4e0d\u4f1a\u6539\u52a8\u624b\u673a\u91cc\u7684\u771f\u5b9e\u6587\u4ef6\u5939\u3002"

    .line 85
    .line 86
    invoke-virtual {v0, v3}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-string v1, "\u4fdd\u5b58"

    .line 95
    .line 96
    const/4 v3, 0x0

    .line 97
    invoke-virtual {v0, v1, v3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    const-string v1, "\u53d6\u6d88"

    .line 102
    .line 103
    invoke-virtual {v0, v1, v3}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    const-string v1, "\u6062\u590d\u539f\u540d"

    .line 108
    .line 109
    invoke-virtual {v0, v1, v3}, Landroid/app/AlertDialog$Builder;->setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v4}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    move-object v4, v0

    .line 125
    new-instance v0, Lcom/qingying/i;

    .line 126
    .line 127
    const/4 v5, 0x0

    .line 128
    move-object v1, p0

    .line 129
    move-object v3, p1

    .line 130
    invoke-direct/range {v0 .. v5}, Lcom/qingying/i;-><init>(Landroid/app/Activity;Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v6, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 134
    .line 135
    .line 136
    const/4 p1, -0x3

    .line 137
    invoke-virtual {v4, p1}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    if-nez p1, :cond_1

    .line 142
    .line 143
    return-void

    .line 144
    :cond_1
    iget-object v0, v3, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 145
    .line 146
    invoke-static {p0, v0}, Lcom/qingying/FolderNames;->has(Landroid/content/Context;Ljava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-nez v0, :cond_2

    .line 151
    .line 152
    const/16 v0, 0x8

    .line 153
    .line 154
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 155
    .line 156
    .line 157
    return-void

    .line 158
    :cond_2
    new-instance v0, Lcom/qingying/k;

    .line 159
    .line 160
    const/4 v2, 0x0

    .line 161
    invoke-direct {v0, p0, v3, v4, v2}, Lcom/qingying/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroid/view/KeyEvent$Callback;I)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 165
    .line 166
    .line 167
    return-void
.end method

.method private slotHeight()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/qingying/MainActivity;->dragRowHeight:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    int-to-float v0, v0

    .line 6
    return v0

    .line 7
    :cond_0
    const/16 v0, 0x48

    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/qingying/MainActivity;->dp(I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    int-to-float v0, v0

    .line 14
    return v0
.end method

.method private startFolderDrag(Landroid/view/View;I)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/qingying/MainActivity;->dragging:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/qingying/MainActivity;->dragMoved:Z

    .line 6
    .line 7
    iput p2, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 8
    .line 9
    iput p2, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v1, p0, Lcom/qingying/MainActivity;->dragRowHeight:I

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p1, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    const-string v1, "folder"

    .line 29
    .line 30
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {v1, p2}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    new-instance v1, Lcom/qingying/MainActivity$LiftedShadow;

    .line 39
    .line 40
    invoke-direct {v1, p0, p1}, Lcom/qingying/MainActivity$LiftedShadow;-><init>(Lcom/qingying/MainActivity;Landroid/view/View;)V

    .line 41
    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {p1, p2, v1, v2, v0}, Landroid/view/View;->startDragAndDrop(Landroid/content/ClipData;Landroid/view/View$DragShadowBuilder;Ljava/lang/Object;I)Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-nez p2, :cond_0

    .line 49
    .line 50
    iput-boolean v0, p0, Lcom/qingying/MainActivity;->dragging:Z

    .line 51
    .line 52
    const/4 p2, -0x1

    .line 53
    iput p2, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 54
    .line 55
    iput p2, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 56
    .line 57
    iput v0, p0, Lcom/qingying/MainActivity;->dragRowHeight:I

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    :cond_0
    return-void
.end method

.method public static synthetic t(Lcom/qingying/MainActivity;Landroid/widget/EditText;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qingying/MainActivity;->lambda$showNewFolderDialog$15(Landroid/widget/EditText;Landroid/app/AlertDialog;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private targetOffset(I)F
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/qingying/MainActivity;->dragging:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    iget v0, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 7
    .line 8
    if-ltz v0, :cond_2

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-direct {p0}, Lcom/qingying/MainActivity;->slotHeight()F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget v2, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 18
    .line 19
    if-ge v2, p1, :cond_1

    .line 20
    .line 21
    iget v3, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 22
    .line 23
    if-gt p1, v3, :cond_1

    .line 24
    .line 25
    neg-float p1, v0

    .line 26
    return p1

    .line 27
    :cond_1
    iget v3, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 28
    .line 29
    if-gt v3, p1, :cond_2

    .line 30
    .line 31
    if-ge p1, v2, :cond_2

    .line 32
    .line 33
    return v0

    .line 34
    :cond_2
    :goto_0
    return v1
.end method

.method private targetSlotAt(I)I
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_4

    .line 15
    .line 16
    iget-object v3, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 17
    .line 18
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    add-int v4, v0, v2

    .line 23
    .line 24
    iget v5, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 25
    .line 26
    if-ne v4, v5, :cond_0

    .line 27
    .line 28
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-lt p1, v4, :cond_3

    .line 33
    .line 34
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-gt p1, v3, :cond_3

    .line 39
    .line 40
    iget p1, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 41
    .line 42
    return p1

    .line 43
    :cond_0
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    int-to-float v5, v5

    .line 48
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    add-float/2addr v6, v5

    .line 53
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    int-to-float v5, v5

    .line 58
    add-float/2addr v5, v6

    .line 59
    int-to-float v7, p1

    .line 60
    cmpg-float v8, v7, v6

    .line 61
    .line 62
    if-gez v8, :cond_1

    .line 63
    .line 64
    invoke-direct {p0, v4}, Lcom/qingying/MainActivity;->visualSlot(I)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->clampSlot(I)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    return p1

    .line 73
    :cond_1
    cmpg-float v5, v7, v5

    .line 74
    .line 75
    if-gtz v5, :cond_3

    .line 76
    .line 77
    invoke-direct {p0, v4}, Lcom/qingying/MainActivity;->visualSlot(I)I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    int-to-float v0, v0

    .line 86
    const/high16 v1, 0x40000000    # 2.0f

    .line 87
    .line 88
    div-float/2addr v0, v1

    .line 89
    add-float/2addr v0, v6

    .line 90
    cmpl-float v0, v7, v0

    .line 91
    .line 92
    if-lez v0, :cond_2

    .line 93
    .line 94
    add-int/lit8 p1, p1, 0x1

    .line 95
    .line 96
    :cond_2
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->clampSlot(I)I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    return p1

    .line 101
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    iget-object p1, p0, Lcom/qingying/MainActivity;->folders:Ljava/util/List;

    .line 105
    .line 106
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    add-int/lit8 p1, p1, -0x1

    .line 111
    .line 112
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->clampSlot(I)I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    return p1
.end method

.method public static synthetic u(Lcom/qingying/MainActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity;->lambda$onCreate$3(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private visualSlot(I)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/qingying/MainActivity;->dragFrom:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 6
    .line 7
    return p1

    .line 8
    :cond_0
    if-ge v0, p1, :cond_1

    .line 9
    .line 10
    iget v1, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 11
    .line 12
    if-gt p1, v1, :cond_1

    .line 13
    .line 14
    add-int/lit8 p1, p1, -0x1

    .line 15
    .line 16
    return p1

    .line 17
    :cond_1
    iget v1, p0, Lcom/qingying/MainActivity;->dropPos:I

    .line 18
    .line 19
    if-gt v1, p1, :cond_2

    .line 20
    .line 21
    if-ge p1, v0, :cond_2

    .line 22
    .line 23
    add-int/lit8 p1, p1, 0x1

    .line 24
    .line 25
    :cond_2
    return p1
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/qingying/AccountStore;->isLoggedIn(Landroid/content/Context;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    new-instance p1, Landroid/content/Intent;

    .line 11
    .line 12
    const-class v0, Lcom/qingying/LoginActivity;

    .line 13
    .line 14
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    sget p1, Lcom/qingying/R$layout;->activity_main:I

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setContentView(I)V

    .line 27
    .line 28
    .line 29
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 30
    .line 31
    const/16 v0, 0x1a

    .line 32
    .line 33
    if-lt p1, v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/16 v0, 0x10

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 46
    .line 47
    .line 48
    :cond_1
    sget p1, Lcom/qingying/R$id;->list:I

    .line 49
    .line 50
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Landroid/widget/ListView;

    .line 55
    .line 56
    iput-object p1, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 57
    .line 58
    sget p1, Lcom/qingying/R$id;->empty:I

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Landroid/widget/LinearLayout;

    .line 65
    .line 66
    iput-object p1, p0, Lcom/qingying/MainActivity;->empty:Landroid/widget/LinearLayout;

    .line 67
    .line 68
    sget p1, Lcom/qingying/R$id;->emptyText:I

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Landroid/widget/TextView;

    .line 75
    .line 76
    iput-object p1, p0, Lcom/qingying/MainActivity;->emptyText:Landroid/widget/TextView;

    .line 77
    .line 78
    sget p1, Lcom/qingying/R$id;->grantBtn:I

    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Landroid/widget/TextView;

    .line 85
    .line 86
    iput-object p1, p0, Lcom/qingying/MainActivity;->grantBtn:Landroid/widget/TextView;

    .line 87
    .line 88
    sget p1, Lcom/qingying/R$id;->folderCount:I

    .line 89
    .line 90
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Landroid/widget/TextView;

    .line 95
    .line 96
    iput-object p1, p0, Lcom/qingying/MainActivity;->folderCount:Landroid/widget/TextView;

    .line 97
    .line 98
    new-instance p1, Lcom/qingying/MainActivity$FolderAdapter;

    .line 99
    .line 100
    const/4 v0, 0x0

    .line 101
    invoke-direct {p1, p0, v0}, Lcom/qingying/MainActivity$FolderAdapter;-><init>(Lcom/qingying/MainActivity;Lcom/qingying/MainActivity$1;)V

    .line 102
    .line 103
    .line 104
    iput-object p1, p0, Lcom/qingying/MainActivity;->adapter:Lcom/qingying/MainActivity$FolderAdapter;

    .line 105
    .line 106
    iget-object v0, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 107
    .line 108
    invoke-virtual {v0, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 112
    .line 113
    new-instance v0, Lcom/qingying/l;

    .line 114
    .line 115
    const/4 v1, 0x0

    .line 116
    invoke-direct {v0, p0, v1}, Lcom/qingying/l;-><init>(Landroid/app/Activity;I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/qingying/MainActivity;->grantBtn:Landroid/widget/TextView;

    .line 123
    .line 124
    new-instance v0, Lcom/qingying/m;

    .line 125
    .line 126
    invoke-direct {v0, p0, v1}, Lcom/qingying/m;-><init>(Lcom/qingying/MainActivity;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 130
    .line 131
    .line 132
    sget p1, Lcom/qingying/R$id;->newFolderBtn:I

    .line 133
    .line 134
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    new-instance v0, Lcom/qingying/m;

    .line 139
    .line 140
    const/4 v1, 0x1

    .line 141
    invoke-direct {v0, p0, v1}, Lcom/qingying/m;-><init>(Lcom/qingying/MainActivity;I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 145
    .line 146
    .line 147
    sget p1, Lcom/qingying/R$id;->accountBtn:I

    .line 148
    .line 149
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    check-cast p1, Landroid/widget/TextView;

    .line 154
    .line 155
    invoke-static {p0}, Lcom/qingying/AccountStore;->currentEmail(Landroid/content/Context;)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    invoke-static {v0}, Lcom/qingying/AccountStore;->nickname(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-nez v1, :cond_2

    .line 168
    .line 169
    new-instance v1, Ljava/lang/String;

    .line 170
    .line 171
    const/4 v2, 0x0

    .line 172
    invoke-virtual {v0, v2}, Ljava/lang/String;->codePointAt(I)I

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    invoke-static {v2}, Ljava/lang/Character;->toChars(I)[C

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    invoke-direct {v1, v2}, Ljava/lang/String;-><init>([C)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 188
    .line 189
    .line 190
    sget v1, Lcom/qingying/R$id;->subTitle:I

    .line 191
    .line 192
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    check-cast v1, Landroid/widget/TextView;

    .line 197
    .line 198
    const-string v2, "\u672c\u5730\u89c6\u9891 \u00b7 "

    .line 199
    .line 200
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 205
    .line 206
    .line 207
    goto :goto_0

    .line 208
    :cond_2
    const-string v0, "?"

    .line 209
    .line 210
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 211
    .line 212
    .line 213
    :goto_0
    new-instance v0, Lcom/qingying/m;

    .line 214
    .line 215
    const/4 v1, 0x2

    .line 216
    invoke-direct {v0, p0, v1}, Lcom/qingying/m;-><init>(Lcom/qingying/MainActivity;I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 220
    .line 221
    .line 222
    iget-object p1, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 223
    .line 224
    new-instance v0, Lcom/qingying/n;

    .line 225
    .line 226
    invoke-direct {v0, p0}, Lcom/qingying/n;-><init>(Lcom/qingying/MainActivity;)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 230
    .line 231
    .line 232
    iget-object p1, p0, Lcom/qingying/MainActivity;->list:Landroid/widget/ListView;

    .line 233
    .line 234
    new-instance v0, Lcom/qingying/o;

    .line 235
    .line 236
    invoke-direct {v0, p0}, Lcom/qingying/o;-><init>(Lcom/qingying/MainActivity;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnDragListener(Landroid/view/View$OnDragListener;)V

    .line 240
    .line 241
    .line 242
    invoke-direct {p0}, Lcom/qingying/MainActivity;->hasPermission()Z

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    if-eqz p1, :cond_3

    .line 247
    .line 248
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 249
    .line 250
    .line 251
    return-void

    .line 252
    :cond_3
    invoke-direct {p0}, Lcom/qingying/MainActivity;->requestPermission()V

    .line 253
    .line 254
    .line 255
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 2
    .line 3
    .line 4
    const/16 p2, 0x64

    .line 5
    .line 6
    if-ne p1, p2, :cond_1

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/qingying/MainActivity;->hasPermission()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const-string p1, "\u9700\u8981\u89c6\u9891\u8bbf\u95ee\u6743\u9650\u624d\u80fd\u8bfb\u53d6\u89c6\u9891"

    .line 19
    .line 20
    const/4 p2, 0x1

    .line 21
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity;->showEmpty(Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/qingying/MainActivity;->hasPermission()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/qingying/MainActivity;->loadFolders()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
