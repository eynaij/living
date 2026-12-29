.class public final synthetic Lcom/qingying/w;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/qingying/PlayerActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/PlayerActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/qingying/w;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/qingying/w;->b:Lcom/qingying/PlayerActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/qingying/w;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/w;->b:Lcom/qingying/PlayerActivity;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->v(Lcom/qingying/PlayerActivity;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Lcom/qingying/w;->b:Lcom/qingying/PlayerActivity;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->a(Lcom/qingying/PlayerActivity;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Lcom/qingying/w;->b:Lcom/qingying/PlayerActivity;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->C(Lcom/qingying/PlayerActivity;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_2
    iget-object v0, p0, Lcom/qingying/w;->b:Lcom/qingying/PlayerActivity;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->o(Lcom/qingying/PlayerActivity;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_3
    iget-object v0, p0, Lcom/qingying/w;->b:Lcom/qingying/PlayerActivity;

    .line 31
    .line 32
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->x(Lcom/qingying/PlayerActivity;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_4
    iget-object v0, p0, Lcom/qingying/w;->b:Lcom/qingying/PlayerActivity;

    .line 37
    .line 38
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->t(Lcom/qingying/PlayerActivity;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_5
    iget-object v0, p0, Lcom/qingying/w;->b:Lcom/qingying/PlayerActivity;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->j(Lcom/qingying/PlayerActivity;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :pswitch_6
    iget-object v0, p0, Lcom/qingying/w;->b:Lcom/qingying/PlayerActivity;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->i(Lcom/qingying/PlayerActivity;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
