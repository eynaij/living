.class Lcom/qingying/MainActivity$FolderAdapter;
.super Landroid/widget/BaseAdapter;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qingying/MainActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "FolderAdapter"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/qingying/MainActivity;


# direct methods
.method private constructor <init>(Lcom/qingying/MainActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/qingying/MainActivity;Lcom/qingying/MainActivity$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/qingying/MainActivity$FolderAdapter;-><init>(Lcom/qingying/MainActivity;)V

    return-void
.end method

.method public static synthetic a(Lcom/qingying/MainActivity$FolderAdapter;Lcom/qingying/Folder;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/MainActivity$FolderAdapter;->lambda$getView$0(Lcom/qingying/Folder;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$getView$0(Lcom/qingying/Folder;Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lcom/qingying/MainActivity;->access$700(Lcom/qingying/MainActivity;Lcom/qingying/Folder;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/qingying/MainActivity;->access$100(Lcom/qingying/MainActivity;)Ljava/util/List;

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
    iget-object v0, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/qingying/MainActivity;->access$100(Lcom/qingying/MainActivity;)Ljava/util/List;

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
    iget-object p2, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    sget v1, Lcom/qingying/R$layout;->row_folder:I

    .line 12
    .line 13
    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    :goto_0
    iget-object p3, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 18
    .line 19
    invoke-static {p3}, Lcom/qingying/MainActivity;->access$100(Lcom/qingying/MainActivity;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    check-cast p3, Lcom/qingying/Folder;

    .line 28
    .line 29
    sget v1, Lcom/qingying/R$id;->name:I

    .line 30
    .line 31
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroid/widget/TextView;

    .line 36
    .line 37
    iget-object v2, p3, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    iget-boolean v1, p3, Lcom/qingying/Folder;->custom:Z

    .line 43
    .line 44
    const-string v2, "\u539f\u540d "

    .line 45
    .line 46
    const-string v3, " \u4e2a\u89c6\u9891"

    .line 47
    .line 48
    const-string v4, " \u00b7 "

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    iget-object v5, p3, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 58
    .line 59
    if-eqz v5, :cond_1

    .line 60
    .line 61
    iget-object v6, p3, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-nez v5, :cond_1

    .line 68
    .line 69
    new-instance v5, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v2, p3, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    const-string v2, ""

    .line 88
    .line 89
    :goto_1
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v2, "\u81ea\u5efa\u6587\u4ef6\u5939 \u00b7 "

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    iget v2, p3, Lcom/qingying/Folder;->count:I

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    goto :goto_2

    .line 110
    :cond_2
    iget-object v1, p3, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 111
    .line 112
    if-eqz v1, :cond_3

    .line 113
    .line 114
    iget-object v5, p3, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 115
    .line 116
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_3

    .line 121
    .line 122
    new-instance v1, Ljava/lang/StringBuilder;

    .line 123
    .line 124
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object v2, p3, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    iget v2, p3, Lcom/qingying/Folder;->count:I

    .line 136
    .line 137
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    goto :goto_2

    .line 148
    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 149
    .line 150
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 151
    .line 152
    .line 153
    iget v2, p3, Lcom/qingying/Folder;->count:I

    .line 154
    .line 155
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    :goto_2
    const-string v2, "__history__"

    .line 166
    .line 167
    iget-object v3, p3, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-eqz v2, :cond_4

    .line 174
    .line 175
    iget v2, p3, Lcom/qingying/Folder;->count:I

    .line 176
    .line 177
    if-nez v2, :cond_4

    .line 178
    .line 179
    const-string v1, "\u6682\u65e0\u8bb0\u5f55\uff0c\u64ad\u653e\u89c6\u9891\u540e\u81ea\u52a8\u4fdd\u5b58"

    .line 180
    .line 181
    :cond_4
    iget v2, p3, Lcom/qingying/Folder;->subfolders:I

    .line 182
    .line 183
    if-lez v2, :cond_5

    .line 184
    .line 185
    new-instance v2, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    iget v1, p3, Lcom/qingying/Folder;->subfolders:I

    .line 197
    .line 198
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    const-string v1, " \u4e2a\u5b50\u6587\u4ef6\u5939"

    .line 202
    .line 203
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    :cond_5
    iget-wide v2, p3, Lcom/qingying/Folder;->totalMs:J

    .line 211
    .line 212
    const-wide/16 v5, 0x0

    .line 213
    .line 214
    cmp-long v2, v2, v5

    .line 215
    .line 216
    if-lez v2, :cond_6

    .line 217
    .line 218
    new-instance v2, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    iget-wide v3, p3, Lcom/qingying/Folder;->totalMs:J

    .line 230
    .line 231
    invoke-static {v3, v4}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    :cond_6
    sget v2, Lcom/qingying/R$id;->meta:I

    .line 243
    .line 244
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    check-cast v2, Landroid/widget/TextView;

    .line 249
    .line 250
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 251
    .line 252
    .line 253
    sget v1, Lcom/qingying/R$id;->pin:I

    .line 254
    .line 255
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    iget-object v2, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 260
    .line 261
    invoke-static {v2, p3}, Lcom/qingying/MainActivity;->access$200(Lcom/qingying/MainActivity;Lcom/qingying/Folder;)Z

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    const/16 v3, 0x8

    .line 266
    .line 267
    if-nez v2, :cond_7

    .line 268
    .line 269
    iget-object v2, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 270
    .line 271
    iget-object v4, p3, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 272
    .line 273
    invoke-static {v2, v4}, Lcom/qingying/PinnedFolders;->isPinned(Landroid/content/Context;Ljava/lang/String;)Z

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    if-eqz v2, :cond_7

    .line 278
    .line 279
    move v2, v0

    .line 280
    goto :goto_3

    .line 281
    :cond_7
    move v2, v3

    .line 282
    :goto_3
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 283
    .line 284
    .line 285
    sget v1, Lcom/qingying/R$id;->more:I

    .line 286
    .line 287
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    check-cast v1, Landroid/widget/TextView;

    .line 292
    .line 293
    iget-object v2, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 294
    .line 295
    invoke-static {v2, p3}, Lcom/qingying/MainActivity;->access$200(Lcom/qingying/MainActivity;Lcom/qingying/Folder;)Z

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    const/4 v4, 0x0

    .line 300
    if-eqz v2, :cond_8

    .line 301
    .line 302
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 306
    .line 307
    .line 308
    goto :goto_4

    .line 309
    :cond_8
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 310
    .line 311
    .line 312
    new-instance v2, Lcom/qingying/p;

    .line 313
    .line 314
    const/4 v3, 0x0

    .line 315
    invoke-direct {v2, p0, p3, v3}, Lcom/qingying/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 319
    .line 320
    .line 321
    :goto_4
    iget-wide v1, p3, Lcom/qingying/Folder;->coverId:J

    .line 322
    .line 323
    cmp-long v1, v1, v5

    .line 324
    .line 325
    if-lez v1, :cond_9

    .line 326
    .line 327
    iget-object v1, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 328
    .line 329
    sget v2, Lcom/qingying/R$id;->thumb:I

    .line 330
    .line 331
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 332
    .line 333
    .line 334
    move-result-object v2

    .line 335
    check-cast v2, Landroid/widget/ImageView;

    .line 336
    .line 337
    iget-wide v5, p3, Lcom/qingying/Folder;->coverId:J

    .line 338
    .line 339
    invoke-static {v1, v2, v5, v6}, Lcom/qingying/ThumbLoader;->load(Landroid/content/Context;Landroid/widget/ImageView;J)V

    .line 340
    .line 341
    .line 342
    goto :goto_5

    .line 343
    :cond_9
    sget p3, Lcom/qingying/R$id;->thumb:I

    .line 344
    .line 345
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 346
    .line 347
    .line 348
    move-result-object p3

    .line 349
    invoke-virtual {p3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 350
    .line 351
    .line 352
    sget p3, Lcom/qingying/R$id;->thumb:I

    .line 353
    .line 354
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 355
    .line 356
    .line 357
    move-result-object p3

    .line 358
    check-cast p3, Landroid/widget/ImageView;

    .line 359
    .line 360
    sget v1, Lcom/qingying/R$drawable;->ic_video:I

    .line 361
    .line 362
    invoke-virtual {p3, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 363
    .line 364
    .line 365
    :goto_5
    sget p3, Lcom/qingying/R$id;->card:I

    .line 366
    .line 367
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 368
    .line 369
    .line 370
    move-result-object p3

    .line 371
    iget-object v1, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 372
    .line 373
    invoke-static {v1}, Lcom/qingying/MainActivity;->access$300(Lcom/qingying/MainActivity;)Z

    .line 374
    .line 375
    .line 376
    move-result v1

    .line 377
    if-eqz v1, :cond_b

    .line 378
    .line 379
    iget-object v1, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 380
    .line 381
    invoke-static {v1, p1}, Lcom/qingying/MainActivity;->access$400(Lcom/qingying/MainActivity;I)F

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    invoke-virtual {p2, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 386
    .line 387
    .line 388
    iget-object v1, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 389
    .line 390
    invoke-static {v1}, Lcom/qingying/MainActivity;->access$500(Lcom/qingying/MainActivity;)I

    .line 391
    .line 392
    .line 393
    move-result v1

    .line 394
    if-ne p1, v1, :cond_a

    .line 395
    .line 396
    const/4 v0, 0x4

    .line 397
    :cond_a
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 398
    .line 399
    .line 400
    if-eqz p3, :cond_c

    .line 401
    .line 402
    iget-object v0, p0, Lcom/qingying/MainActivity$FolderAdapter;->this$0:Lcom/qingying/MainActivity;

    .line 403
    .line 404
    invoke-static {v0}, Lcom/qingying/MainActivity;->access$600(Lcom/qingying/MainActivity;)I

    .line 405
    .line 406
    .line 407
    move-result v0

    .line 408
    if-eq p1, v0, :cond_c

    .line 409
    .line 410
    invoke-virtual {p3, v4}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 411
    .line 412
    .line 413
    return-object p2

    .line 414
    :cond_b
    const/4 p1, 0x0

    .line 415
    invoke-virtual {p2, p1}, Landroid/view/View;->setTranslationY(F)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {p2, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 419
    .line 420
    .line 421
    const/high16 p1, 0x3f800000    # 1.0f

    .line 422
    .line 423
    invoke-virtual {p2, p1}, Landroid/view/View;->setScaleX(F)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {p2, p1}, Landroid/view/View;->setScaleY(F)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {p2, p1}, Landroid/view/View;->setAlpha(F)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 433
    .line 434
    .line 435
    if-eqz p3, :cond_c

    .line 436
    .line 437
    invoke-virtual {p3, v4}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 438
    .line 439
    .line 440
    :cond_c
    return-object p2
.end method
