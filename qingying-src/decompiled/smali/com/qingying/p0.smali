.class public final synthetic Lcom/qingying/p0;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/app/Activity;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/qingying/p0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/qingying/p0;->b:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/qingying/p0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/qingying/p0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/p0;->b:Landroid/app/Activity;

    .line 7
    .line 8
    check-cast v0, Lcom/qingying/VideoListActivity;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/qingying/p0;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/qingying/VideoListActivity;->j(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lcom/qingying/p0;->b:Landroid/app/Activity;

    .line 19
    .line 20
    check-cast v0, Lcom/qingying/PlayerActivity;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/qingying/p0;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v0, v1}, Lcom/qingying/PlayerActivity;->g(Lcom/qingying/PlayerActivity;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_1
    iget-object v0, p0, Lcom/qingying/p0;->b:Landroid/app/Activity;

    .line 31
    .line 32
    check-cast v0, Lcom/qingying/VideoListActivity;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/qingying/p0;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Lcom/qingying/Video;

    .line 37
    .line 38
    invoke-static {v0, v1}, Lcom/qingying/VideoListActivity;->r(Lcom/qingying/VideoListActivity;Lcom/qingying/Video;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
