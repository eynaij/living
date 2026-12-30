.class public final synthetic Lcom/qingying/s0;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/qingying/VideoListActivity;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Lcom/qingying/Video;

.field public final synthetic d:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Video;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/qingying/s0;->a:Lcom/qingying/VideoListActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/qingying/s0;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/qingying/s0;->c:Lcom/qingying/Video;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/qingying/s0;->d:Ljava/util/List;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 6

    .line 1
    iget-object v2, p0, Lcom/qingying/s0;->c:Lcom/qingying/Video;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/qingying/s0;->d:Ljava/util/List;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/qingying/s0;->a:Lcom/qingying/VideoListActivity;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/qingying/s0;->b:Ljava/util/ArrayList;

    .line 8
    .line 9
    move-object v4, p1

    .line 10
    move v5, p2

    .line 11
    invoke-static/range {v0 .. v5}, Lcom/qingying/VideoListActivity;->v(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Video;Ljava/util/List;Landroid/content/DialogInterface;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
