.class final Lcom/qingying/VideoFolders$Move;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qingying/VideoFolders;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Move"
.end annotation


# instance fields
.field final bucketId:Ljava/lang/String;

.field final name:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    move-object p1, v0

    .line 9
    :cond_0
    iput-object p1, p0, Lcom/qingying/VideoFolders$Move;->bucketId:Ljava/lang/String;

    .line 10
    .line 11
    if-nez p2, :cond_1

    .line 12
    .line 13
    move-object p2, v0

    .line 14
    :cond_1
    iput-object p2, p0, Lcom/qingying/VideoFolders$Move;->name:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method
