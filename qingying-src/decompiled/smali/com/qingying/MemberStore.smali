.class final Lcom/qingying/MemberStore;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qingying/MemberStore$Plan;,
        Lcom/qingying/MemberStore$Result;
    }
.end annotation


# static fields
.field private static final DAY_MS:J = 0x5265c00L

.field static final FREE_CUSTOM_FOLDER_LIMIT:I = 0x3

.field private static final KEY_ACTIVATED:Ljava/lang/String; = "activated_at"

.field private static final KEY_CODES:Ljava/lang/String; = "used_codes"

.field private static final KEY_EXPIRE:Ljava/lang/String; = "expire_at"

.field private static final KEY_PLAN:Ljava/lang/String; = "plan"

.field static final PLANS:[Lcom/qingying/MemberStore$Plan;

.field static final PLAN_LIFETIME:I = 0x4

.field static final PLAN_MONTH:I = 0x1

.field static final PLAN_NONE:I = 0x0

.field static final PLAN_QUARTER:I = 0x2

.field static final PLAN_YEAR:I = 0x3

.field private static final PREFS:Ljava/lang/String; = "membership"


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lcom/qingying/MemberStore$Plan;

    .line 2
    .line 3
    const/16 v4, 0x1e

    .line 4
    .line 5
    const-string v5, "\u5c1d\u9c9c"

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const-string v2, "\u6708\u4f1a\u5458"

    .line 9
    .line 10
    const-string v3, "9.9"

    .line 11
    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/qingying/MemberStore$Plan;-><init>(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Lcom/qingying/MemberStore$Plan;

    .line 16
    .line 17
    const/16 v5, 0x5a

    .line 18
    .line 19
    const-string v6, "\u7701 33%"

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    const-string v3, "\u5b63\u4f1a\u5458"

    .line 23
    .line 24
    const-string v4, "19.9"

    .line 25
    .line 26
    invoke-direct/range {v1 .. v6}, Lcom/qingying/MemberStore$Plan;-><init>(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v2, Lcom/qingying/MemberStore$Plan;

    .line 30
    .line 31
    const/16 v6, 0x16d

    .line 32
    .line 33
    const-string v7, "\u6700\u5212\u7b97"

    .line 34
    .line 35
    const/4 v3, 0x3

    .line 36
    const-string v4, "\u5e74\u4f1a\u5458"

    .line 37
    .line 38
    const-string v5, "59.9"

    .line 39
    .line 40
    invoke-direct/range {v2 .. v7}, Lcom/qingying/MemberStore$Plan;-><init>(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v3, Lcom/qingying/MemberStore$Plan;

    .line 44
    .line 45
    const/4 v7, 0x0

    .line 46
    const-string v8, "\u4e00\u6b21\u4e70\u65ad"

    .line 47
    .line 48
    const/4 v4, 0x4

    .line 49
    const-string v5, "\u6c38\u4e45\u4f1a\u5458"

    .line 50
    .line 51
    const-string v6, "129"

    .line 52
    .line 53
    invoke-direct/range {v3 .. v8}, Lcom/qingying/MemberStore$Plan;-><init>(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 54
    .line 55
    .line 56
    filled-new-array {v0, v1, v2, v3}, [Lcom/qingying/MemberStore$Plan;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sput-object v0, Lcom/qingying/MemberStore;->PLANS:[Lcom/qingying/MemberStore$Plan;

    .line 61
    .line 62
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static activate(Landroid/content/Context;Ljava/lang/String;)Lcom/qingying/MemberStore$Result;
    .locals 12

    .line 1
    invoke-static {p1}, Lcom/qingying/MemberCodes;->parse(Ljava/lang/String;)Lcom/qingying/MemberCodes$Payload;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance p0, Lcom/qingying/MemberStore$Result;

    .line 9
    .line 10
    const-string p1, "\u6fc0\u6d3b\u7801\u65e0\u6548\uff0c\u8bf7\u6838\u5bf9\u5b57\u7b26\u662f\u5426\u8f93\u9519"

    .line 11
    .line 12
    invoke-direct {p0, v1, p1}, Lcom/qingying/MemberStore$Result;-><init>(ZLjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    iget v2, v0, Lcom/qingying/MemberCodes$Payload;->plan:I

    .line 17
    .line 18
    invoke-static {v2}, Lcom/qingying/MemberStore;->plan(I)Lcom/qingying/MemberStore$Plan;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_6

    .line 23
    .line 24
    iget v0, v0, Lcom/qingying/MemberCodes$Payload;->days:I

    .line 25
    .line 26
    iget v3, v2, Lcom/qingying/MemberStore$Plan;->days:I

    .line 27
    .line 28
    if-eq v0, v3, :cond_1

    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const-string v0, "[^0-9A-Z]"

    .line 37
    .line 38
    const-string v3, ""

    .line 39
    .line 40
    invoke-virtual {p1, v0, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const-string v0, "QY"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    const/4 v0, 0x2

    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :cond_2
    new-instance v0, Ljava/util/HashSet;

    .line 58
    .line 59
    invoke-static {p0}, Lcom/qingying/MemberStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    new-instance v4, Ljava/util/HashSet;

    .line 64
    .line 65
    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string v5, "used_codes"

    .line 69
    .line 70
    invoke-interface {v3, v5, v4}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-direct {v0, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    new-instance p0, Lcom/qingying/MemberStore$Result;

    .line 84
    .line 85
    const-string p1, "\u8fd9\u4e2a\u6fc0\u6d3b\u7801\u5df2\u7ecf\u5728\u672c\u8d26\u53f7\u4f7f\u7528\u8fc7"

    .line 86
    .line 87
    invoke-direct {p0, v1, p1}, Lcom/qingying/MemberStore$Result;-><init>(ZLjava/lang/String;)V

    .line 88
    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_3
    invoke-static {p0}, Lcom/qingying/MemberStore;->isLifetime(Landroid/content/Context;)Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-eqz v3, :cond_4

    .line 96
    .line 97
    new-instance p0, Lcom/qingying/MemberStore$Result;

    .line 98
    .line 99
    const-string p1, "\u5f53\u524d\u5df2\u662f\u6c38\u4e45\u4f1a\u5458\uff0c\u65e0\u9700\u518d\u6fc0\u6d3b"

    .line 100
    .line 101
    invoke-direct {p0, v1, p1}, Lcom/qingying/MemberStore$Result;-><init>(ZLjava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-object p0

    .line 105
    :cond_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 106
    .line 107
    .line 108
    move-result-wide v3

    .line 109
    iget v1, v2, Lcom/qingying/MemberStore$Plan;->id:I

    .line 110
    .line 111
    const/4 v6, 0x4

    .line 112
    if-ne v1, v6, :cond_5

    .line 113
    .line 114
    const-wide/16 v7, 0x0

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_5
    invoke-static {p0}, Lcom/qingying/MemberStore;->expireAt(Landroid/content/Context;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v6

    .line 121
    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 122
    .line 123
    .line 124
    move-result-wide v6

    .line 125
    iget v1, v2, Lcom/qingying/MemberStore$Plan;->days:I

    .line 126
    .line 127
    int-to-long v8, v1

    .line 128
    const-wide/32 v10, 0x5265c00

    .line 129
    .line 130
    .line 131
    mul-long/2addr v8, v10

    .line 132
    add-long v7, v8, v6

    .line 133
    .line 134
    iget v6, v2, Lcom/qingying/MemberStore$Plan;->id:I

    .line 135
    .line 136
    :goto_0
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    invoke-static {p0}, Lcom/qingying/MemberStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    const-string v1, "plan"

    .line 148
    .line 149
    invoke-interface {p1, v1, v6}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    const-string v1, "expire_at"

    .line 154
    .line 155
    invoke-interface {p1, v1, v7, v8}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    const-string v1, "activated_at"

    .line 160
    .line 161
    invoke-interface {p1, v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-interface {p1, v5, v0}, Landroid/content/SharedPreferences$Editor;->putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 170
    .line 171
    .line 172
    new-instance p1, Lcom/qingying/MemberStore$Result;

    .line 173
    .line 174
    new-instance v0, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    const-string v1, "\u5df2\u5f00\u901a\u300c"

    .line 177
    .line 178
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    iget-object v1, v2, Lcom/qingying/MemberStore$Plan;->name:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string v1, "\u300d\uff0c"

    .line 187
    .line 188
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-static {p0}, Lcom/qingying/MemberStore;->statusText(Landroid/content/Context;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    const/4 v0, 0x1

    .line 203
    invoke-direct {p1, v0, p0}, Lcom/qingying/MemberStore$Result;-><init>(ZLjava/lang/String;)V

    .line 204
    .line 205
    .line 206
    return-object p1

    .line 207
    :cond_6
    :goto_1
    new-instance p0, Lcom/qingying/MemberStore$Result;

    .line 208
    .line 209
    const-string p1, "\u6fc0\u6d3b\u7801\u4e0e\u5957\u9910\u4e0d\u5339\u914d\uff0c\u8bf7\u8054\u7cfb\u5356\u5bb6\u66f4\u6362"

    .line 210
    .line 211
    invoke-direct {p0, v1, p1}, Lcom/qingying/MemberStore$Result;-><init>(ZLjava/lang/String;)V

    .line 212
    .line 213
    .line 214
    return-object p0
.end method

.method public static customFolderLimitReached(Landroid/content/Context;)Z
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {p0}, Lcom/qingying/CustomFolders;->list(Landroid/content/Context;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/4 v0, 0x3

    .line 18
    if-lt p0, v0, :cond_1

    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_1
    return v1
.end method

.method public static daysLeft(Landroid/content/Context;)I
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-static {p0}, Lcom/qingying/MemberStore;->isLifetime(Landroid/content/Context;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const/4 p0, -0x1

    .line 16
    return p0

    .line 17
    :cond_1
    invoke-static {p0}, Lcom/qingying/MemberStore;->expireAt(Landroid/content/Context;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v2

    .line 25
    sub-long/2addr v0, v2

    .line 26
    long-to-double v0, v0

    .line 27
    const-wide v2, 0x4194997000000000L    # 8.64E7

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    div-double/2addr v0, v2

    .line 33
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 38
    .line 39
    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->max(DD)D

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    double-to-int p0, v0

    .line 44
    return p0
.end method

.method public static expireAt(Landroid/content/Context;)J
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "expire_at"

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    invoke-interface {p0, v0, v1, v2}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public static formatDate(J)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "yyyy\u5e74M\u6708d\u65e5"

    .line 4
    .line 5
    sget-object v2, Ljava/util/Locale;->CHINA:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Ljava/util/Date;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static isActive(Landroid/content/Context;)Z
    .locals 8

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->planId(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const/4 v2, 0x4

    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne v0, v2, :cond_1

    .line 12
    .line 13
    return v3

    .line 14
    :cond_1
    invoke-static {p0}, Lcom/qingying/MemberStore;->expireAt(Landroid/content/Context;)J

    .line 15
    .line 16
    .line 17
    move-result-wide v4

    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v6

    .line 22
    cmp-long p0, v4, v6

    .line 23
    .line 24
    if-lez p0, :cond_2

    .line 25
    .line 26
    return v3

    .line 27
    :cond_2
    return v1
.end method

.method public static isLifetime(Landroid/content/Context;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->planId(Landroid/content/Context;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x4

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0
.end method

.method public static limitMessage()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "\u514d\u8d39\u7248\u6700\u591a\u521b\u5efa 3 \u4e2a\u81ea\u5efa\u6587\u4ef6\u5939\uff0c\u5f00\u901a\u4f1a\u5458\u540e\u4e0d\u9650"

    .line 2
    .line 3
    return-object v0
.end method

.method public static plan(I)Lcom/qingying/MemberStore$Plan;
    .locals 5

    .line 1
    sget-object v0, Lcom/qingying/MemberStore;->PLANS:[Lcom/qingying/MemberStore$Plan;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    .line 2
    iget v4, v3, Lcom/qingying/MemberStore$Plan;->id:I

    if-ne v4, p0, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static plan(Landroid/content/Context;)Lcom/qingying/MemberStore$Plan;
    .locals 0

    .line 3
    invoke-static {p0}, Lcom/qingying/MemberStore;->planId(Landroid/content/Context;)I

    move-result p0

    invoke-static {p0}, Lcom/qingying/MemberStore;->plan(I)Lcom/qingying/MemberStore$Plan;

    move-result-object p0

    return-object p0
.end method

.method public static planId(Landroid/content/Context;)I
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "plan"

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method private static prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .locals 2

    .line 1
    const-string v0, "membership"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lcom/qingying/Space;->of(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static statusText(Landroid/content/Context;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string p0, "\u5c1a\u672a\u5f00\u901a\u4f1a\u5458"

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-static {p0}, Lcom/qingying/MemberStore;->isLifetime(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const-string p0, "\u6c38\u4e45\u4f1a\u5458 \u00b7 \u957f\u671f\u6709\u6548"

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    invoke-static {p0}, Lcom/qingying/MemberStore;->plan(Landroid/content/Context;)Lcom/qingying/MemberStore$Plan;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    const-string v0, "\u4f1a\u5458"

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iget-object v0, v0, Lcom/qingying/MemberStore$Plan;->name:Ljava/lang/String;

    .line 29
    .line 30
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, " \u00b7 \u5269\u4f59 "

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-static {p0}, Lcom/qingying/MemberStore;->daysLeft(Landroid/content/Context;)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v0, " \u5929\uff08"

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-static {p0}, Lcom/qingying/MemberStore;->expireAt(Landroid/content/Context;)J

    .line 56
    .line 57
    .line 58
    move-result-wide v2

    .line 59
    invoke-static {v2, v3}, Lcom/qingying/MemberStore;->formatDate(J)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string p0, " \u5230\u671f\uff09"

    .line 67
    .line 68
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    return-object p0
.end method
