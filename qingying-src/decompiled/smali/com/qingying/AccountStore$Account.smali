.class final Lcom/qingying/AccountStore$Account;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qingying/AccountStore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Account"
.end annotation


# instance fields
.field final email:Ljava/lang/String;

.field final lastUsed:J


# direct methods
.method public constructor <init>(Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/qingying/AccountStore$Account;->email:Ljava/lang/String;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/qingying/AccountStore$Account;->lastUsed:J

    .line 7
    .line 8
    return-void
.end method
