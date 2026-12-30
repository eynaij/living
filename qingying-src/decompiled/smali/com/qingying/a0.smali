.class public final synthetic Lcom/qingying/a0;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/media/MediaPlayer$OnCompletionListener;


# instance fields
.field public final synthetic a:Lcom/qingying/PlayerActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/qingying/a0;->a:Lcom/qingying/PlayerActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onCompletion(Landroid/media/MediaPlayer;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/a0;->a:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/qingying/PlayerActivity;->p(Lcom/qingying/PlayerActivity;Landroid/media/MediaPlayer;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
