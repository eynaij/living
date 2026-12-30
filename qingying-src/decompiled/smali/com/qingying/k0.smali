.class public final synthetic Lcom/qingying/k0;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/qingying/VideoListActivity;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Lcom/qingying/Video;

.field public final synthetic d:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Video;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/qingying/k0;->a:Lcom/qingying/VideoListActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/qingying/k0;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/qingying/k0;->c:Lcom/qingying/Video;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/qingying/k0;->d:Ljava/util/ArrayList;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/qingying/k0;->c:Lcom/qingying/Video;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/qingying/k0;->d:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/qingying/k0;->a:Lcom/qingying/VideoListActivity;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/qingying/k0;->b:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-static {v2, v3, v0, v1}, Lcom/qingying/VideoListActivity;->t(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Video;Ljava/util/ArrayList;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
