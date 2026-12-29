.class Lcom/qingying/PlayerActivity$1;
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
    iput-object p1, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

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
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$000(Lcom/qingying/PlayerActivity;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$100(Lcom/qingying/PlayerActivity;)Landroid/media/MediaPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$100(Lcom/qingying/PlayerActivity;)Landroid/media/MediaPlayer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/media/MediaPlayer;->getCurrentPosition()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 28
    .line 29
    invoke-static {v1}, Lcom/qingying/PlayerActivity;->access$100(Lcom/qingying/PlayerActivity;)Landroid/media/MediaPlayer;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Landroid/media/MediaPlayer;->getDuration()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const/4 v2, 0x1

    .line 38
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    iget-object v2, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 43
    .line 44
    invoke-static {v2}, Lcom/qingying/PlayerActivity;->access$200(Lcom/qingying/PlayerActivity;)Landroid/widget/SeekBar;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 49
    .line 50
    .line 51
    iget-object v2, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 52
    .line 53
    invoke-static {v2}, Lcom/qingying/PlayerActivity;->access$300(Lcom/qingying/PlayerActivity;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_0

    .line 58
    .line 59
    iget-object v2, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 60
    .line 61
    invoke-static {v2}, Lcom/qingying/PlayerActivity;->access$200(Lcom/qingying/PlayerActivity;)Landroid/widget/SeekBar;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 66
    .line 67
    .line 68
    iget-object v2, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 69
    .line 70
    invoke-static {v2}, Lcom/qingying/PlayerActivity;->access$400(Lcom/qingying/PlayerActivity;)Landroid/widget/TextView;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    new-instance v3, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    int-to-long v4, v0

    .line 80
    invoke-static {v4, v5}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v4, " / "

    .line 88
    .line 89
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    int-to-long v4, v1

    .line 93
    invoke-static {v4, v5}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    :cond_0
    iget-object v1, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 108
    .line 109
    invoke-static {v1}, Lcom/qingying/PlayerActivity;->access$300(Lcom/qingying/PlayerActivity;)Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-nez v1, :cond_1

    .line 114
    .line 115
    int-to-long v0, v0

    .line 116
    const-wide/16 v2, 0x2710

    .line 117
    .line 118
    div-long/2addr v0, v2

    .line 119
    iget-object v2, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 120
    .line 121
    invoke-static {v2}, Lcom/qingying/PlayerActivity;->access$500(Lcom/qingying/PlayerActivity;)J

    .line 122
    .line 123
    .line 124
    move-result-wide v2

    .line 125
    cmp-long v2, v0, v2

    .line 126
    .line 127
    if-eqz v2, :cond_1

    .line 128
    .line 129
    iget-object v2, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 130
    .line 131
    invoke-static {v2, v0, v1}, Lcom/qingying/PlayerActivity;->access$502(Lcom/qingying/PlayerActivity;J)J

    .line 132
    .line 133
    .line 134
    iget-object v0, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 135
    .line 136
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$600(Lcom/qingying/PlayerActivity;)V

    .line 137
    .line 138
    .line 139
    :cond_1
    iget-object v0, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 140
    .line 141
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$700(Lcom/qingying/PlayerActivity;)V

    .line 142
    .line 143
    .line 144
    iget-object v0, p0, Lcom/qingying/PlayerActivity$1;->this$0:Lcom/qingying/PlayerActivity;

    .line 145
    .line 146
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$800(Lcom/qingying/PlayerActivity;)Landroid/os/Handler;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    const-wide/16 v1, 0x190

    .line 151
    .line 152
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 153
    .line 154
    .line 155
    :cond_2
    return-void
.end method
