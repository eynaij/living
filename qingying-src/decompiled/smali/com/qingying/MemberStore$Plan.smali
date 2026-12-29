.class final Lcom/qingying/MemberStore$Plan;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qingying/MemberStore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Plan"
.end annotation


# instance fields
.field final days:I

.field final id:I

.field final name:Ljava/lang/String;

.field final price:Ljava/lang/String;

.field final tag:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/qingying/MemberStore$Plan;->id:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/qingying/MemberStore$Plan;->name:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/qingying/MemberStore$Plan;->price:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lcom/qingying/MemberStore$Plan;->days:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/qingying/MemberStore$Plan;->tag:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method
