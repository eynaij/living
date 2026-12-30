.class public final synthetic Lcom/qingying/x;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/qingying/PlayerActivity;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/PlayerActivity;ZI)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/qingying/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/qingying/x;->b:Lcom/qingying/PlayerActivity;

    .line 4
    .line 5
    iput-boolean p2, p0, Lcom/qingying/x;->c:Z

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/qingying/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/x;->b:Lcom/qingying/PlayerActivity;

    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/qingying/x;->c:Z

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/qingying/PlayerActivity;->z(Lcom/qingying/PlayerActivity;Z)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Lcom/qingying/x;->b:Lcom/qingying/PlayerActivity;

    .line 15
    .line 16
    iget-boolean v1, p0, Lcom/qingying/x;->c:Z

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/qingying/PlayerActivity;->f(Lcom/qingying/PlayerActivity;Z)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
