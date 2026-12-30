.class final Lcom/qingying/MemberStore$Result;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qingying/MemberStore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Result"
.end annotation


# instance fields
.field final message:Ljava/lang/String;

.field final ok:Z


# direct methods
.method public constructor <init>(ZLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/qingying/MemberStore$Result;->ok:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/qingying/MemberStore$Result;->message:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method
