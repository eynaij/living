.class public final synthetic Lcom/qingying/g0;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/qingying/PlayerActivity;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/PlayerActivity;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/qingying/g0;->a:Lcom/qingying/PlayerActivity;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/qingying/g0;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/g0;->a:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/qingying/g0;->b:J

    .line 4
    .line 5
    invoke-static {v0, v1, v2}, Lcom/qingying/PlayerActivity;->G(Lcom/qingying/PlayerActivity;J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
