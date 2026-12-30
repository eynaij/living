.class public final synthetic Lcom/qingying/l;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/qingying/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/qingying/l;->b:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 8

    .line 1
    iget v0, p0, Lcom/qingying/l;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/l;->b:Landroid/app/Activity;

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Lcom/qingying/PlayerActivity;

    .line 10
    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move v4, p3

    .line 14
    move-wide v5, p4

    .line 15
    invoke-static/range {v1 .. v6}, Lcom/qingying/PlayerActivity;->y(Lcom/qingying/PlayerActivity;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    move-object v2, p1

    .line 20
    move-object v3, p2

    .line 21
    move v4, p3

    .line 22
    move-wide v5, p4

    .line 23
    iget-object p1, p0, Lcom/qingying/l;->b:Landroid/app/Activity;

    .line 24
    .line 25
    check-cast p1, Lcom/qingying/MainActivity;

    .line 26
    .line 27
    move-wide v6, v5

    .line 28
    move v5, v4

    .line 29
    move-object v4, v3

    .line 30
    move-object v3, v2

    .line 31
    move-object v2, p1

    .line 32
    invoke-static/range {v2 .. v7}, Lcom/qingying/MainActivity;->s(Lcom/qingying/MainActivity;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
