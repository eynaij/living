.class Lcom/qingying/PlayerActivity$3;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/qingying/PlayerActivity;->onCreate(Landroid/os/Bundle;)V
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
    iput-object p1, p0, Lcom/qingying/PlayerActivity$3;->this$0:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 3

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    iget-object p3, p0, Lcom/qingying/PlayerActivity$3;->this$0:Lcom/qingying/PlayerActivity;

    .line 4
    .line 5
    invoke-static {p3}, Lcom/qingying/PlayerActivity;->access$400(Lcom/qingying/PlayerActivity;)Landroid/widget/TextView;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    int-to-long v1, p2

    .line 15
    invoke-static {v1, v2}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p2, " / "

    .line 23
    .line 24
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getMax()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    int-to-long p1, p1

    .line 32
    invoke-static {p1, p2}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/qingying/PlayerActivity$3;->this$0:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/qingying/PlayerActivity;->access$800(Lcom/qingying/PlayerActivity;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/qingying/PlayerActivity$3;->this$0:Lcom/qingying/PlayerActivity;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$1200(Lcom/qingying/PlayerActivity;)Ljava/lang/Runnable;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity$3;->this$0:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {v0, p1}, Lcom/qingying/PlayerActivity;->access$1000(Lcom/qingying/PlayerActivity;I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/qingying/PlayerActivity$3;->this$0:Lcom/qingying/PlayerActivity;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-static {p1, v0}, Lcom/qingying/PlayerActivity;->access$1300(Lcom/qingying/PlayerActivity;Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
