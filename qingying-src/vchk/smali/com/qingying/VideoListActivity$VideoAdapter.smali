.class Lcom/qingying/VideoListActivity$VideoAdapter;
.super Landroid/widget/BaseAdapter;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qingying/VideoListActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "VideoAdapter"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/qingying/VideoListActivity;


# direct methods
.method private constructor <init>(Lcom/qingying/VideoListActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/qingying/VideoListActivity;Lcom/qingying/VideoListActivity$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/qingying/VideoListActivity$VideoAdapter;-><init>(Lcom/qingying/VideoListActivity;)V

    return-void
.end method

.method public static synthetic a(Lcom/qingying/VideoListActivity$VideoAdapter;Lcom/qingying/Video;Landroid/widget/TextView;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qingying/VideoListActivity$VideoAdapter;->lambda$getView$0(Lcom/qingying/Video;Landroid/widget/TextView;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getView$0(Lcom/qingying/Video;Landroid/widget/TextView;Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p3, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    .line 2
    .line 3
    iget-wide v0, p1, Lcom/qingying/Video;->id:J

    .line 4
    .line 5
    invoke-static {p3, v0, v1}, Lcom/qingying/FavoritesStore;->toggle(Landroid/content/Context;J)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-direct {p0, p2, p1}, Lcom/qingying/VideoListActivity$VideoAdapter;->updateStar(Landroid/widget/TextView;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private updateStar(Landroid/widget/TextView;Z)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-string v0, "\u2605"

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const-string v0, "\u2606"

    .line 7
    .line 8
    :goto_0
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    const p2, -0xeb475a

    .line 14
    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    const p2, -0x463931

    .line 18
    .line 19
    .line 20
    :goto_1
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/qingying/VideoListActivity;->access$100(Lcom/qingying/VideoListActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/qingying/VideoListActivity;->access$100(Lcom/qingying/VideoListActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    .line 1
    int-to-long v0, p1

    .line 2
    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object p2, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    sget v1, Lcom/qingying/R$layout;->row_video:I

    .line 12
    .line 13
    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    :goto_0
    iget-object p3, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    .line 18
    .line 19
    invoke-static {p3}, Lcom/qingying/VideoListActivity;->access$100(Lcom/qingying/VideoListActivity;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/qingying/Video;

    .line 28
    .line 29
    sget p3, Lcom/qingying/R$id;->name:I

    .line 30
    .line 31
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    check-cast p3, Landroid/widget/TextView;

    .line 36
    .line 37
    iget-object v1, p1, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    sget p3, Lcom/qingying/R$id;->duration:I

    .line 43
    .line 44
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    check-cast p3, Landroid/widget/TextView;

    .line 49
    .line 50
    iget-wide v1, p1, Lcom/qingying/Video;->durationMs:J

    .line 51
    .line 52
    const-wide/16 v3, 0x0

    .line 53
    .line 54
    cmp-long v1, v1, v3

    .line 55
    .line 56
    if-lez v1, :cond_1

    .line 57
    .line 58
    invoke-virtual {p3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    iget-wide v1, p1, Lcom/qingying/Video;->durationMs:J

    .line 62
    .line 63
    invoke-static {v1, v2}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    const/16 v1, 0x8

    .line 72
    .line 73
    invoke-virtual {p3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 74
    .line 75
    .line 76
    :goto_1
    iget-object p3, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    .line 77
    .line 78
    invoke-static {p3}, Lcom/qingying/VideoListActivity;->access$200(Lcom/qingying/VideoListActivity;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    const-string v1, "__history__"

    .line 83
    .line 84
    invoke-virtual {v1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result p3

    .line 88
    if-eqz p3, :cond_4

    .line 89
    .line 90
    iget-object p3, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    .line 91
    .line 92
    iget-wide v1, p1, Lcom/qingying/Video;->id:J

    .line 93
    .line 94
    invoke-static {p3, v1, v2}, Lcom/qingying/PlayHistoryStore;->info(Landroid/content/Context;J)[J

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    if-eqz p3, :cond_3

    .line 99
    .line 100
    const/4 v1, 0x1

    .line 101
    aget-wide v1, p3, v1

    .line 102
    .line 103
    cmp-long v3, v1, v3

    .line 104
    .line 105
    if-lez v3, :cond_2

    .line 106
    .line 107
    aget-wide v3, p3, v0

    .line 108
    .line 109
    const-wide/16 v5, 0x64

    .line 110
    .line 111
    mul-long/2addr v3, v5

    .line 112
    div-long/2addr v3, v1

    .line 113
    long-to-int v1, v3

    .line 114
    goto :goto_2

    .line 115
    :cond_2
    move v1, v0

    .line 116
    :goto_2
    sget v2, Lcom/qingying/R$id;->meta:I

    .line 117
    .line 118
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    check-cast v2, Landroid/widget/TextView;

    .line 123
    .line 124
    new-instance v3, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    const-string v4, "\u89c2\u770b\u5230 "

    .line 127
    .line 128
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    aget-wide v4, p3, v0

    .line 132
    .line 133
    invoke-static {v4, v5}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p3

    .line 137
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string p3, " \u00b7 \u5df2\u770b "

    .line 141
    .line 142
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string p3, "%"

    .line 149
    .line 150
    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p3

    .line 157
    invoke-virtual {v2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_3
    sget p3, Lcom/qingying/R$id;->meta:I

    .line 162
    .line 163
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 164
    .line 165
    .line 166
    move-result-object p3

    .line 167
    check-cast p3, Landroid/widget/TextView;

    .line 168
    .line 169
    iget-wide v0, p1, Lcom/qingying/Video;->size:J

    .line 170
    .line 171
    invoke-static {v0, v1}, Lcom/qingying/Fmt;->size(J)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 176
    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_4
    iget-wide v0, p1, Lcom/qingying/Video;->size:J

    .line 180
    .line 181
    invoke-static {v0, v1}, Lcom/qingying/Fmt;->size(J)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p3

    .line 185
    iget-object v0, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    .line 186
    .line 187
    iget-wide v1, p1, Lcom/qingying/Video;->id:J

    .line 188
    .line 189
    invoke-static {v0, v1, v2}, Lcom/qingying/VideoFolders;->targetOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    if-eqz v0, :cond_5

    .line 194
    .line 195
    new-instance v0, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    const-string p3, " \u00b7 \u5df2\u79fb\u52a8"

    .line 204
    .line 205
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p3

    .line 212
    :cond_5
    sget v0, Lcom/qingying/R$id;->meta:I

    .line 213
    .line 214
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    check-cast v0, Landroid/widget/TextView;

    .line 219
    .line 220
    invoke-virtual {v0, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 221
    .line 222
    .line 223
    :goto_3
    sget p3, Lcom/qingying/R$id;->star:I

    .line 224
    .line 225
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 226
    .line 227
    .line 228
    move-result-object p3

    .line 229
    check-cast p3, Landroid/widget/TextView;

    .line 230
    .line 231
    iget-object v0, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    .line 232
    .line 233
    iget-wide v1, p1, Lcom/qingying/Video;->id:J

    .line 234
    .line 235
    invoke-static {v0, v1, v2}, Lcom/qingying/FavoritesStore;->isFavorite(Landroid/content/Context;J)Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    invoke-direct {p0, p3, v0}, Lcom/qingying/VideoListActivity$VideoAdapter;->updateStar(Landroid/widget/TextView;Z)V

    .line 240
    .line 241
    .line 242
    new-instance v0, Lcom/qingying/k;

    .line 243
    .line 244
    const/4 v1, 0x1

    .line 245
    invoke-direct {v0, p0, p1, p3, v1}, Lcom/qingying/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroid/view/KeyEvent$Callback;I)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 249
    .line 250
    .line 251
    iget-object p3, p0, Lcom/qingying/VideoListActivity$VideoAdapter;->this$0:Lcom/qingying/VideoListActivity;

    .line 252
    .line 253
    sget v0, Lcom/qingying/R$id;->thumb:I

    .line 254
    .line 255
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    check-cast v0, Landroid/widget/ImageView;

    .line 260
    .line 261
    iget-wide v1, p1, Lcom/qingying/Video;->id:J

    .line 262
    .line 263
    invoke-static {p3, v0, v1, v2}, Lcom/qingying/ThumbLoader;->load(Landroid/content/Context;Landroid/widget/ImageView;J)V

    .line 264
    .line 265
    .line 266
    return-object p2
.end method
