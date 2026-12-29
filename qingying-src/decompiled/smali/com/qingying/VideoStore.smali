.class final Lcom/qingying/VideoStore;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# static fields
.field static final CUSTOM_PREFIX:Ljava/lang/String; = "__custom__"

.field static final FAVORITES_BUCKET:Ljava/lang/String; = "__favorites__"

.field static final HISTORY_BUCKET:Ljava/lang/String; = "__history__"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Ljava/text/Collator;Lcom/qingying/Video;Lcom/qingying/Video;)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/qingying/VideoStore;->lambda$sortByName$0(Ljava/text/Collator;Lcom/qingying/Video;Lcom/qingying/Video;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static compareNatural(Ljava/lang/String;Ljava/lang/String;Ljava/text/Collator;)I
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v0, v2, :cond_6

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ge v1, v2, :cond_6

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    invoke-static {v2}, Ljava/lang/Character;->isDigit(C)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_4

    .line 28
    .line 29
    invoke-static {v3}, Ljava/lang/Character;->isDigit(C)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_4

    .line 34
    .line 35
    move v2, v0

    .line 36
    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-ge v2, v3, :cond_0

    .line 41
    .line 42
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-static {v3}, Ljava/lang/Character;->isDigit(C)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_0

    .line 51
    .line 52
    add-int/lit8 v2, v2, 0x1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_0
    move v3, v1

    .line 56
    :goto_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-ge v3, v4, :cond_1

    .line 61
    .line 62
    invoke-virtual {p1, v3}, Ljava/lang/String;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    invoke-static {v4}, Ljava/lang/Character;->isDigit(C)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_1

    .line 71
    .line 72
    add-int/lit8 v3, v3, 0x1

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_1
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-static {v0}, Lcom/qingying/VideoStore;->stripZeros(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p1, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-static {v1}, Lcom/qingying/VideoStore;->stripZeros(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    if-eq v4, v5, :cond_2

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    :goto_3
    sub-int/2addr p0, p1

    .line 110
    return p0

    .line 111
    :cond_2
    invoke-virtual {v0, v1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_3

    .line 116
    .line 117
    return v0

    .line 118
    :cond_3
    move v0, v2

    .line 119
    move v1, v3

    .line 120
    goto :goto_0

    .line 121
    :cond_4
    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-static {v3}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {p2, v2, v3}, Ljava/text/Collator;->compare(Ljava/lang/String;Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_5

    .line 134
    .line 135
    return v2

    .line 136
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 137
    .line 138
    add-int/lit8 v1, v1, 0x1

    .line 139
    .line 140
    goto/16 :goto_0

    .line 141
    .line 142
    :cond_6
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    sub-int/2addr p0, v0

    .line 147
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    sub-int/2addr p1, v1

    .line 152
    goto :goto_3
.end method

.method public static effectiveFolders(Landroid/content/Context;)Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/qingying/Folder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/qingying/VideoStore;->queryAllVideos(Landroid/content/Context;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_7

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/qingying/Video;

    .line 25
    .line 26
    iget-wide v3, v2, Lcom/qingying/Video;->id:J

    .line 27
    .line 28
    invoke-static {p0, v3, v4}, Lcom/qingying/VideoFolders;->targetOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    const-string v4, "__custom__"

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-wide v4, v2, Lcom/qingying/Video;->id:J

    .line 44
    .line 45
    invoke-static {p0, v4, v5}, Lcom/qingying/VideoFolders;->targetNameOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    goto :goto_3

    .line 50
    :cond_1
    iget-object v3, v2, Lcom/qingying/Video;->bucketId:Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v3, :cond_3

    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    iget-object v3, v2, Lcom/qingying/Video;->bucketId:Ljava/lang/String;

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_3
    :goto_1
    const-string v3, "0"

    .line 65
    .line 66
    :goto_2
    iget-object v4, v2, Lcom/qingying/Video;->folderName:Ljava/lang/String;

    .line 67
    .line 68
    :goto_3
    if-eqz v4, :cond_4

    .line 69
    .line 70
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-eqz v5, :cond_5

    .line 79
    .line 80
    :cond_4
    const-string v4, "\u5176\u4ed6\u89c6\u9891"

    .line 81
    .line 82
    :cond_5
    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    check-cast v5, Lcom/qingying/Folder;

    .line 87
    .line 88
    if-nez v5, :cond_6

    .line 89
    .line 90
    new-instance v5, Lcom/qingying/Folder;

    .line 91
    .line 92
    invoke-direct {v5}, Lcom/qingying/Folder;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object v3, v5, Lcom/qingying/Folder;->bucketId:Ljava/lang/String;

    .line 96
    .line 97
    iput-object v4, v5, Lcom/qingying/Folder;->defaultName:Ljava/lang/String;

    .line 98
    .line 99
    iput-object v4, v5, Lcom/qingying/Folder;->name:Ljava/lang/String;

    .line 100
    .line 101
    iget-wide v6, v2, Lcom/qingying/Video;->id:J

    .line 102
    .line 103
    iput-wide v6, v5, Lcom/qingying/Folder;->coverId:J

    .line 104
    .line 105
    invoke-interface {v1, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    :cond_6
    iget v3, v5, Lcom/qingying/Folder;->count:I

    .line 109
    .line 110
    add-int/lit8 v3, v3, 0x1

    .line 111
    .line 112
    iput v3, v5, Lcom/qingying/Folder;->count:I

    .line 113
    .line 114
    iget-wide v3, v5, Lcom/qingying/Folder;->totalMs:J

    .line 115
    .line 116
    const-wide/16 v6, 0x0

    .line 117
    .line 118
    iget-wide v8, v2, Lcom/qingying/Video;->durationMs:J

    .line 119
    .line 120
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 121
    .line 122
    .line 123
    move-result-wide v6

    .line 124
    add-long/2addr v6, v3

    .line 125
    iput-wide v6, v5, Lcom/qingying/Folder;->totalMs:J

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_7
    new-instance p0, Ljava/util/ArrayList;

    .line 129
    .line 130
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 135
    .line 136
    .line 137
    return-object p0
.end method

.method private static synthetic lambda$sortByName$0(Ljava/text/Collator;Lcom/qingying/Video;Lcom/qingying/Video;)I
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1, p2, p0}, Lcom/qingying/VideoStore;->compareNatural(Ljava/lang/String;Ljava/lang/String;Ljava/text/Collator;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static queryAllVideos(Landroid/content/Context;)Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/qingying/Video;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v1, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v3, Landroid/provider/MediaStore$Video$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 7
    .line 8
    const-string v8, "bucket_id"

    .line 9
    .line 10
    const-string v9, "bucket_display_name"

    .line 11
    .line 12
    const-string v4, "_id"

    .line 13
    .line 14
    const-string v5, "_display_name"

    .line 15
    .line 16
    const-string v6, "duration"

    .line 17
    .line 18
    const-string v7, "_size"

    .line 19
    .line 20
    filled-new-array/range {v4 .. v9}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const-string v7, "date_added DESC"

    .line 25
    .line 26
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    invoke-virtual/range {v2 .. v7}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 33
    .line 34
    .line 35
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    if-eqz p0, :cond_5

    .line 37
    .line 38
    :try_start_1
    const-string v0, "_id"

    .line 39
    .line 40
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const-string v2, "_display_name"

    .line 45
    .line 46
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    const-string v3, "duration"

    .line 51
    .line 52
    invoke-interface {p0, v3}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    const-string v4, "_size"

    .line 57
    .line 58
    invoke-interface {p0, v4}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    const-string v5, "bucket_id"

    .line 63
    .line 64
    invoke-interface {p0, v5}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    const-string v6, "bucket_display_name"

    .line 69
    .line 70
    invoke-interface {p0, v6}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    :goto_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToNext()Z

    .line 75
    .line 76
    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_5

    .line 79
    .line 80
    new-instance v7, Lcom/qingying/Video;

    .line 81
    .line 82
    invoke-direct {v7}, Lcom/qingying/Video;-><init>()V

    .line 83
    .line 84
    .line 85
    invoke-interface {p0, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 86
    .line 87
    .line 88
    move-result-wide v8

    .line 89
    iput-wide v8, v7, Lcom/qingying/Video;->id:J

    .line 90
    .line 91
    invoke-interface {p0, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    if-eqz v8, :cond_0

    .line 96
    .line 97
    const-string v8, "\u672a\u547d\u540d\u89c6\u9891"

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    move-object v2, v0

    .line 102
    goto :goto_6

    .line 103
    :cond_0
    invoke-interface {p0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    :goto_1
    iput-object v8, v7, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 108
    .line 109
    invoke-interface {p0, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    const-wide/16 v9, 0x0

    .line 114
    .line 115
    if-eqz v8, :cond_1

    .line 116
    .line 117
    move-wide v11, v9

    .line 118
    goto :goto_2

    .line 119
    :cond_1
    invoke-interface {p0, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 120
    .line 121
    .line 122
    move-result-wide v11

    .line 123
    :goto_2
    iput-wide v11, v7, Lcom/qingying/Video;->durationMs:J

    .line 124
    .line 125
    invoke-interface {p0, v4}, Landroid/database/Cursor;->isNull(I)Z

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    if-eqz v8, :cond_2

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_2
    invoke-interface {p0, v4}, Landroid/database/Cursor;->getLong(I)J

    .line 133
    .line 134
    .line 135
    move-result-wide v9

    .line 136
    :goto_3
    iput-wide v9, v7, Lcom/qingying/Video;->size:J

    .line 137
    .line 138
    invoke-interface {p0, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    if-eqz v8, :cond_3

    .line 143
    .line 144
    const-string v8, "0"

    .line 145
    .line 146
    goto :goto_4

    .line 147
    :cond_3
    invoke-interface {p0, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    :goto_4
    iput-object v8, v7, Lcom/qingying/Video;->bucketId:Ljava/lang/String;

    .line 152
    .line 153
    invoke-interface {p0, v6}, Landroid/database/Cursor;->isNull(I)Z

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    if-eqz v8, :cond_4

    .line 158
    .line 159
    const-string v8, ""

    .line 160
    .line 161
    goto :goto_5

    .line 162
    :cond_4
    invoke-interface {p0, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    :goto_5
    iput-object v8, v7, Lcom/qingying/Video;->folderName:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 169
    .line 170
    .line 171
    goto :goto_0

    .line 172
    :goto_6
    :try_start_2
    invoke-interface {p0}, Landroid/database/Cursor;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 173
    .line 174
    .line 175
    goto :goto_7

    .line 176
    :catchall_1
    move-exception v0

    .line 177
    move-object p0, v0

    .line 178
    :try_start_3
    invoke-virtual {v2, p0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 179
    .line 180
    .line 181
    :goto_7
    throw v2

    .line 182
    :cond_5
    if-eqz p0, :cond_6

    .line 183
    .line 184
    invoke-interface {p0}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 185
    .line 186
    .line 187
    :catch_0
    :cond_6
    invoke-static {v1}, Lcom/qingying/VideoStore;->sortByName(Ljava/util/List;)V

    .line 188
    .line 189
    .line 190
    return-object v1
.end method

.method public static queryVideos(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;
    .locals 30
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/qingying/Video;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v3, "\u672a\u547d\u540d\u89c6\u9891"

    .line 6
    .line 7
    new-instance v4, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    sget-object v6, Landroid/provider/MediaStore$Video$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    .line 13
    .line 14
    const-string v11, "_id"

    .line 15
    .line 16
    const-string v12, "_display_name"

    .line 17
    .line 18
    const-string v13, "duration"

    .line 19
    .line 20
    const-string v14, "_size"

    .line 21
    .line 22
    const-string v15, "bucket_id"

    .line 23
    .line 24
    filled-new-array {v11, v12, v13, v14, v15}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    const-string v0, "__favorites__"

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const-string v5, "0"

    .line 35
    .line 36
    const-string v8, "_id IN ("

    .line 37
    .line 38
    const/16 v17, 0x0

    .line 39
    .line 40
    const/4 v9, 0x0

    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-static {v1}, Lcom/qingying/FavoritesStore;->get(Landroid/content/Context;)Ljava/util/Set;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result v19

    .line 51
    if-eqz v19, :cond_0

    .line 52
    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_0
    new-instance v10, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v10, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    move-object/from16 v20, v3

    .line 61
    .line 62
    new-array v3, v9, [Ljava/lang/String;

    .line 63
    .line 64
    invoke-interface {v0, v3}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, [Ljava/lang/String;

    .line 69
    .line 70
    move v3, v9

    .line 71
    :goto_0
    array-length v9, v0

    .line 72
    if-ge v3, v9, :cond_2

    .line 73
    .line 74
    if-lez v3, :cond_1

    .line 75
    .line 76
    const/16 v9, 0x2c

    .line 77
    .line 78
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    :cond_1
    const/16 v9, 0x3f

    .line 82
    .line 83
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    add-int/lit8 v3, v3, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    const/16 v3, 0x29

    .line 90
    .line 91
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    move-object/from16 v22, v6

    .line 99
    .line 100
    move-object/from16 v18, v17

    .line 101
    .line 102
    const/16 v6, 0x3f

    .line 103
    .line 104
    const/16 v9, 0x29

    .line 105
    .line 106
    const/16 v16, 0x0

    .line 107
    .line 108
    const/16 v21, 0x0

    .line 109
    .line 110
    move-object/from16 v17, v0

    .line 111
    .line 112
    goto/16 :goto_6

    .line 113
    .line 114
    :cond_3
    move-object/from16 v20, v3

    .line 115
    .line 116
    const-string v0, "__history__"

    .line 117
    .line 118
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_7

    .line 123
    .line 124
    invoke-static {v1}, Lcom/qingying/PlayHistoryStore;->orderedIds(Landroid/content/Context;)Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-eqz v3, :cond_4

    .line 133
    .line 134
    goto/16 :goto_4

    .line 135
    .line 136
    :cond_4
    new-instance v3, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {v3, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    const/4 v9, 0x0

    .line 142
    new-array v10, v9, [Ljava/lang/String;

    .line 143
    .line 144
    invoke-interface {v0, v10}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v9

    .line 148
    check-cast v9, [Ljava/lang/String;

    .line 149
    .line 150
    move-object/from16 v17, v0

    .line 151
    .line 152
    const/4 v10, 0x0

    .line 153
    :goto_1
    array-length v0, v9

    .line 154
    if-ge v10, v0, :cond_6

    .line 155
    .line 156
    move-object/from16 v22, v6

    .line 157
    .line 158
    if-lez v10, :cond_5

    .line 159
    .line 160
    const/16 v6, 0x2c

    .line 161
    .line 162
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    :cond_5
    const/16 v6, 0x3f

    .line 166
    .line 167
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    add-int/lit8 v10, v10, 0x1

    .line 171
    .line 172
    move-object/from16 v6, v22

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_6
    move-object/from16 v22, v6

    .line 176
    .line 177
    const/16 v6, 0x29

    .line 178
    .line 179
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    move-object/from16 v18, v17

    .line 187
    .line 188
    const/16 v6, 0x3f

    .line 189
    .line 190
    const/16 v16, 0x0

    .line 191
    .line 192
    const/16 v21, 0x0

    .line 193
    .line 194
    move-object/from16 v17, v9

    .line 195
    .line 196
    const/16 v9, 0x29

    .line 197
    .line 198
    goto/16 :goto_6

    .line 199
    .line 200
    :cond_7
    move-object/from16 v22, v6

    .line 201
    .line 202
    if-eqz v2, :cond_10

    .line 203
    .line 204
    const-string v0, "__custom__"

    .line 205
    .line 206
    invoke-virtual {v2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-eqz v0, :cond_10

    .line 211
    .line 212
    invoke-static/range {p0 .. p1}, Lcom/qingying/CustomFolders;->find(Landroid/content/Context;Ljava/lang/String;)Lcom/qingying/CustomFolders$CustomFolder;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    if-eqz v0, :cond_f

    .line 217
    .line 218
    iget-object v3, v0, Lcom/qingying/CustomFolders$CustomFolder;->videoIds:Ljava/util/List;

    .line 219
    .line 220
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 221
    .line 222
    .line 223
    move-result v3

    .line 224
    if-eqz v3, :cond_8

    .line 225
    .line 226
    goto/16 :goto_4

    .line 227
    .line 228
    :cond_8
    new-instance v3, Ljava/util/ArrayList;

    .line 229
    .line 230
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 231
    .line 232
    .line 233
    iget-object v0, v0, Lcom/qingying/CustomFolders$CustomFolder;->videoIds:Ljava/util/List;

    .line 234
    .line 235
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    :catch_0
    :cond_9
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 240
    .line 241
    .line 242
    move-result v6

    .line 243
    if-eqz v6, :cond_b

    .line 244
    .line 245
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v6

    .line 249
    check-cast v6, Ljava/lang/String;

    .line 250
    .line 251
    :try_start_0
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 252
    .line 253
    .line 254
    move-result-wide v9

    .line 255
    invoke-static {v1, v9, v10}, Lcom/qingying/VideoFolders;->targetOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v9

    .line 259
    if-eqz v9, :cond_a

    .line 260
    .line 261
    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v9

    .line 265
    if-eqz v9, :cond_9

    .line 266
    .line 267
    :cond_a
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 268
    .line 269
    .line 270
    goto :goto_2

    .line 271
    :cond_b
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 272
    .line 273
    .line 274
    move-result v0

    .line 275
    if-eqz v0, :cond_c

    .line 276
    .line 277
    goto :goto_4

    .line 278
    :cond_c
    const/4 v9, 0x0

    .line 279
    new-array v0, v9, [Ljava/lang/String;

    .line 280
    .line 281
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    check-cast v0, [Ljava/lang/String;

    .line 286
    .line 287
    new-instance v6, Ljava/lang/StringBuilder;

    .line 288
    .line 289
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    const/4 v9, 0x0

    .line 293
    :goto_3
    array-length v10, v0

    .line 294
    if-ge v9, v10, :cond_e

    .line 295
    .line 296
    if-lez v9, :cond_d

    .line 297
    .line 298
    const/16 v10, 0x2c

    .line 299
    .line 300
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    :cond_d
    const/16 v10, 0x3f

    .line 304
    .line 305
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    add-int/lit8 v9, v9, 0x1

    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_e
    const/16 v9, 0x29

    .line 312
    .line 313
    const/16 v10, 0x3f

    .line 314
    .line 315
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v6

    .line 322
    move-object/from16 v17, v0

    .line 323
    .line 324
    move-object/from16 v18, v3

    .line 325
    .line 326
    move-object v3, v6

    .line 327
    move v6, v10

    .line 328
    const/16 v16, 0x0

    .line 329
    .line 330
    const/16 v21, 0x0

    .line 331
    .line 332
    goto :goto_6

    .line 333
    :cond_f
    :goto_4
    return-object v4

    .line 334
    :cond_10
    const/16 v9, 0x29

    .line 335
    .line 336
    const/16 v10, 0x3f

    .line 337
    .line 338
    if-eqz v2, :cond_11

    .line 339
    .line 340
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    if-eqz v0, :cond_12

    .line 345
    .line 346
    :cond_11
    const/16 v21, 0x0

    .line 347
    .line 348
    goto :goto_5

    .line 349
    :cond_12
    const/4 v0, 0x1

    .line 350
    new-array v3, v0, [Ljava/lang/String;

    .line 351
    .line 352
    const/16 v21, 0x0

    .line 353
    .line 354
    aput-object v2, v3, v21

    .line 355
    .line 356
    const-string v6, "bucket_id=?"

    .line 357
    .line 358
    move/from16 v16, v0

    .line 359
    .line 360
    move-object/from16 v18, v17

    .line 361
    .line 362
    move-object/from16 v17, v3

    .line 363
    .line 364
    move-object v3, v6

    .line 365
    move v6, v10

    .line 366
    goto :goto_6

    .line 367
    :goto_5
    const-string v3, "bucket_id IS NULL"

    .line 368
    .line 369
    move v6, v10

    .line 370
    move-object/from16 v18, v17

    .line 371
    .line 372
    move/from16 v16, v21

    .line 373
    .line 374
    :goto_6
    const-string v10, "date_added DESC"

    .line 375
    .line 376
    const-wide/16 v23, 0x0

    .line 377
    .line 378
    move-object/from16 v25, v5

    .line 379
    .line 380
    :try_start_1
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 381
    .line 382
    .line 383
    move-result-object v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    .line 384
    move-object v6, v8

    .line 385
    move-object v8, v3

    .line 386
    move-object v3, v6

    .line 387
    move-object/from16 v9, v17

    .line 388
    .line 389
    move-object/from16 v6, v22

    .line 390
    .line 391
    :try_start_2
    invoke-virtual/range {v5 .. v10}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 392
    .line 393
    .line 394
    move-result-object v5
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 395
    if-eqz v5, :cond_18

    .line 396
    .line 397
    :try_start_3
    invoke-interface {v5, v11}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 398
    .line 399
    .line 400
    move-result v0

    .line 401
    invoke-interface {v5, v12}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 402
    .line 403
    .line 404
    move-result v8

    .line 405
    invoke-interface {v5, v13}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 406
    .line 407
    .line 408
    move-result v9

    .line 409
    invoke-interface {v5, v14}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 410
    .line 411
    .line 412
    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 413
    move-object/from16 v26, v6

    .line 414
    .line 415
    :try_start_4
    invoke-interface {v5, v15}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 416
    .line 417
    .line 418
    move-result v6

    .line 419
    :goto_7
    invoke-interface {v5}, Landroid/database/Cursor;->moveToNext()Z

    .line 420
    .line 421
    .line 422
    move-result v27
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 423
    if-eqz v27, :cond_17

    .line 424
    .line 425
    move-object/from16 v27, v7

    .line 426
    .line 427
    :try_start_5
    new-instance v7, Lcom/qingying/Video;

    .line 428
    .line 429
    invoke-direct {v7}, Lcom/qingying/Video;-><init>()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 430
    .line 431
    .line 432
    move-object/from16 v28, v14

    .line 433
    .line 434
    move-object/from16 v29, v15

    .line 435
    .line 436
    :try_start_6
    invoke-interface {v5, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 437
    .line 438
    .line 439
    move-result-wide v14

    .line 440
    iput-wide v14, v7, Lcom/qingying/Video;->id:J

    .line 441
    .line 442
    invoke-interface {v5, v8}, Landroid/database/Cursor;->isNull(I)Z

    .line 443
    .line 444
    .line 445
    move-result v14

    .line 446
    if-eqz v14, :cond_13

    .line 447
    .line 448
    move-object/from16 v14, v20

    .line 449
    .line 450
    goto :goto_8

    .line 451
    :cond_13
    invoke-interface {v5, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v14

    .line 455
    :goto_8
    iput-object v14, v7, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 456
    .line 457
    invoke-interface {v5, v9}, Landroid/database/Cursor;->isNull(I)Z

    .line 458
    .line 459
    .line 460
    move-result v14

    .line 461
    if-eqz v14, :cond_14

    .line 462
    .line 463
    move-wide/from16 v14, v23

    .line 464
    .line 465
    goto :goto_9

    .line 466
    :cond_14
    invoke-interface {v5, v9}, Landroid/database/Cursor;->getLong(I)J

    .line 467
    .line 468
    .line 469
    move-result-wide v14

    .line 470
    :goto_9
    iput-wide v14, v7, Lcom/qingying/Video;->durationMs:J

    .line 471
    .line 472
    invoke-interface {v5, v2}, Landroid/database/Cursor;->isNull(I)Z

    .line 473
    .line 474
    .line 475
    move-result v14

    .line 476
    if-eqz v14, :cond_15

    .line 477
    .line 478
    move-wide/from16 v14, v23

    .line 479
    .line 480
    goto :goto_a

    .line 481
    :cond_15
    invoke-interface {v5, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 482
    .line 483
    .line 484
    move-result-wide v14

    .line 485
    :goto_a
    iput-wide v14, v7, Lcom/qingying/Video;->size:J

    .line 486
    .line 487
    invoke-interface {v5, v6}, Landroid/database/Cursor;->isNull(I)Z

    .line 488
    .line 489
    .line 490
    move-result v14

    .line 491
    if-eqz v14, :cond_16

    .line 492
    .line 493
    move-object/from16 v14, v25

    .line 494
    .line 495
    goto :goto_b

    .line 496
    :cond_16
    invoke-interface {v5, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v14

    .line 500
    :goto_b
    iput-object v14, v7, Lcom/qingying/Video;->bucketId:Ljava/lang/String;

    .line 501
    .line 502
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 503
    .line 504
    .line 505
    move-object/from16 v7, v27

    .line 506
    .line 507
    move-object/from16 v14, v28

    .line 508
    .line 509
    move-object/from16 v15, v29

    .line 510
    .line 511
    goto :goto_7

    .line 512
    :catchall_0
    move-exception v0

    .line 513
    :goto_c
    move-object v2, v0

    .line 514
    goto :goto_10

    .line 515
    :catchall_1
    move-exception v0

    .line 516
    :goto_d
    move-object/from16 v28, v14

    .line 517
    .line 518
    move-object/from16 v29, v15

    .line 519
    .line 520
    goto :goto_c

    .line 521
    :cond_17
    :goto_e
    move-object/from16 v27, v7

    .line 522
    .line 523
    move-object/from16 v28, v14

    .line 524
    .line 525
    move-object/from16 v29, v15

    .line 526
    .line 527
    goto :goto_12

    .line 528
    :catchall_2
    move-exception v0

    .line 529
    :goto_f
    move-object/from16 v27, v7

    .line 530
    .line 531
    goto :goto_d

    .line 532
    :catchall_3
    move-exception v0

    .line 533
    move-object/from16 v26, v6

    .line 534
    .line 535
    goto :goto_f

    .line 536
    :goto_10
    :try_start_7
    invoke-interface {v5}, Landroid/database/Cursor;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 537
    .line 538
    .line 539
    goto :goto_11

    .line 540
    :catchall_4
    move-exception v0

    .line 541
    :try_start_8
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 542
    .line 543
    .line 544
    :goto_11
    throw v2

    .line 545
    :cond_18
    move-object/from16 v26, v6

    .line 546
    .line 547
    goto :goto_e

    .line 548
    :goto_12
    if-eqz v5, :cond_19

    .line 549
    .line 550
    invoke-interface {v5}, Landroid/database/Cursor;->close()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3

    .line 551
    .line 552
    .line 553
    goto :goto_13

    .line 554
    :catch_1
    move-object/from16 v26, v6

    .line 555
    .line 556
    move-object/from16 v27, v7

    .line 557
    .line 558
    move-object/from16 v28, v14

    .line 559
    .line 560
    move-object/from16 v29, v15

    .line 561
    .line 562
    goto :goto_13

    .line 563
    :catch_2
    move-object/from16 v27, v7

    .line 564
    .line 565
    move-object v3, v8

    .line 566
    move-object/from16 v28, v14

    .line 567
    .line 568
    move-object/from16 v29, v15

    .line 569
    .line 570
    move-object/from16 v26, v22

    .line 571
    .line 572
    :catch_3
    :cond_19
    :goto_13
    if-eqz v16, :cond_24

    .line 573
    .line 574
    new-instance v0, Ljava/util/ArrayList;

    .line 575
    .line 576
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 577
    .line 578
    .line 579
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 580
    .line 581
    .line 582
    move-result v2

    .line 583
    const/4 v9, 0x0

    .line 584
    :cond_1a
    :goto_14
    if-ge v9, v2, :cond_1b

    .line 585
    .line 586
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 587
    .line 588
    .line 589
    move-result-object v5

    .line 590
    add-int/lit8 v9, v9, 0x1

    .line 591
    .line 592
    check-cast v5, Lcom/qingying/Video;

    .line 593
    .line 594
    iget-wide v6, v5, Lcom/qingying/Video;->id:J

    .line 595
    .line 596
    invoke-static {v1, v6, v7}, Lcom/qingying/VideoFolders;->targetOf(Landroid/content/Context;J)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v6

    .line 600
    if-nez v6, :cond_1a

    .line 601
    .line 602
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 603
    .line 604
    .line 605
    goto :goto_14

    .line 606
    :cond_1b
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 610
    .line 611
    .line 612
    new-instance v0, Ljava/util/ArrayList;

    .line 613
    .line 614
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 615
    .line 616
    .line 617
    invoke-static/range {p0 .. p1}, Lcom/qingying/VideoFolders;->idsTargeting(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;

    .line 618
    .line 619
    .line 620
    move-result-object v2

    .line 621
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 622
    .line 623
    .line 624
    move-result-object v2

    .line 625
    :catch_4
    :goto_15
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 626
    .line 627
    .line 628
    move-result v5

    .line 629
    if-eqz v5, :cond_1c

    .line 630
    .line 631
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v5

    .line 635
    check-cast v5, Ljava/lang/String;

    .line 636
    .line 637
    :try_start_9
    invoke-static {v5}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 638
    .line 639
    .line 640
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_9
    .catch Ljava/lang/NumberFormatException; {:try_start_9 .. :try_end_9} :catch_4

    .line 641
    .line 642
    .line 643
    goto :goto_15

    .line 644
    :cond_1c
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 645
    .line 646
    .line 647
    move-result v2

    .line 648
    if-nez v2, :cond_24

    .line 649
    .line 650
    new-instance v2, Ljava/lang/StringBuilder;

    .line 651
    .line 652
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    const/4 v9, 0x0

    .line 656
    :goto_16
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 657
    .line 658
    .line 659
    move-result v3

    .line 660
    if-ge v9, v3, :cond_1e

    .line 661
    .line 662
    const/16 v6, 0x2c

    .line 663
    .line 664
    if-lez v9, :cond_1d

    .line 665
    .line 666
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 667
    .line 668
    .line 669
    :cond_1d
    const/16 v3, 0x3f

    .line 670
    .line 671
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 672
    .line 673
    .line 674
    add-int/lit8 v9, v9, 0x1

    .line 675
    .line 676
    goto :goto_16

    .line 677
    :cond_1e
    const/16 v9, 0x29

    .line 678
    .line 679
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 680
    .line 681
    .line 682
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 683
    .line 684
    .line 685
    move-result-object v8

    .line 686
    :try_start_a
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 687
    .line 688
    .line 689
    move-result-object v5
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_5

    .line 690
    const/4 v1, 0x0

    .line 691
    :try_start_b
    new-array v2, v1, [Ljava/lang/String;

    .line 692
    .line 693
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 694
    .line 695
    .line 696
    move-result-object v0

    .line 697
    move-object v9, v0

    .line 698
    check-cast v9, [Ljava/lang/String;

    .line 699
    .line 700
    move-object/from16 v6, v26

    .line 701
    .line 702
    move-object/from16 v7, v27

    .line 703
    .line 704
    invoke-virtual/range {v5 .. v10}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 705
    .line 706
    .line 707
    move-result-object v2
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_6

    .line 708
    if-eqz v2, :cond_23

    .line 709
    .line 710
    :try_start_c
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 711
    .line 712
    .line 713
    move-result v0

    .line 714
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 715
    .line 716
    .line 717
    move-result v3

    .line 718
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 719
    .line 720
    .line 721
    move-result v5

    .line 722
    move-object/from16 v6, v28

    .line 723
    .line 724
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 725
    .line 726
    .line 727
    move-result v6

    .line 728
    move-object/from16 v7, v29

    .line 729
    .line 730
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 731
    .line 732
    .line 733
    move-result v7

    .line 734
    :goto_17
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 735
    .line 736
    .line 737
    move-result v8

    .line 738
    if-eqz v8, :cond_23

    .line 739
    .line 740
    new-instance v8, Lcom/qingying/Video;

    .line 741
    .line 742
    invoke-direct {v8}, Lcom/qingying/Video;-><init>()V

    .line 743
    .line 744
    .line 745
    invoke-interface {v2, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 746
    .line 747
    .line 748
    move-result-wide v9

    .line 749
    iput-wide v9, v8, Lcom/qingying/Video;->id:J

    .line 750
    .line 751
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 752
    .line 753
    .line 754
    move-result v9

    .line 755
    if-eqz v9, :cond_1f

    .line 756
    .line 757
    move-object/from16 v9, v20

    .line 758
    .line 759
    goto :goto_18

    .line 760
    :cond_1f
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 761
    .line 762
    .line 763
    move-result-object v9

    .line 764
    :goto_18
    iput-object v9, v8, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 765
    .line 766
    invoke-interface {v2, v5}, Landroid/database/Cursor;->isNull(I)Z

    .line 767
    .line 768
    .line 769
    move-result v9

    .line 770
    if-eqz v9, :cond_20

    .line 771
    .line 772
    move-wide/from16 v9, v23

    .line 773
    .line 774
    goto :goto_19

    .line 775
    :cond_20
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 776
    .line 777
    .line 778
    move-result-wide v9

    .line 779
    :goto_19
    iput-wide v9, v8, Lcom/qingying/Video;->durationMs:J

    .line 780
    .line 781
    invoke-interface {v2, v6}, Landroid/database/Cursor;->isNull(I)Z

    .line 782
    .line 783
    .line 784
    move-result v9

    .line 785
    if-eqz v9, :cond_21

    .line 786
    .line 787
    move-wide/from16 v9, v23

    .line 788
    .line 789
    goto :goto_1a

    .line 790
    :cond_21
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 791
    .line 792
    .line 793
    move-result-wide v9

    .line 794
    :goto_1a
    iput-wide v9, v8, Lcom/qingying/Video;->size:J

    .line 795
    .line 796
    invoke-interface {v2, v7}, Landroid/database/Cursor;->isNull(I)Z

    .line 797
    .line 798
    .line 799
    move-result v9

    .line 800
    if-eqz v9, :cond_22

    .line 801
    .line 802
    move-object/from16 v9, v25

    .line 803
    .line 804
    goto :goto_1b

    .line 805
    :cond_22
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 806
    .line 807
    .line 808
    move-result-object v9

    .line 809
    :goto_1b
    iput-object v9, v8, Lcom/qingying/Video;->bucketId:Ljava/lang/String;

    .line 810
    .line 811
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 812
    .line 813
    .line 814
    goto :goto_17

    .line 815
    :catchall_5
    move-exception v0

    .line 816
    move-object v3, v0

    .line 817
    :try_start_d
    invoke-interface {v2}, Landroid/database/Cursor;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 818
    .line 819
    .line 820
    goto :goto_1c

    .line 821
    :catchall_6
    move-exception v0

    .line 822
    :try_start_e
    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 823
    .line 824
    .line 825
    :goto_1c
    throw v3

    .line 826
    :cond_23
    if-eqz v2, :cond_25

    .line 827
    .line 828
    invoke-interface {v2}, Landroid/database/Cursor;->close()V
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_6

    .line 829
    .line 830
    .line 831
    goto :goto_1d

    .line 832
    :catch_5
    :cond_24
    const/4 v1, 0x0

    .line 833
    :catch_6
    :cond_25
    :goto_1d
    if-eqz v18, :cond_29

    .line 834
    .line 835
    new-instance v0, Ljava/util/HashMap;

    .line 836
    .line 837
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 841
    .line 842
    .line 843
    move-result v2

    .line 844
    move v9, v1

    .line 845
    :goto_1e
    if-ge v9, v2, :cond_26

    .line 846
    .line 847
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v1

    .line 851
    add-int/lit8 v9, v9, 0x1

    .line 852
    .line 853
    check-cast v1, Lcom/qingying/Video;

    .line 854
    .line 855
    iget-wide v5, v1, Lcom/qingying/Video;->id:J

    .line 856
    .line 857
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 858
    .line 859
    .line 860
    move-result-object v3

    .line 861
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 862
    .line 863
    .line 864
    goto :goto_1e

    .line 865
    :cond_26
    new-instance v1, Ljava/util/ArrayList;

    .line 866
    .line 867
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 868
    .line 869
    .line 870
    invoke-interface/range {v18 .. v18}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 871
    .line 872
    .line 873
    move-result-object v2

    .line 874
    :catch_7
    :cond_27
    :goto_1f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 875
    .line 876
    .line 877
    move-result v3

    .line 878
    if-eqz v3, :cond_28

    .line 879
    .line 880
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 881
    .line 882
    .line 883
    move-result-object v3

    .line 884
    check-cast v3, Ljava/lang/String;

    .line 885
    .line 886
    :try_start_f
    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 887
    .line 888
    .line 889
    move-result-wide v3

    .line 890
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 891
    .line 892
    .line 893
    move-result-object v3

    .line 894
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 895
    .line 896
    .line 897
    move-result-object v3

    .line 898
    check-cast v3, Lcom/qingying/Video;

    .line 899
    .line 900
    if-eqz v3, :cond_27

    .line 901
    .line 902
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_f
    .catch Ljava/lang/NumberFormatException; {:try_start_f .. :try_end_f} :catch_7

    .line 903
    .line 904
    .line 905
    goto :goto_1f

    .line 906
    :cond_28
    return-object v1

    .line 907
    :cond_29
    invoke-static {v4}, Lcom/qingying/VideoStore;->sortByName(Ljava/util/List;)V

    .line 908
    .line 909
    .line 910
    return-object v4
.end method

.method public static sortByName(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/qingying/Video;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Ljava/util/Locale;->CHINA:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/text/Collator;->getInstance(Ljava/util/Locale;)Ljava/text/Collator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/qingying/t;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, v0, v2}, Lcom/qingying/t;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    invoke-static {p0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private static stripZeros(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 7
    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/16 v2, 0x30

    .line 15
    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
