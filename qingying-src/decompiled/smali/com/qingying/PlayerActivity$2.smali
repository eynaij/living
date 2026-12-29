.class Lcom/qingying/PlayerActivity$2;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qingying/PlayerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/qingying/PlayerActivity;


# direct methods
.method public constructor <init>(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/qingying/PlayerActivity$2;->this$0:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity$2;->this$0:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$900(Lcom/qingying/PlayerActivity;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/qingying/PlayerActivity$2;->this$0:Lcom/qingying/PlayerActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$100(Lcom/qingying/PlayerActivity;)Landroid/media/MediaPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/qingying/PlayerActivity$2;->this$0:Lcom/qingying/PlayerActivity;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$000(Lcom/qingying/PlayerActivity;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, Lcom/qingying/PlayerActivity$2;->this$0:Lcom/qingying/PlayerActivity;

    .line 27
    .line 28
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$100(Lcom/qingying/PlayerActivity;)Landroid/media/MediaPlayer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iget-object v1, p0, Lcom/qingying/PlayerActivity$2;->this$0:Lcom/qingying/PlayerActivity;

    .line 37
    .line 38
    add-int/lit16 v0, v0, -0x4b0

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-static {v1, v0}, Lcom/qingying/PlayerActivity;->access$1000(Lcom/qingying/PlayerActivity;I)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/qingying/PlayerActivity$2;->this$0:Lcom/qingying/PlayerActivity;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$800(Lcom/qingying/PlayerActivity;)Landroid/os/Handler;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-wide/16 v1, 0x82

    .line 55
    .line 56
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 57
    .line 58
    .line 59
    :cond_1
    :goto_0
    return-void
.end method
