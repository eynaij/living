.class final Lcom/qingying/MemberCodes;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qingying/MemberCodes$Payload;
    }
.end annotation


# static fields
.field private static final ALPHABET:[C

.field private static final SECRET:Ljava/lang/String; = "QY-MEMBER-2026-9f3a7c1e5b2d4f60"

.field private static final UTF8:Ljava/nio/charset/Charset;

.field static final VERSION:I = 0x1


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "23456789ABCDEFGHJKLMNPQRSTUVWXYZ"

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/qingying/MemberCodes;->ALPHABET:[C

    .line 8
    .line 9
    const-string v0, "UTF-8"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/qingying/MemberCodes;->UTF8:Ljava/nio/charset/Charset;

    .line 16
    .line 17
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

.method private static decode(Ljava/lang/String;)[B
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-ge v2, v3, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-static {v3}, Lcom/qingying/MemberCodes;->indexOf(C)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-gez v3, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    return-object p0

    .line 26
    :cond_0
    invoke-static {v3}, Ljava/lang/Integer;->toBinaryString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const-string v4, "%5s"

    .line 35
    .line 36
    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    const/16 v4, 0x20

    .line 41
    .line 42
    const/16 v5, 0x30

    .line 43
    .line 44
    invoke-virtual {v3, v4, v5}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/16 p0, 0xa

    .line 55
    .line 56
    new-array v2, p0, [B

    .line 57
    .line 58
    :goto_1
    if-ge v1, p0, :cond_2

    .line 59
    .line 60
    mul-int/lit8 v3, v1, 0x8

    .line 61
    .line 62
    add-int/lit8 v4, v3, 0x8

    .line 63
    .line 64
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->substring(II)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    const/4 v4, 0x2

    .line 69
    invoke-static {v3, v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    int-to-byte v3, v3

    .line 74
    aput-byte v3, v2, v1

    .line 75
    .line 76
    add-int/lit8 v1, v1, 0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    return-object v2
.end method

.method private static indexOf(C)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    sget-object v1, Lcom/qingying/MemberCodes;->ALPHABET:[C

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_1

    .line 6
    .line 7
    aget-char v1, v1, v0

    .line 8
    .line 9
    if-ne v1, p0, :cond_0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 p0, -0x1

    .line 16
    return p0
.end method

.method public static parse(Ljava/lang/String;)Lcom/qingying/MemberCodes$Payload;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "[^0-9A-Z]"

    .line 10
    .line 11
    const-string v2, ""

    .line 12
    .line 13
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v1, "QY"

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x2

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    const/16 v3, 0x10

    .line 35
    .line 36
    if-eq v1, v3, :cond_2

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_2
    invoke-static {p0}, Lcom/qingying/MemberCodes;->decode(Ljava/lang/String;)[B

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    if-eqz p0, :cond_7

    .line 44
    .line 45
    array-length v1, p0

    .line 46
    const/16 v3, 0xa

    .line 47
    .line 48
    if-eq v1, v3, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    const/4 v1, 0x6

    .line 52
    new-array v3, v1, [B

    .line 53
    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-static {p0, v4, v3, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 56
    .line 57
    .line 58
    aget-byte v1, v3, v4

    .line 59
    .line 60
    and-int/lit16 v1, v1, 0xff

    .line 61
    .line 62
    const/4 v5, 0x1

    .line 63
    if-eq v1, v5, :cond_4

    .line 64
    .line 65
    return-object v0

    .line 66
    :cond_4
    invoke-static {v3}, Lcom/qingying/MemberCodes;->sign([B)[B

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    :goto_0
    const/4 v6, 0x4

    .line 71
    if-ge v4, v6, :cond_6

    .line 72
    .line 73
    aget-byte v6, v1, v4

    .line 74
    .line 75
    add-int/lit8 v7, v4, 0x6

    .line 76
    .line 77
    aget-byte v7, p0, v7

    .line 78
    .line 79
    if-eq v6, v7, :cond_5

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_6
    new-instance p0, Lcom/qingying/MemberCodes$Payload;

    .line 86
    .line 87
    invoke-direct {p0}, Lcom/qingying/MemberCodes$Payload;-><init>()V

    .line 88
    .line 89
    .line 90
    aget-byte v0, v3, v5

    .line 91
    .line 92
    and-int/lit16 v0, v0, 0xff

    .line 93
    .line 94
    iput v0, p0, Lcom/qingying/MemberCodes$Payload;->plan:I

    .line 95
    .line 96
    aget-byte v0, v3, v2

    .line 97
    .line 98
    and-int/lit16 v0, v0, 0xff

    .line 99
    .line 100
    shl-int/lit8 v0, v0, 0x8

    .line 101
    .line 102
    const/4 v1, 0x3

    .line 103
    aget-byte v1, v3, v1

    .line 104
    .line 105
    and-int/lit16 v1, v1, 0xff

    .line 106
    .line 107
    or-int/2addr v0, v1

    .line 108
    iput v0, p0, Lcom/qingying/MemberCodes$Payload;->days:I

    .line 109
    .line 110
    aget-byte v0, v3, v6

    .line 111
    .line 112
    and-int/lit16 v0, v0, 0xff

    .line 113
    .line 114
    shl-int/lit8 v0, v0, 0x8

    .line 115
    .line 116
    const/4 v1, 0x5

    .line 117
    aget-byte v1, v3, v1

    .line 118
    .line 119
    and-int/lit16 v1, v1, 0xff

    .line 120
    .line 121
    or-int/2addr v0, v1

    .line 122
    iput v0, p0, Lcom/qingying/MemberCodes$Payload;->serial:I

    .line 123
    .line 124
    return-object p0

    .line 125
    :cond_7
    :goto_1
    return-object v0
.end method

.method public static sign([B)[B
    .locals 5

    .line 1
    const-string v0, "HmacSHA256"

    .line 2
    .line 3
    :try_start_0
    invoke-static {v0}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;)Ljavax/crypto/Mac;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljavax/crypto/spec/SecretKeySpec;

    .line 8
    .line 9
    const-string v3, "QY-MEMBER-2026-9f3a7c1e5b2d4f60"

    .line 10
    .line 11
    sget-object v4, Lcom/qingying/MemberCodes;->UTF8:Ljava/nio/charset/Charset;

    .line 12
    .line 13
    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-direct {v2, v3, v0}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, p0}, Ljavax/crypto/Mac;->doFinal([B)[B

    .line 24
    .line 25
    .line 26
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    return-object p0

    .line 28
    :catch_0
    const/16 p0, 0x20

    .line 29
    .line 30
    new-array p0, p0, [B

    .line 31
    .line 32
    return-object p0
.end method
