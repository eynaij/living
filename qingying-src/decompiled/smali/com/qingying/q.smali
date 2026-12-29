.class public final synthetic Lcom/qingying/q;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/qingying/MemberActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/MemberActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/qingying/q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/qingying/q;->b:Lcom/qingying/MemberActivity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/qingying/q;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/q;->b:Lcom/qingying/MemberActivity;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/qingying/MemberActivity;->c(Lcom/qingying/MemberActivity;Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Lcom/qingying/q;->b:Lcom/qingying/MemberActivity;

    .line 13
    .line 14
    invoke-static {v0, p1}, Lcom/qingying/MemberActivity;->d(Lcom/qingying/MemberActivity;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Lcom/qingying/q;->b:Lcom/qingying/MemberActivity;

    .line 19
    .line 20
    invoke-static {v0, p1}, Lcom/qingying/MemberActivity;->f(Lcom/qingying/MemberActivity;Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
