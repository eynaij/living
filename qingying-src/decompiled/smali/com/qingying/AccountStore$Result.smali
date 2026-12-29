.class final Lcom/qingying/AccountStore$Result;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qingying/AccountStore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Result"
.end annotation


# instance fields
.field final message:Ljava/lang/String;

.field final migrated:Z

.field final ok:Z


# direct methods
.method public constructor <init>(ZLjava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/qingying/AccountStore$Result;-><init>(ZLjava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(ZLjava/lang/String;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/qingying/AccountStore$Result;->ok:Z

    .line 4
    iput-object p2, p0, Lcom/qingying/AccountStore$Result;->message:Ljava/lang/String;

    .line 5
    iput-boolean p3, p0, Lcom/qingying/AccountStore$Result;->migrated:Z

    return-void
.end method
