.class public final synthetic Lcom/qingying/j0;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/PlayerActivity;Ljava/util/List;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lcom/qingying/j0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/qingying/j0;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/qingying/j0;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/qingying/j0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lcom/qingying/j0;->a:I

    iput-object p1, p0, Lcom/qingying/j0;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/qingying/j0;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcom/qingying/j0;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/qingying/j0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/j0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/qingying/VideoListActivity;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/qingying/j0;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/util/List;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/qingying/j0;->d:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Ljava/util/List;

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, Lcom/qingying/VideoListActivity;->a(Lcom/qingying/VideoListActivity;Ljava/util/List;Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Lcom/qingying/j0;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lcom/qingying/PlayerActivity;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/qingying/j0;->d:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Ljava/util/List;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/qingying/j0;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v2, Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v0, v1, v2}, Lcom/qingying/PlayerActivity;->m(Lcom/qingying/PlayerActivity;Ljava/util/List;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    iget-object v0, p0, Lcom/qingying/j0;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Ljava/lang/String;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/qingying/j0;->c:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Landroid/widget/ImageView;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/qingying/j0;->d:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Landroid/graphics/Bitmap;

    .line 49
    .line 50
    invoke-static {v0, v1, v2}, Lcom/qingying/ThumbLoader;->a(Ljava/lang/String;Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
