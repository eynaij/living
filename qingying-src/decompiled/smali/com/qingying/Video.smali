.class Lcom/qingying/Video;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# instance fields
.field bucketId:Ljava/lang/String;

.field durationMs:J

.field folderName:Ljava/lang/String;

.field id:J

.field name:Ljava/lang/String;

.field size:J


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/qingying/Video;->folderName:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/qingying/Video;->bucketId:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method
