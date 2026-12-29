.class public Lcom/qingying/VideoListActivity;
.super Landroid/app/Activity;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qingying/VideoListActivity$VideoAdapter;
    }
.end annotation


# instance fields
.field private adapter:Lcom/qingying/VideoListActivity$VideoAdapter;

.field private addBtn:Landroid/widget/TextView;

.field private bucketId:Ljava/lang/String;

.field private childrenHeader:Landroid/widget/LinearLayout;

.field private countView:Landroid/widget/TextView;

.field private customId:Ljava/lang/String;

.field private customMode:Z

.field private emptyText:Landroid/widget/TextView;

.field private final executor:Ljava/util/concurrent/ExecutorService;

.field private folderTitle:Ljava/lang/String;

.field private final videos:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/qingying/Video;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/qingying/VideoListActivity;->videos:Ljava/util/List;

    .line 10
    .line 11
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/qingying/VideoListActivity;->executor:Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    const-string v0, ""

    .line 18
    .line 19
    iput-object v0, p0, Lcom/qingying/VideoListActivity;->customId:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method

.method public static synthetic a(Lcom/qingying/VideoListActivity;Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/VideoListActivity;->lambda$loadVideos$4(Ljava/util/List;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/qingying/VideoListActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/qingying/VideoListActivity;->videos:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/qingying/VideoListActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qingying/VideoListActivity;->lambda$showChildFolderMenu$9(Ljava/util/List;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/qingying/VideoListActivity;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qingying/VideoListActivity;->lambda$confirmDeleteChildFolder$11(Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private childFoldersOf(Ljava/lang/String;)Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/qingying/Folder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/qingying/FolderParents;->map(Landroid/content/Context;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x1

    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/lang/String;

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    move v1, v3

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v1, 0x0

    .line 37
    :goto_0
    new-instance v2, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    return-object v2

    .line 45
    :cond_2
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 46
    .line 47
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-static {p0}, Lcom/qingying/VideoStore;->effectiveFolders(Landroid/content/Context;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_4

    .line 63
    .line 64
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Lcom/qingying/Folder;

    .line 69
    .line 70
    new-instance v6, Lcom/qingying/Folder;

    .line 71
    .line 72
    invoke-direct {v6}, Lcom/qingying/Folder;-><init>()V

    .line 73
    .line 74
    .line 75
    iget-object v7, v5, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 76
    .line 77
    iput-object v7, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v7, v5, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 80
    .line 81
    iput-object v7, v6, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v7, v5, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {p0, v7}, Lcom/qingying/FolderNames;->get(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-eqz v8, :cond_3

    .line 94
    .line 95
    iget-object v7, v5, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 96
    .line 97
    :cond_3
    iput-object v7, v6, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 98
    .line 99
    iget v7, v5, Lcom/qingying/Folder;->count:I

    .line 100
    .line 101
    iput v7, v6, Lcom/qingying/Folder;->count:I

    .line 102
    .line 103
    iget-wide v7, v5, Lcom/qingying/Folder;->totalMs:J

    .line 104
    .line 105
    iput-wide v7, v6, Lcom/qingying/Folder;->totalMs:J

    .line 106
    .line 107
    iget-wide v7, v5, Lcom/qingying/Folder;->coverId:J

    .line 108
    .line 109
    iput-wide v7, v6, Lcom/qingying/Folder;->coverId:J

    .line 110
    .line 111
    iget-object v5, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 112
    .line 113
    invoke-interface {v1, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_4
    invoke-static {p0}, Lcom/qingying/CustomFolders;->list(Landroid/content/Context;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v4

    .line 121
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v5

    .line 129
    if-eqz v5, :cond_9

    .line 130
    .line 131
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    check-cast v5, Lcom/qingying/CustomFolders$CustomFolder;

    .line 136
    .line 137
    new-instance v6, Lcom/qingying/Folder;

    .line 138
    .line 139
    invoke-direct {v6}, Lcom/qingying/Folder;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v5}, Lcom/qingying/CustomFolders$CustomFolder;->bucketId()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    iput-object v7, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 147
    .line 148
    iget-object v8, v5, Lcom/qingying/CustomFolders$CustomFolder;->name:Ljava/lang/String;

    .line 149
    .line 150
    iput-object v8, v6, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 151
    .line 152
    invoke-static {p0, v7}, Lcom/qingying/FolderNames;->get(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    if-eqz v8, :cond_5

    .line 161
    .line 162
    iget-object v7, v5, Lcom/qingying/CustomFolders$CustomFolder;->name:Ljava/lang/String;

    .line 163
    .line 164
    :cond_5
    iput-object v7, v6, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 165
    .line 166
    iput-boolean v3, v6, Lcom/qingying/Folder;->custom:Z

    .line 167
    .line 168
    const-wide/16 v7, -0x1

    .line 169
    .line 170
    iput-wide v7, v6, Lcom/qingying/Folder;->coverId:J

    .line 171
    .line 172
    iget-object v5, v5, Lcom/qingying/CustomFolders$CustomFolder;->videoIds:Ljava/util/List;

    .line 173
    .line 174
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    :catch_0
    :cond_6
    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 179
    .line 180
    .line 181
    move-result v7

    .line 182
    if-eqz v7, :cond_8

    .line 183
    .line 184
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v7

    .line 188
    check-cast v7, Ljava/lang/String;

    .line 189
    .line 190
    :try_start_0
    invoke-static {v7}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 191
    .line 192
    .line 193
    move-result-wide v7

    .line 194
    invoke-static {p0, v7, v8}, Lcom/qingying/VideoFolders;->targetOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v9

    .line 198
    if-eqz v9, :cond_7

    .line 199
    .line 200
    iget-object v10, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 201
    .line 202
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v9

    .line 206
    if-nez v9, :cond_7

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_7
    iget v9, v6, Lcom/qingying/Folder;->count:I

    .line 210
    .line 211
    add-int/2addr v9, v3

    .line 212
    iput v9, v6, Lcom/qingying/Folder;->count:I

    .line 213
    .line 214
    iget-wide v9, v6, Lcom/qingying/Folder;->coverId:J

    .line 215
    .line 216
    const-wide/16 v11, 0x0

    .line 217
    .line 218
    cmp-long v9, v9, v11

    .line 219
    .line 220
    if-gtz v9, :cond_6

    .line 221
    .line 222
    iput-wide v7, v6, Lcom/qingying/Folder;->coverId:J
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 223
    .line 224
    goto :goto_3

    .line 225
    :cond_8
    iget-object v5, v6, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 226
    .line 227
    invoke-interface {v1, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    goto :goto_2

    .line 231
    :cond_9
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    :cond_a
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 240
    .line 241
    .line 242
    move-result v5

    .line 243
    if-eqz v5, :cond_b

    .line 244
    .line 245
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    check-cast v5, Lcom/qingying/Folder;

    .line 250
    .line 251
    iget-object v6, v5, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 252
    .line 253
    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    check-cast v6, Ljava/lang/String;

    .line 258
    .line 259
    if-eqz p1, :cond_a

    .line 260
    .line 261
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v6

    .line 265
    if-eqz v6, :cond_a

    .line 266
    .line 267
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    goto :goto_4

    .line 271
    :cond_b
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    :cond_c
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 280
    .line 281
    .line 282
    move-result v4

    .line 283
    if-eqz v4, :cond_d

    .line 284
    .line 285
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v4

    .line 289
    check-cast v4, Lcom/qingying/Folder;

    .line 290
    .line 291
    iget-object v4, v4, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 292
    .line 293
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v4

    .line 297
    check-cast v4, Ljava/lang/String;

    .line 298
    .line 299
    if-eqz v4, :cond_c

    .line 300
    .line 301
    invoke-virtual {v1, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    check-cast v4, Lcom/qingying/Folder;

    .line 306
    .line 307
    if-eqz v4, :cond_c

    .line 308
    .line 309
    iget v5, v4, Lcom/qingying/Folder;->subfolders:I

    .line 310
    .line 311
    add-int/2addr v5, v3

    .line 312
    iput v5, v4, Lcom/qingying/Folder;->subfolders:I

    .line 313
    .line 314
    goto :goto_5

    .line 315
    :cond_d
    invoke-static {p0}, Lcom/qingying/FolderOrder;->get(Landroid/content/Context;)Ljava/util/List;

    .line 316
    .line 317
    .line 318
    move-result-object p1

    .line 319
    new-instance v0, Lcom/qingying/r0;

    .line 320
    .line 321
    invoke-direct {v0, p1}, Lcom/qingying/r0;-><init>(Ljava/util/List;)V

    .line 322
    .line 323
    .line 324
    invoke-static {v0}, Ljava/util/Comparator;->comparingInt(Ljava/util/function/ToIntFunction;)Ljava/util/Comparator;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->sort(Ljava/util/Comparator;)V

    .line 329
    .line 330
    .line 331
    return-object v2
.end method

.method private confirmDeleteChildFolder(Lcom/qingying/Folder;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "\u5220\u9664\u6587\u4ef6\u5939"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v2, "\u786e\u5b9a\u5220\u9664\u81ea\u5efa\u6587\u4ef6\u5939\u300c"

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v2, p1, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, "\u300d\u5417\uff1f\u5176\u4e2d\u7684\u5b50\u6587\u4ef6\u5939\u4f1a\u79fb\u5230\u9876\u5c42\uff0c\u4e0d\u4f1a\u5220\u9664\u624b\u673a\u91cc\u7684\u89c6\u9891\u3002"

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Lcom/qingying/u0;

    .line 38
    .line 39
    invoke-direct {v1, p0, p1}, Lcom/qingying/u0;-><init>(Lcom/qingying/VideoListActivity;Lcom/qingying/Folder;)V

    .line 40
    .line 41
    .line 42
    const-string p1, "\u5220\u9664"

    .line 43
    .line 44
    invoke-virtual {v0, p1, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const-string v0, "\u53d6\u6d88"

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public static synthetic d(Ljava/util/List;Lcom/qingying/Folder;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/qingying/VideoListActivity;->lambda$childFoldersOf$6(Ljava/util/List;Lcom/qingying/Folder;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private dp(I)I
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 11
    .line 12
    mul-float/2addr p1, v0

    .line 13
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public static synthetic e(Lcom/qingying/VideoListActivity;Lcom/qingying/Folder;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/VideoListActivity;->lambda$renderChildren$7(Lcom/qingying/Folder;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/qingying/VideoListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->lambda$loadVideos$5()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lcom/qingying/VideoListActivity;Landroid/widget/ListView;Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/qingying/VideoListActivity;->lambda$onCreate$3(Landroid/widget/ListView;Landroid/widget/AdapterView;Landroid/view/View;IJ)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic h(Lcom/qingying/VideoListActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/VideoListActivity;->lambda$onCreate$1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Lcom/qingying/VideoListActivity;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/VideoListActivity;->lambda$showNewFolderThenMove$20(Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/VideoListActivity;->lambda$showAddVideosDialog$14(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Lcom/qingying/VideoListActivity;Landroid/widget/EditText;Landroid/app/AlertDialog;Lcom/qingying/Video;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qingying/VideoListActivity;->lambda$showNewFolderThenMove$21(Landroid/widget/EditText;Landroid/app/AlertDialog;Lcom/qingying/Video;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/qingying/VideoListActivity;Lcom/qingying/Folder;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/qingying/VideoListActivity;->lambda$renderChildren$8(Lcom/qingying/Folder;Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static synthetic lambda$childFoldersOf$6(Ljava/util/List;Lcom/qingying/Folder;)I
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-gez p0, :cond_0

    .line 8
    .line 9
    const p0, 0x7fffffff

    .line 10
    .line 11
    .line 12
    :cond_0
    return p0
.end method

.method private synthetic lambda$confirmDeleteChildFolder$11(Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    iget-object p2, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/qingying/CustomFolders;->idOf(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p0, p2}, Lcom/qingying/CustomFolders;->delete(Landroid/content/Context;Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    iget-object p2, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {p0, p2}, Lcom/qingying/FolderOrder;->remove(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p0, p2}, Lcom/qingying/FolderParents;->deleteFolder(Landroid/content/Context;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p2, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 21
    .line 22
    const/4 p3, 0x0

    .line 23
    invoke-static {p0, p2, p3}, Lcom/qingying/FolderNames;->set(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p2, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    const-string p3, "\u5df2\u5220\u9664\u6587\u4ef6\u5939\u300c"

    .line 29
    .line 30
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p1, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p1, "\u300d"

    .line 39
    .line 40
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const/4 p2, 0x0

    .line 48
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 53
    .line 54
    .line 55
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->loadVideos()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method private synthetic lambda$loadVideos$4(Ljava/util/List;Ljava/util/List;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->videos:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/qingying/VideoListActivity;->renderChildren(Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->videos:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Lcom/qingying/VideoListActivity;->adapter:Lcom/qingying/VideoListActivity$VideoAdapter;

    .line 15
    .line 16
    invoke-virtual {p2}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 17
    .line 18
    .line 19
    iget-object p2, p0, Lcom/qingying/VideoListActivity;->countView:Landroid/widget/TextView;

    .line 20
    .line 21
    new-instance v0, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lcom/qingying/VideoListActivity;->videos:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, " \u4e2a\u89c6\u9891"

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    const-string v1, ""

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v2, " \u00b7 "

    .line 52
    .line 53
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v2, " \u4e2a\u5b50\u6587\u4ef6\u5939"

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    iget-object p2, p0, Lcom/qingying/VideoListActivity;->emptyText:Landroid/widget/TextView;

    .line 83
    .line 84
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->videos:Ljava/util/List;

    .line 85
    .line 86
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_1

    .line 91
    .line 92
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_1

    .line 97
    .line 98
    const/4 p1, 0x0

    .line 99
    goto :goto_1

    .line 100
    :cond_1
    const/16 p1, 0x8

    .line 101
    .line 102
    :goto_1
    invoke-virtual {p2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method private synthetic lambda$loadVideos$5()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/qingying/VideoStore;->queryVideos(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0, v1}, Lcom/qingying/VideoListActivity;->childFoldersOf(Ljava/lang/String;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Lcom/qingying/j0;

    .line 14
    .line 15
    const/4 v3, 0x2

    .line 16
    invoke-direct {v2, p0, v1, v0, v3}, Lcom/qingying/j0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private synthetic lambda$onCreate$0(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->showAddVideosDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onCreate$2(Landroid/widget/ListView;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sub-int/2addr p4, p1

    .line 6
    if-ltz p4, :cond_2

    .line 7
    .line 8
    iget-object p1, p0, Lcom/qingying/VideoListActivity;->videos:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-lt p4, p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/qingying/VideoListActivity;->videos:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/qingying/Video;

    .line 24
    .line 25
    new-instance p2, Landroid/content/Intent;

    .line 26
    .line 27
    const-class p3, Lcom/qingying/PlayerActivity;

    .line 28
    .line 29
    invoke-direct {p2, p0, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 30
    .line 31
    .line 32
    const-string p3, "id"

    .line 33
    .line 34
    iget-wide p4, p1, Lcom/qingying/Video;->id:J

    .line 35
    .line 36
    invoke-virtual {p2, p3, p4, p5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    const-string p3, "name"

    .line 40
    .line 41
    iget-object p4, p1, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p2, p3, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 44
    .line 45
    .line 46
    const-string p3, "bucketId"

    .line 47
    .line 48
    iget-object p4, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p2, p3, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    const-string p3, "__history__"

    .line 54
    .line 55
    iget-object p4, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    if-eqz p3, :cond_1

    .line 62
    .line 63
    iget-wide p3, p1, Lcom/qingying/Video;->id:J

    .line 64
    .line 65
    invoke-static {p0, p3, p4}, Lcom/qingying/PlayHistoryStore;->position(Landroid/content/Context;J)J

    .line 66
    .line 67
    .line 68
    move-result-wide p3

    .line 69
    const-string p1, "startMs"

    .line 70
    .line 71
    invoke-virtual {p2, p1, p3, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 72
    .line 73
    .line 74
    :cond_1
    invoke-virtual {p0, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    :goto_0
    return-void
.end method

.method private synthetic lambda$onCreate$3(Landroid/widget/ListView;Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sub-int/2addr p4, p1

    .line 6
    if-ltz p4, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, Lcom/qingying/VideoListActivity;->videos:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-lt p4, p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/qingying/VideoListActivity;->videos:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lcom/qingying/Video;

    .line 24
    .line 25
    invoke-direct {p0, p1}, Lcom/qingying/VideoListActivity;->showVideoActions(Lcom/qingying/Video;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 31
    return p1
.end method

.method private synthetic lambda$renderChildren$7(Lcom/qingying/Folder;Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance p2, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v0, Lcom/qingying/VideoListActivity;

    .line 4
    .line 5
    invoke-direct {p2, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "bucketId"

    .line 9
    .line 10
    iget-object v1, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p2, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    const-string v0, "bucketName"

    .line 16
    .line 17
    iget-object p1, p1, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p2, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private synthetic lambda$renderChildren$8(Lcom/qingying/Folder;Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/VideoListActivity;->showChildFolderMenu(Lcom/qingying/Folder;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    return p1
.end method

.method private static synthetic lambda$showAddVideosDialog$12([ZLandroid/content/DialogInterface;IZ)V
    .locals 0

    .line 1
    aput-boolean p3, p0, p2

    .line 2
    .line 3
    return-void
.end method

.method private synthetic lambda$showAddVideosDialog$13([ZLjava/util/List;Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    new-instance p3, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p4, 0x0

    .line 7
    move v0, p4

    .line 8
    :goto_0
    array-length v1, p1

    .line 9
    if-ge v0, v1, :cond_1

    .line 10
    .line 11
    aget-boolean v1, p1, v0

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/qingying/Video;

    .line 20
    .line 21
    iget-wide v1, v1, Lcom/qingying/Video;->id:J

    .line 22
    .line 23
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    const-string p1, "\u8fd8\u6ca1\u6709\u9009\u62e9\u89c6\u9891"

    .line 40
    .line 41
    invoke-static {p0, p1, p4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_2
    iget-object p1, p0, Lcom/qingying/VideoListActivity;->customId:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {p0, p1, p3}, Lcom/qingying/CustomFolders;->addVideos(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_3

    .line 56
    .line 57
    new-instance p1, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string p2, "\u5df2\u6dfb\u52a0 "

    .line 60
    .line 61
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p2, " \u4e2a\u89c6\u9891"

    .line 72
    .line 73
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-static {p0, p1, p4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 85
    .line 86
    .line 87
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->loadVideos()V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_3
    const-string p1, "\u6240\u9009\u89c6\u9891\u5df2\u5728\u6587\u4ef6\u5939\u4e2d"

    .line 92
    .line 93
    invoke-static {p0, p1, p4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method private synthetic lambda$showAddVideosDialog$14(Ljava/util/List;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance p1, Landroid/app/AlertDialog$Builder;

    .line 16
    .line 17
    invoke-direct {p1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "\u6ca1\u6709\u53ef\u6dfb\u52a0\u7684\u89c6\u9891"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string v0, "\u624b\u673a\u91cc\u7684\u89c6\u9891\u90fd\u5df2\u7ecf\u5728\u8fd9\u4e2a\u6587\u4ef6\u5939\u4e2d\uff0c\u6216\u6682\u672a\u627e\u5230\u672c\u5730\u89c6\u9891\u3002"

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v0, "\u77e5\u9053\u4e86"

    .line 33
    .line 34
    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    new-array v0, v0, [Ljava/lang/String;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-ge v2, v3, :cond_4

    .line 54
    .line 55
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Lcom/qingying/Video;

    .line 60
    .line 61
    iget-object v4, v3, Lcom/qingying/Video;->folderName:Ljava/lang/String;

    .line 62
    .line 63
    if-eqz v4, :cond_3

    .line 64
    .line 65
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_2

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    new-instance v4, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    const-string v5, "["

    .line 75
    .line 76
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v5, v3, Lcom/qingying/Video;->folderName:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v5, "] "

    .line 85
    .line 86
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    :goto_1
    const-string v4, ""

    .line 95
    .line 96
    :goto_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget-object v3, v3, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 105
    .line 106
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    aput-object v3, v0, v2

    .line 114
    .line 115
    add-int/lit8 v2, v2, 0x1

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_4
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    new-array v2, v2, [Z

    .line 123
    .line 124
    new-instance v3, Landroid/app/AlertDialog$Builder;

    .line 125
    .line 126
    invoke-direct {v3, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 127
    .line 128
    .line 129
    new-instance v4, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    const-string v5, "\u6dfb\u52a0\u89c6\u9891\u5230\u300c"

    .line 132
    .line 133
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    iget-object v5, p0, Lcom/qingying/VideoListActivity;->folderTitle:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v5, "\u300d"

    .line 142
    .line 143
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-virtual {v3, v4}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    new-instance v4, Lcom/qingying/t0;

    .line 155
    .line 156
    invoke-direct {v4, v2}, Lcom/qingying/t0;-><init>([Z)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3, v0, v2, v4}, Landroid/app/AlertDialog$Builder;->setMultiChoiceItems([Ljava/lang/CharSequence;[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroid/app/AlertDialog$Builder;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    new-instance v3, Lcom/qingying/d;

    .line 164
    .line 165
    const/4 v4, 0x5

    .line 166
    invoke-direct {v3, p0, v2, p1, v4}, Lcom/qingying/d;-><init>(Landroid/app/Activity;Ljava/io/Serializable;Ljava/lang/Object;I)V

    .line 167
    .line 168
    .line 169
    const-string p1, "\u6dfb\u52a0"

    .line 170
    .line 171
    invoke-virtual {v0, p1, v3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    const-string v0, "\u53d6\u6d88"

    .line 176
    .line 177
    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 182
    .line 183
    .line 184
    return-void
.end method

.method private synthetic lambda$showAddVideosDialog$15()V
    .locals 6

    .line 1
    invoke-static {p0}, Lcom/qingying/VideoStore;->queryAllVideos(Landroid/content/Context;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {p0, v2}, Lcom/qingying/CustomFolders;->find(Landroid/content/Context;Ljava/lang/String;)Lcom/qingying/CustomFolders$CustomFolder;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    iget-object v2, v2, Lcom/qingying/CustomFolders$CustomFolder;->videoIds:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v1, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Lcom/qingying/Video;

    .line 43
    .line 44
    iget-wide v4, v3, Lcom/qingying/Video;->id:J

    .line 45
    .line 46
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v1, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-nez v4, :cond_1

    .line 55
    .line 56
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    new-instance v0, Lcom/qingying/p0;

    .line 61
    .line 62
    const/4 v1, 0x2

    .line 63
    invoke-direct {v0, p0, v2, v1}, Lcom/qingying/p0;-><init>(Landroid/app/Activity;Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method private synthetic lambda$showChildFolderMenu$9(Ljava/util/List;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 p3, 0x0

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {p0, p1}, Lcom/qingying/FolderParents;->clear(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance p1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string p4, "\u5df2\u628a\u300c"

    .line 22
    .line 23
    invoke-direct {p1, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p2, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p2, "\u300d\u79fb\u51fa\u5230\u9876\u5c42"

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p0, p1, p3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 45
    .line 46
    .line 47
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->loadVideos()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_0
    const/4 p4, 0x1

    .line 52
    if-ne p1, p4, :cond_1

    .line 53
    .line 54
    invoke-direct {p0, p2}, Lcom/qingying/VideoListActivity;->showChildRenameDialog(Lcom/qingying/Folder;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    const/4 p4, 0x2

    .line 59
    if-ne p1, p4, :cond_2

    .line 60
    .line 61
    iget-object p1, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 62
    .line 63
    const/4 p2, 0x0

    .line 64
    invoke-static {p0, p1, p2}, Lcom/qingying/FolderNames;->set(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string p1, "\u5df2\u6062\u590d\u539f\u6587\u4ef6\u5939\u540d"

    .line 68
    .line 69
    invoke-static {p0, p1, p3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 74
    .line 75
    .line 76
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->loadVideos()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_2
    const/4 p3, 0x3

    .line 81
    if-ne p1, p3, :cond_3

    .line 82
    .line 83
    invoke-direct {p0, p2}, Lcom/qingying/VideoListActivity;->confirmDeleteChildFolder(Lcom/qingying/Folder;)V

    .line 84
    .line 85
    .line 86
    :cond_3
    return-void
.end method

.method private synthetic lambda$showChildRenameDialog$10(Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    const-string v0, "\\s+"

    .line 10
    .line 11
    const-string v1, " "

    .line 12
    .line 13
    invoke-virtual {p4, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    invoke-virtual {p4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const-string p2, "\u540d\u79f0\u4e0d\u80fd\u4e3a\u7a7a"

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/16 v1, 0x18

    .line 38
    .line 39
    if-le v0, v1, :cond_1

    .line 40
    .line 41
    const-string p2, "\u540d\u79f0\u6700\u591a 24 \u4e2a\u5b57"

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    iget-object p1, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {p0, p1, p4}, Lcom/qingying/FolderNames;->set(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p3}, Landroid/app/Dialog;->dismiss()V

    .line 53
    .line 54
    .line 55
    new-instance p1, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string p2, "\u5df2\u91cd\u547d\u540d\u4e3a\u300c"

    .line 58
    .line 59
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string p2, "\u300d"

    .line 66
    .line 67
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const/4 p2, 0x0

    .line 75
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 80
    .line 81
    .line 82
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->loadVideos()V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method private synthetic lambda$showMoveDialog$17(Ljava/util/List;Lcom/qingying/Video;Ljava/util/List;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    add-int/lit8 p1, p1, -0x1

    .line 6
    .line 7
    if-ne p5, p1, :cond_0

    .line 8
    .line 9
    invoke-direct {p0, p2}, Lcom/qingying/VideoListActivity;->showNewFolderThenMove(Lcom/qingying/Video;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-interface {p3, p5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/qingying/Folder;

    .line 18
    .line 19
    invoke-direct {p0, p2, p1}, Lcom/qingying/VideoListActivity;->moveVideo(Lcom/qingying/Video;Lcom/qingying/Folder;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private synthetic lambda$showMoveDialog$18(Ljava/util/List;Lcom/qingying/Video;Ljava/util/List;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 11
    .line 12
    .line 13
    const-string p1, "\uff0b \u65b0\u5efa\u6587\u4ef6\u5939\u2026"

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    new-instance p1, Landroid/app/AlertDialog$Builder;

    .line 19
    .line 20
    invoke-direct {p1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string v2, "\u79fb\u52a8\u300c"

    .line 26
    .line 27
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, p2, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, "\u300d\u5230"

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p1, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/4 v1, 0x0

    .line 49
    new-array v1, v1, [Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, [Ljava/lang/CharSequence;

    .line 56
    .line 57
    new-instance v2, Lcom/qingying/s0;

    .line 58
    .line 59
    invoke-direct {v2, p0, v0, p2, p3}, Lcom/qingying/s0;-><init>(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Video;Ljava/util/List;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v1, v2}, Landroid/app/AlertDialog$Builder;->setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    const-string p2, "\u53d6\u6d88"

    .line 67
    .line 68
    const/4 v0, 0x0

    .line 69
    invoke-virtual {p1, p2, v0}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-eqz p2, :cond_1

    .line 78
    .line 79
    const-string p2, "\u6682\u65f6\u6ca1\u6709\u5176\u4ed6\u6587\u4ef6\u5939\u53ef\u9009\uff0c\u53ef\u4ee5\u65b0\u5efa\u4e00\u4e2a\u6587\u4ef6\u5939\uff0c\u89c6\u9891\u4f1a\u7acb\u5373\u79fb\u8fc7\u53bb\u3002"

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 82
    .line 83
    .line 84
    :cond_1
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method private synthetic lambda$showMoveDialog$19(Lcom/qingying/Video;)V
    .locals 10

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-wide v2, p1, Lcom/qingying/Video;->id:J

    .line 12
    .line 13
    invoke-static {p0, v2, v3}, Lcom/qingying/VideoFolders;->targetOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v2, p1, Lcom/qingying/Video;->bucketId:Ljava/lang/String;

    .line 21
    .line 22
    :goto_0
    invoke-static {p0}, Lcom/qingying/VideoStore;->effectiveFolders(Landroid/content/Context;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    :cond_1
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    const-string v5, " \u4e2a\u89c6\u9891"

    .line 35
    .line 36
    const-string v6, " \u00b7 "

    .line 37
    .line 38
    if-eqz v4, :cond_4

    .line 39
    .line 40
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Lcom/qingying/Folder;

    .line 45
    .line 46
    iget-object v7, v4, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    if-nez v7, :cond_1

    .line 53
    .line 54
    iget-object v7, v4, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v8, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-eqz v7, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    iget-object v7, v4, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {p0, v7}, Lcom/qingying/FolderNames;->get(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    if-eqz v8, :cond_3

    .line 76
    .line 77
    iget-object v7, v4, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 78
    .line 79
    :cond_3
    iput-object v7, v4, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    new-instance v7, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    iget-object v8, v4, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    iget v4, v4, Lcom/qingying/Folder;->count:I

    .line 98
    .line 99
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_4
    invoke-static {p0}, Lcom/qingying/CustomFolders;->list(Landroid/content/Context;)Ljava/util/List;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    :cond_5
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-eqz v4, :cond_8

    .line 126
    .line 127
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    check-cast v4, Lcom/qingying/CustomFolders$CustomFolder;

    .line 132
    .line 133
    invoke-virtual {v4}, Lcom/qingying/CustomFolders$CustomFolder;->bucketId()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v7

    .line 141
    if-nez v7, :cond_5

    .line 142
    .line 143
    invoke-virtual {v4}, Lcom/qingying/CustomFolders$CustomFolder;->bucketId()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    iget-object v8, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 148
    .line 149
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    if-eqz v7, :cond_6

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_6
    new-instance v7, Lcom/qingying/Folder;

    .line 157
    .line 158
    invoke-direct {v7}, Lcom/qingying/Folder;-><init>()V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v4}, Lcom/qingying/CustomFolders$CustomFolder;->bucketId()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v8

    .line 165
    iput-object v8, v7, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 166
    .line 167
    iget-object v9, v4, Lcom/qingying/CustomFolders$CustomFolder;->name:Ljava/lang/String;

    .line 168
    .line 169
    iput-object v9, v7, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 170
    .line 171
    invoke-static {p0, v8}, Lcom/qingying/FolderNames;->get(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 176
    .line 177
    .line 178
    move-result v9

    .line 179
    if-eqz v9, :cond_7

    .line 180
    .line 181
    iget-object v8, v4, Lcom/qingying/CustomFolders$CustomFolder;->name:Ljava/lang/String;

    .line 182
    .line 183
    :cond_7
    iput-object v8, v7, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 184
    .line 185
    const/4 v8, 0x1

    .line 186
    iput-boolean v8, v7, Lcom/qingying/Folder;->custom:Z

    .line 187
    .line 188
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    new-instance v8, Ljava/lang/StringBuilder;

    .line 192
    .line 193
    const-string v9, "\u81ea\u5efa \u00b7 "

    .line 194
    .line 195
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    iget-object v7, v7, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    iget-object v4, v4, Lcom/qingying/CustomFolders$CustomFolder;->videoIds:Ljava/util/List;

    .line 207
    .line 208
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    goto :goto_2

    .line 226
    :cond_8
    new-instance v2, Lcom/qingying/k0;

    .line 227
    .line 228
    invoke-direct {v2, p0, v1, p1, v0}, Lcom/qingying/k0;-><init>(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Video;Ljava/util/ArrayList;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 232
    .line 233
    .line 234
    return-void
.end method

.method private synthetic lambda$showNewFolderThenMove$20(Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    const-class p2, Lcom/qingying/MemberActivity;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$showNewFolderThenMove$21(Landroid/widget/EditText;Landroid/app/AlertDialog;Lcom/qingying/Video;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p4

    .line 9
    const-string v0, "\\s+"

    .line 10
    .line 11
    const-string v1, " "

    .line 12
    .line 13
    invoke-virtual {p4, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    invoke-virtual {p4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p4

    .line 21
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const-string p2, "\u540d\u79f0\u4e0d\u80fd\u4e3a\u7a7a"

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    const/16 v1, 0x18

    .line 38
    .line 39
    if-le v0, v1, :cond_1

    .line 40
    .line 41
    const-string p2, "\u540d\u79f0\u6700\u591a 24 \u4e2a\u5b57"

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setError(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    invoke-static {p0, p4}, Lcom/qingying/CustomFolders;->create(Landroid/content/Context;Ljava/lang/String;)Lcom/qingying/CustomFolders$CustomFolder;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lcom/qingying/CustomFolders$CustomFolder;->bucketId()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p4

    .line 55
    invoke-static {p0, p4}, Lcom/qingying/FolderOrder;->moveToFront(Landroid/content/Context;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    new-instance p4, Lcom/qingying/Folder;

    .line 59
    .line 60
    invoke-direct {p4}, Lcom/qingying/Folder;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/qingying/CustomFolders$CustomFolder;->bucketId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p4, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 68
    .line 69
    iget-object p1, p1, Lcom/qingying/CustomFolders$CustomFolder;->name:Ljava/lang/String;

    .line 70
    .line 71
    iput-object p1, p4, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 72
    .line 73
    iput-object p1, p4, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 74
    .line 75
    const/4 p1, 0x1

    .line 76
    iput-boolean p1, p4, Lcom/qingying/Folder;->custom:Z

    .line 77
    .line 78
    invoke-virtual {p2}, Landroid/app/Dialog;->dismiss()V

    .line 79
    .line 80
    .line 81
    invoke-direct {p0, p3, p4}, Lcom/qingying/VideoListActivity;->moveVideo(Lcom/qingying/Video;Lcom/qingying/Folder;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method private synthetic lambda$showVideoActions$16(Ljava/util/List;Lcom/qingying/Video;Landroid/content/DialogInterface;I)V
    .locals 2

    .line 1
    invoke-interface {p1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const-string p1, "\u628a\u89c6\u9891\u79fb\u52a8\u5230\u5176\u4ed6\u6587\u4ef6\u5939"

    .line 20
    .line 21
    invoke-static {p0, p1}, Lcom/qingying/MemberGate;->show(Landroid/app/Activity;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-direct {p0, p2}, Lcom/qingying/VideoListActivity;->showMoveDialog(Lcom/qingying/Video;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    const/4 p3, 0x1

    .line 30
    const/4 p4, 0x0

    .line 31
    if-ne p1, p3, :cond_3

    .line 32
    .line 33
    iget-object p1, p0, Lcom/qingying/VideoListActivity;->customId:Ljava/lang/String;

    .line 34
    .line 35
    iget-wide v0, p2, Lcom/qingying/Video;->id:J

    .line 36
    .line 37
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    invoke-static {p0, p1, p3}, Lcom/qingying/CustomFolders;->removeVideo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    iget-wide v0, p2, Lcom/qingying/Video;->id:J

    .line 45
    .line 46
    invoke-static {p0, v0, v1}, Lcom/qingying/VideoFolders;->targetOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iget-object p3, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz p3, :cond_2

    .line 53
    .line 54
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    iget-wide v0, p2, Lcom/qingying/Video;->id:J

    .line 61
    .line 62
    invoke-static {p0, v0, v1}, Lcom/qingying/VideoFolders;->clearOverride(Landroid/content/Context;J)V

    .line 63
    .line 64
    .line 65
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    const-string p3, "\u5df2\u79fb\u51fa\u300c"

    .line 68
    .line 69
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object p2, p2, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string p2, "\u300d"

    .line 78
    .line 79
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-static {p0, p1, p4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 91
    .line 92
    .line 93
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->loadVideos()V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_3
    const/4 p3, 0x2

    .line 98
    if-ne p1, p3, :cond_5

    .line 99
    .line 100
    iget-wide v0, p2, Lcom/qingying/Video;->id:J

    .line 101
    .line 102
    invoke-static {p0, v0, v1}, Lcom/qingying/VideoFolders;->targetOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-eqz p1, :cond_4

    .line 107
    .line 108
    const-string p3, "__custom__"

    .line 109
    .line 110
    invoke-virtual {p1, p3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result p3

    .line 114
    if-eqz p3, :cond_4

    .line 115
    .line 116
    invoke-static {p1}, Lcom/qingying/CustomFolders;->idOf(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    iget-wide v0, p2, Lcom/qingying/Video;->id:J

    .line 121
    .line 122
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    invoke-static {p0, p1, p3}, Lcom/qingying/CustomFolders;->removeVideo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    .line 127
    .line 128
    .line 129
    :cond_4
    iget-wide p1, p2, Lcom/qingying/Video;->id:J

    .line 130
    .line 131
    invoke-static {p0, p1, p2}, Lcom/qingying/VideoFolders;->clearOverride(Landroid/content/Context;J)V

    .line 132
    .line 133
    .line 134
    const-string p1, "\u5df2\u6062\u590d\u5230\u539f\u6587\u4ef6\u5939"

    .line 135
    .line 136
    invoke-static {p0, p1, p4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 141
    .line 142
    .line 143
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->loadVideos()V

    .line 144
    .line 145
    .line 146
    :cond_5
    return-void
.end method

.method private loadVideos()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->executor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/qingying/l0;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/qingying/l0;-><init>(Lcom/qingying/VideoListActivity;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic m(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Video;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qingying/VideoListActivity;->lambda$showVideoActions$16(Ljava/util/List;Lcom/qingying/Video;Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private moveVideo(Lcom/qingying/Video;Lcom/qingying/Folder;)V
    .locals 5

    .line 1
    iget-wide v0, p1, Lcom/qingying/Video;->id:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p2, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 8
    .line 9
    const-string v2, "__custom__"

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    iget-wide v3, p1, Lcom/qingying/Video;->id:J

    .line 16
    .line 17
    iget-object p1, p2, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p0, v3, v4, v1, p1}, Lcom/qingying/VideoFolders;->setOverride(Landroid/content/Context;JLjava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/qingying/CustomFolders;->list(Landroid/content/Context;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lcom/qingying/CustomFolders$CustomFolder;

    .line 41
    .line 42
    if-eqz v2, :cond_0

    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/qingying/CustomFolders$CustomFolder;->bucketId()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    iget-object v3, v3, Lcom/qingying/CustomFolders$CustomFolder;->id:Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {p0, v3, v0}, Lcom/qingying/CustomFolders;->removeVideo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    if-eqz v2, :cond_2

    .line 62
    .line 63
    invoke-static {v1}, Lcom/qingying/CustomFolders;->idOf(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {p0, p1, v0}, Lcom/qingying/CustomFolders;->addVideos(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;)Z

    .line 72
    .line 73
    .line 74
    :cond_2
    iget-object p1, p2, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {p0, v1}, Lcom/qingying/FolderNames;->get(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_3

    .line 85
    .line 86
    move-object p1, p2

    .line 87
    :cond_3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    const-string v0, "\u5df2\u79fb\u52a8\u5230\u300c"

    .line 90
    .line 91
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string p1, "\u300d"

    .line 98
    .line 99
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    const/4 p2, 0x0

    .line 107
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 112
    .line 113
    .line 114
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->loadVideos()V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public static synthetic n(Lcom/qingying/VideoListActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/VideoListActivity;->lambda$onCreate$0(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Lcom/qingying/VideoListActivity;Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qingying/VideoListActivity;->lambda$showChildRenameDialog$10(Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(Lcom/qingying/VideoListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->lambda$showAddVideosDialog$15()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic q([ZLandroid/content/DialogInterface;IZ)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/qingying/VideoListActivity;->lambda$showAddVideosDialog$12([ZLandroid/content/DialogInterface;IZ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Lcom/qingying/VideoListActivity;Lcom/qingying/Video;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/qingying/VideoListActivity;->lambda$showMoveDialog$19(Lcom/qingying/Video;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private renderChildren(Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/qingying/Folder;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->childrenHeader:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto/16 :goto_3

    .line 13
    .line 14
    :cond_0
    new-instance v0, Landroid/widget/TextView;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v2, "\u5b50\u6587\u4ef6\u5939 \u00b7 "

    .line 22
    .line 23
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, " \u4e2a"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    const/high16 v1, 0x41400000    # 12.0f

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 48
    .line 49
    .line 50
    const v1, -0x756b5a

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 57
    .line 58
    const/4 v2, -0x2

    .line 59
    invoke-direct {v1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 60
    .line 61
    .line 62
    const/4 v2, 0x6

    .line 63
    invoke-direct {p0, v2}, Lcom/qingying/VideoListActivity;->dp(I)I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    iput v3, v1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 68
    .line 69
    const/4 v3, 0x4

    .line 70
    invoke-direct {p0, v3}, Lcom/qingying/VideoListActivity;->dp(I)I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    iput v3, v1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 75
    .line 76
    invoke-direct {p0, v2}, Lcom/qingying/VideoListActivity;->dp(I)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    iput v2, v1, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 81
    .line 82
    iget-object v2, p0, Lcom/qingying/VideoListActivity;->childrenHeader:Landroid/widget/LinearLayout;

    .line 83
    .line 84
    invoke-virtual {v2, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 85
    .line 86
    .line 87
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_5

    .line 96
    .line 97
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Lcom/qingying/Folder;

    .line 102
    .line 103
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    sget v2, Lcom/qingying/R$layout;->row_folder:I

    .line 108
    .line 109
    iget-object v3, p0, Lcom/qingying/VideoListActivity;->childrenHeader:Landroid/widget/LinearLayout;

    .line 110
    .line 111
    const/4 v4, 0x0

    .line 112
    invoke-virtual {v1, v2, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    sget v2, Lcom/qingying/R$id;->name:I

    .line 117
    .line 118
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    check-cast v2, Landroid/widget/TextView;

    .line 123
    .line 124
    iget-object v3, v0, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 125
    .line 126
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    new-instance v2, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    .line 133
    .line 134
    iget-boolean v3, v0, Lcom/qingying/Folder;->custom:Z

    .line 135
    .line 136
    if-eqz v3, :cond_1

    .line 137
    .line 138
    const-string v3, "\u81ea\u5efa\u6587\u4ef6\u5939 \u00b7 "

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_1
    const-string v3, ""

    .line 142
    .line 143
    :goto_1
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    iget v3, v0, Lcom/qingying/Folder;->count:I

    .line 147
    .line 148
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const-string v3, " \u4e2a\u89c6\u9891"

    .line 152
    .line 153
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    iget v3, v0, Lcom/qingying/Folder;->subfolders:I

    .line 161
    .line 162
    const-string v4, " \u00b7 "

    .line 163
    .line 164
    if-lez v3, :cond_2

    .line 165
    .line 166
    new-instance v3, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    iget v2, v0, Lcom/qingying/Folder;->subfolders:I

    .line 178
    .line 179
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    const-string v2, " \u4e2a\u5b50\u6587\u4ef6\u5939"

    .line 183
    .line 184
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    :cond_2
    iget-wide v5, v0, Lcom/qingying/Folder;->totalMs:J

    .line 192
    .line 193
    const-wide/16 v7, 0x0

    .line 194
    .line 195
    cmp-long v3, v5, v7

    .line 196
    .line 197
    if-lez v3, :cond_3

    .line 198
    .line 199
    new-instance v3, Ljava/lang/StringBuilder;

    .line 200
    .line 201
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    iget-wide v4, v0, Lcom/qingying/Folder;->totalMs:J

    .line 211
    .line 212
    invoke-static {v4, v5}, Lcom/qingying/Fmt;->duration(J)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    :cond_3
    sget v3, Lcom/qingying/R$id;->meta:I

    .line 224
    .line 225
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    check-cast v3, Landroid/widget/TextView;

    .line 230
    .line 231
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 232
    .line 233
    .line 234
    sget v2, Lcom/qingying/R$id;->pin:I

    .line 235
    .line 236
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    const/16 v3, 0x8

    .line 241
    .line 242
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 243
    .line 244
    .line 245
    sget v2, Lcom/qingying/R$id;->more:I

    .line 246
    .line 247
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 252
    .line 253
    .line 254
    iget-wide v2, v0, Lcom/qingying/Folder;->coverId:J

    .line 255
    .line 256
    cmp-long v2, v2, v7

    .line 257
    .line 258
    if-lez v2, :cond_4

    .line 259
    .line 260
    sget v2, Lcom/qingying/R$id;->thumb:I

    .line 261
    .line 262
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    check-cast v2, Landroid/widget/ImageView;

    .line 267
    .line 268
    iget-wide v3, v0, Lcom/qingying/Folder;->coverId:J

    .line 269
    .line 270
    invoke-static {p0, v2, v3, v4}, Lcom/qingying/ThumbLoader;->load(Landroid/content/Context;Landroid/widget/ImageView;J)V

    .line 271
    .line 272
    .line 273
    goto :goto_2

    .line 274
    :cond_4
    sget v2, Lcom/qingying/R$id;->thumb:I

    .line 275
    .line 276
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    const/4 v3, 0x0

    .line 281
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 282
    .line 283
    .line 284
    sget v2, Lcom/qingying/R$id;->thumb:I

    .line 285
    .line 286
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    check-cast v2, Landroid/widget/ImageView;

    .line 291
    .line 292
    sget v3, Lcom/qingying/R$drawable;->ic_video:I

    .line 293
    .line 294
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 295
    .line 296
    .line 297
    :goto_2
    new-instance v2, Lcom/qingying/p;

    .line 298
    .line 299
    const/4 v3, 0x2

    .line 300
    invoke-direct {v2, p0, v0, v3}, Lcom/qingying/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 304
    .line 305
    .line 306
    new-instance v2, Lcom/qingying/q0;

    .line 307
    .line 308
    invoke-direct {v2, p0, v0}, Lcom/qingying/q0;-><init>(Lcom/qingying/VideoListActivity;Lcom/qingying/Folder;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 312
    .line 313
    .line 314
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->childrenHeader:Landroid/widget/LinearLayout;

    .line 315
    .line 316
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 317
    .line 318
    .line 319
    goto/16 :goto_0

    .line 320
    .line 321
    :cond_5
    :goto_3
    return-void
.end method

.method public static synthetic s(Lcom/qingying/VideoListActivity;[ZLjava/util/List;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qingying/VideoListActivity;->lambda$showAddVideosDialog$13([ZLjava/util/List;Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private showAddVideosDialog()V
    .locals 3

    .line 1
    const-string v0, "\u6b63\u5728\u8bfb\u53d6\u89c6\u9891\u5217\u8868\u2026"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->executor:Ljava/util/concurrent/ExecutorService;

    .line 12
    .line 13
    new-instance v1, Lcom/qingying/l0;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v1, p0, v2}, Lcom/qingying/l0;-><init>(Lcom/qingying/VideoListActivity;I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private showChildFolderMenu(Lcom/qingying/Folder;)V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "\u79fb\u51fa\u5230\u9876\u5c42"

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    const-string v3, "\u91cd\u547d\u540d\u6587\u4ef6\u5939"

    .line 25
    .line 26
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    iget-object v3, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p0, v3}, Lcom/qingying/FolderNames;->has(Landroid/content/Context;Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_0

    .line 44
    .line 45
    const-string v3, "\u6062\u590d\u539f\u6587\u4ef6\u5939\u540d"

    .line 46
    .line 47
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    const/4 v3, 0x2

    .line 51
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    :cond_0
    iget-boolean v3, p1, Lcom/qingying/Folder;->custom:Z

    .line 59
    .line 60
    if-eqz v3, :cond_1

    .line 61
    .line 62
    const-string v3, "\u5220\u9664\u6587\u4ef6\u5939"

    .line 63
    .line 64
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    const/4 v3, 0x3

    .line 68
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    :cond_1
    new-instance v3, Landroid/app/AlertDialog$Builder;

    .line 76
    .line 77
    invoke-direct {v3, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 78
    .line 79
    .line 80
    iget-object v4, p1, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v3, v4}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    new-array v2, v2, [Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, [Ljava/lang/CharSequence;

    .line 93
    .line 94
    new-instance v2, Lcom/qingying/d;

    .line 95
    .line 96
    const/4 v4, 0x3

    .line 97
    invoke-direct {v2, p0, v1, p1, v4}, Lcom/qingying/d;-><init>(Landroid/app/Activity;Ljava/io/Serializable;Ljava/lang/Object;I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3, v0, v2}, Landroid/app/AlertDialog$Builder;->setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const-string v0, "\u53d6\u6d88"

    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method private showChildRenameDialog(Lcom/qingying/Folder;)V
    .locals 7

    .line 1
    new-instance v2, Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-direct {v2, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setInputType(I)V

    .line 11
    .line 12
    .line 13
    const-string v0, "\u8f93\u5165\u6587\u4ef6\u5939\u663e\u793a\u540d\u79f0"

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p1, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {p0, v0}, Lcom/qingying/FolderNames;->get(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    iget-object v0, p1, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 31
    .line 32
    :cond_0
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-virtual {v2, v0}, Landroid/widget/EditText;->setSelection(I)V

    .line 44
    .line 45
    .line 46
    new-instance v0, Landroid/widget/FrameLayout;

    .line 47
    .line 48
    invoke-direct {v0, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 49
    .line 50
    .line 51
    const/16 v1, 0x14

    .line 52
    .line 53
    invoke-direct {p0, v1}, Lcom/qingying/VideoListActivity;->dp(I)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    div-int/lit8 v3, v1, 0x3

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-virtual {v0, v1, v3, v1, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 61
    .line 62
    .line 63
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 64
    .line 65
    const/4 v3, -0x2

    .line 66
    const/4 v4, -0x1

    .line 67
    invoke-direct {v1, v4, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 71
    .line 72
    .line 73
    new-instance v1, Landroid/app/AlertDialog$Builder;

    .line 74
    .line 75
    invoke-direct {v1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 76
    .line 77
    .line 78
    const-string v3, "\u91cd\u547d\u540d\u6587\u4ef6\u5939"

    .line 79
    .line 80
    invoke-virtual {v1, v3}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    const-string v3, "\u4ec5\u4fee\u6539\u8f7b\u5f71\u5185\u7684\u663e\u793a\u540d\u79f0\uff0c\u4e0d\u4f1a\u6539\u52a8\u624b\u673a\u91cc\u7684\u771f\u5b9e\u6587\u4ef6\u5939\u3002"

    .line 85
    .line 86
    invoke-virtual {v1, v3}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-string v1, "\u4fdd\u5b58"

    .line 95
    .line 96
    const/4 v3, 0x0

    .line 97
    invoke-virtual {v0, v1, v3}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    const-string v1, "\u53d6\u6d88"

    .line 102
    .line 103
    invoke-virtual {v0, v1, v3}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v4}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    move-object v4, v0

    .line 119
    new-instance v0, Lcom/qingying/i;

    .line 120
    .line 121
    const/4 v5, 0x2

    .line 122
    move-object v1, p0

    .line 123
    move-object v3, p1

    .line 124
    invoke-direct/range {v0 .. v5}, Lcom/qingying/i;-><init>(Landroid/app/Activity;Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v6, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 128
    .line 129
    .line 130
    return-void
.end method

.method private showMoveDialog(Lcom/qingying/Video;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->executor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lcom/qingying/p0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, v2}, Lcom/qingying/p0;-><init>(Landroid/app/Activity;Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private showNewFolderThenMove(Lcom/qingying/Video;)V
    .locals 8

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->customFolderLimitReached(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "\u53d6\u6d88"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance p1, Landroid/app/AlertDialog$Builder;

    .line 11
    .line 12
    invoke-direct {p1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "\u81ea\u5efa\u6587\u4ef6\u5939\u5df2\u6ee1"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, Lcom/qingying/MemberStore;->limitMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    new-instance v0, Lcom/qingying/s;

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    invoke-direct {v0, p0, v3}, Lcom/qingying/s;-><init>(Landroid/app/Activity;I)V

    .line 33
    .line 34
    .line 35
    const-string v3, "\u4e86\u89e3\u4f1a\u5458"

    .line 36
    .line 37
    invoke-virtual {p1, v3, v0}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance v0, Landroid/widget/EditText;

    .line 50
    .line 51
    invoke-direct {v0, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    .line 52
    .line 53
    .line 54
    const/4 v3, 0x1

    .line 55
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setInputType(I)V

    .line 59
    .line 60
    .line 61
    const-string v3, "\u8f93\u5165\u6587\u4ef6\u5939\u540d\u79f0"

    .line 62
    .line 63
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, Landroid/widget/FrameLayout;

    .line 67
    .line 68
    invoke-direct {v3, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 69
    .line 70
    .line 71
    const/16 v4, 0x14

    .line 72
    .line 73
    invoke-direct {p0, v4}, Lcom/qingying/VideoListActivity;->dp(I)I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    div-int/lit8 v5, v4, 0x3

    .line 78
    .line 79
    const/4 v6, 0x0

    .line 80
    invoke-virtual {v3, v4, v5, v4, v6}, Landroid/view/View;->setPadding(IIII)V

    .line 81
    .line 82
    .line 83
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 84
    .line 85
    const/4 v5, -0x2

    .line 86
    const/4 v6, -0x1

    .line 87
    invoke-direct {v4, v6, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v0, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 91
    .line 92
    .line 93
    new-instance v4, Landroid/app/AlertDialog$Builder;

    .line 94
    .line 95
    invoke-direct {v4, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 96
    .line 97
    .line 98
    const-string v5, "\u65b0\u5efa\u6587\u4ef6\u5939\u5e76\u79fb\u52a8"

    .line 99
    .line 100
    invoke-virtual {v4, v5}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    new-instance v5, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v7, "\u65b0\u5efa\u4e00\u4e2a\u81ea\u5efa\u6587\u4ef6\u5939\uff0c\u300c"

    .line 107
    .line 108
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget-object v7, p1, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v7, "\u300d\u4f1a\u7acb\u5373\u79fb\u52a8\u8fdb\u53bb\u3002"

    .line 117
    .line 118
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-virtual {v4, v5}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-virtual {v4, v3}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    const-string v4, "\u521b\u5efa\u5e76\u79fb\u52a8"

    .line 134
    .line 135
    invoke-virtual {v3, v4, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-virtual {v3, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {v1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v6}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    new-instance v3, Lcom/qingying/i;

    .line 155
    .line 156
    invoke-direct {v3, p0, v0, v1, p1}, Lcom/qingying/i;-><init>(Lcom/qingying/VideoListActivity;Landroid/widget/EditText;Landroid/app/AlertDialog;Lcom/qingying/Video;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 160
    .line 161
    .line 162
    return-void
.end method

.method private showVideoActions(Lcom/qingying/Video;)V
    .locals 5

    .line 1
    iget-wide v0, p1, Lcom/qingying/Video;->id:J

    .line 2
    .line 3
    invoke-static {p0, v0, v1}, Lcom/qingying/VideoFolders;->targetOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v3, "\u79fb\u52a8\u5230\u6587\u4ef6\u5939\u2026"

    .line 18
    .line 19
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    iget-boolean v4, p0, Lcom/qingying/VideoListActivity;->customMode:Z

    .line 31
    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    const-string v4, "\u79fb\u51fa\u5f53\u524d\u6587\u4ef6\u5939"

    .line 35
    .line 36
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    const/4 v4, 0x1

    .line 40
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    :cond_0
    if-eqz v0, :cond_1

    .line 48
    .line 49
    const-string v0, "\u6062\u590d\u5230\u539f\u6587\u4ef6\u5939"

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    const/4 v0, 0x2

    .line 55
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    :cond_1
    new-instance v0, Landroid/app/AlertDialog$Builder;

    .line 63
    .line 64
    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 65
    .line 66
    .line 67
    iget-object v4, p1, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v0, v4}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    new-array v3, v3, [Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    check-cast v1, [Ljava/lang/CharSequence;

    .line 80
    .line 81
    new-instance v3, Lcom/qingying/d;

    .line 82
    .line 83
    const/4 v4, 0x4

    .line 84
    invoke-direct {v3, p0, v2, p1, v4}, Lcom/qingying/d;-><init>(Landroid/app/Activity;Ljava/io/Serializable;Ljava/lang/Object;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v1, v3}, Landroid/app/AlertDialog$Builder;->setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    const-string v0, "\u53d6\u6d88"

    .line 92
    .line 93
    const/4 v1, 0x0

    .line 94
    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public static synthetic t(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Video;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/qingying/VideoListActivity;->lambda$showMoveDialog$18(Ljava/util/List;Lcom/qingying/Video;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(Lcom/qingying/VideoListActivity;Landroid/widget/ListView;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/qingying/VideoListActivity;->lambda$onCreate$2(Landroid/widget/ListView;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Video;Ljava/util/List;Landroid/content/DialogInterface;I)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/qingying/VideoListActivity;->lambda$showMoveDialog$17(Ljava/util/List;Lcom/qingying/Video;Ljava/util/List;Landroid/content/DialogInterface;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget p1, Lcom/qingying/R$layout;->activity_video_list:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setContentView(I)V

    .line 7
    .line 8
    .line 9
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v0, 0x1a

    .line 12
    .line 13
    if-lt p1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/16 v0, 0x10

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v0, "bucketId"

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string v0, "bucketName"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-nez p1, :cond_1

    .line 51
    .line 52
    const-string p1, "\u89c6\u9891"

    .line 53
    .line 54
    :cond_1
    iput-object p1, p0, Lcom/qingying/VideoListActivity;->folderTitle:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 57
    .line 58
    const/4 v1, 0x1

    .line 59
    const/4 v2, 0x0

    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    const-string v3, "__custom__"

    .line 63
    .line 64
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    move v0, v1

    .line 71
    goto :goto_0

    .line 72
    :cond_2
    move v0, v2

    .line 73
    :goto_0
    iput-boolean v0, p0, Lcom/qingying/VideoListActivity;->customMode:Z

    .line 74
    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->bucketId:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v0}, Lcom/qingying/CustomFolders;->idOf(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, Lcom/qingying/VideoListActivity;->customId:Ljava/lang/String;

    .line 84
    .line 85
    :cond_3
    sget v0, Lcom/qingying/R$id;->title:I

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Landroid/widget/TextView;

    .line 92
    .line 93
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 94
    .line 95
    .line 96
    sget p1, Lcom/qingying/R$id;->count:I

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Landroid/widget/TextView;

    .line 103
    .line 104
    iput-object p1, p0, Lcom/qingying/VideoListActivity;->countView:Landroid/widget/TextView;

    .line 105
    .line 106
    sget p1, Lcom/qingying/R$id;->emptyText:I

    .line 107
    .line 108
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Landroid/widget/TextView;

    .line 113
    .line 114
    iput-object p1, p0, Lcom/qingying/VideoListActivity;->emptyText:Landroid/widget/TextView;

    .line 115
    .line 116
    sget p1, Lcom/qingying/R$id;->addBtn:I

    .line 117
    .line 118
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Landroid/widget/TextView;

    .line 123
    .line 124
    iput-object p1, p0, Lcom/qingying/VideoListActivity;->addBtn:Landroid/widget/TextView;

    .line 125
    .line 126
    sget p1, Lcom/qingying/R$id;->back:I

    .line 127
    .line 128
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    new-instance v0, Lcom/qingying/m0;

    .line 133
    .line 134
    const/4 v3, 0x0

    .line 135
    invoke-direct {v0, p0, v3}, Lcom/qingying/m0;-><init>(Lcom/qingying/VideoListActivity;I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 139
    .line 140
    .line 141
    iget-boolean p1, p0, Lcom/qingying/VideoListActivity;->customMode:Z

    .line 142
    .line 143
    if-eqz p1, :cond_4

    .line 144
    .line 145
    iget-object p1, p0, Lcom/qingying/VideoListActivity;->addBtn:Landroid/widget/TextView;

    .line 146
    .line 147
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 148
    .line 149
    .line 150
    iget-object p1, p0, Lcom/qingying/VideoListActivity;->addBtn:Landroid/widget/TextView;

    .line 151
    .line 152
    new-instance v0, Lcom/qingying/m0;

    .line 153
    .line 154
    const/4 v3, 0x1

    .line 155
    invoke-direct {v0, p0, v3}, Lcom/qingying/m0;-><init>(Lcom/qingying/VideoListActivity;I)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 159
    .line 160
    .line 161
    iget-object p1, p0, Lcom/qingying/VideoListActivity;->emptyText:Landroid/widget/TextView;

    .line 162
    .line 163
    const-string v0, "\u8fd8\u6ca1\u6709\u89c6\u9891\uff0c\u70b9\u53f3\u4e0a\u89d2\u300c\u6dfb\u52a0\u300d\u52a0\u5165\u672c\u5730\u89c6\u9891"

    .line 164
    .line 165
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_4
    iget-object p1, p0, Lcom/qingying/VideoListActivity;->addBtn:Landroid/widget/TextView;

    .line 170
    .line 171
    const/16 v0, 0x8

    .line 172
    .line 173
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 174
    .line 175
    .line 176
    :goto_1
    sget p1, Lcom/qingying/R$id;->list:I

    .line 177
    .line 178
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    check-cast p1, Landroid/widget/ListView;

    .line 183
    .line 184
    new-instance v0, Lcom/qingying/VideoListActivity$VideoAdapter;

    .line 185
    .line 186
    const/4 v3, 0x0

    .line 187
    invoke-direct {v0, p0, v3}, Lcom/qingying/VideoListActivity$VideoAdapter;-><init>(Lcom/qingying/VideoListActivity;Lcom/qingying/VideoListActivity$1;)V

    .line 188
    .line 189
    .line 190
    iput-object v0, p0, Lcom/qingying/VideoListActivity;->adapter:Lcom/qingying/VideoListActivity$VideoAdapter;

    .line 191
    .line 192
    new-instance v0, Landroid/widget/LinearLayout;

    .line 193
    .line 194
    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 195
    .line 196
    .line 197
    iput-object v0, p0, Lcom/qingying/VideoListActivity;->childrenHeader:Landroid/widget/LinearLayout;

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 200
    .line 201
    .line 202
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->childrenHeader:Landroid/widget/LinearLayout;

    .line 203
    .line 204
    invoke-virtual {p1, v0, v3, v2}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;Ljava/lang/Object;Z)V

    .line 205
    .line 206
    .line 207
    iget-object v0, p0, Lcom/qingying/VideoListActivity;->adapter:Lcom/qingying/VideoListActivity$VideoAdapter;

    .line 208
    .line 209
    invoke-virtual {p1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 210
    .line 211
    .line 212
    new-instance v0, Lcom/qingying/n0;

    .line 213
    .line 214
    invoke-direct {v0, p0, p1}, Lcom/qingying/n0;-><init>(Lcom/qingying/VideoListActivity;Landroid/widget/ListView;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 218
    .line 219
    .line 220
    new-instance v0, Lcom/qingying/o0;

    .line 221
    .line 222
    invoke-direct {v0, p0, p1}, Lcom/qingying/o0;-><init>(Lcom/qingying/VideoListActivity;Landroid/widget/ListView;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemLongClickListener(Landroid/widget/AdapterView$OnItemLongClickListener;)V

    .line 226
    .line 227
    .line 228
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/qingying/VideoListActivity;->loadVideos()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
