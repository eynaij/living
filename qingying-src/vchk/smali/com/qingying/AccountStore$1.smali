.class Lcom/qingying/AccountStore$1;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/qingying/AccountStore;->knownAccounts(Landroid/content/Context;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/qingying/AccountStore$Account;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public compare(Lcom/qingying/AccountStore$Account;Lcom/qingying/AccountStore$Account;)I
    .locals 2

    .line 2
    iget-wide v0, p2, Lcom/qingying/AccountStore$Account;->lastUsed:J

    iget-wide p1, p1, Lcom/qingying/AccountStore$Account;->lastUsed:J

    invoke-static {v0, v1, p1, p2}, Ljava/lang/Long;->compare(JJ)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/qingying/AccountStore$Account;

    check-cast p2, Lcom/qingying/AccountStore$Account;

    invoke-virtual {p0, p1, p2}, Lcom/qingying/AccountStore$1;->compare(Lcom/qingying/AccountStore$Account;Lcom/qingying/AccountStore$Account;)I

    move-result p1

    return p1
.end method
