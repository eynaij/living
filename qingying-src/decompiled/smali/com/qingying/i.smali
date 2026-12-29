.class public final synthetic Lcom/qingying/i;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/widget/EditText;

.field public final synthetic c:Landroid/app/AlertDialog;

.field public final synthetic d:Landroid/app/Activity;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/qingying/i;->a:I

    iput-object p1, p0, Lcom/qingying/i;->d:Landroid/app/Activity;

    iput-object p2, p0, Lcom/qingying/i;->b:Landroid/widget/EditText;

    iput-object p3, p0, Lcom/qingying/i;->e:Ljava/lang/Object;

    iput-object p4, p0, Lcom/qingying/i;->c:Landroid/app/AlertDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/qingying/VideoListActivity;Landroid/widget/EditText;Landroid/app/AlertDialog;Lcom/qingying/Video;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/qingying/i;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/qingying/i;->d:Landroid/app/Activity;

    iput-object p2, p0, Lcom/qingying/i;->b:Landroid/widget/EditText;

    iput-object p3, p0, Lcom/qingying/i;->c:Landroid/app/AlertDialog;

    iput-object p4, p0, Lcom/qingying/i;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/qingying/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/i;->d:Landroid/app/Activity;

    .line 7
    .line 8
    check-cast v0, Lcom/qingying/VideoListActivity;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/qingying/i;->e:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/qingying/Folder;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/qingying/i;->c:Landroid/app/AlertDialog;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/qingying/i;->b:Landroid/widget/EditText;

    .line 17
    .line 18
    invoke-static {v0, v3, v1, v2, p1}, Lcom/qingying/VideoListActivity;->o(Lcom/qingying/VideoListActivity;Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Lcom/qingying/i;->d:Landroid/app/Activity;

    .line 23
    .line 24
    check-cast v0, Lcom/qingying/VideoListActivity;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/qingying/i;->e:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Lcom/qingying/Video;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/qingying/i;->b:Landroid/widget/EditText;

    .line 31
    .line 32
    iget-object v3, p0, Lcom/qingying/i;->c:Landroid/app/AlertDialog;

    .line 33
    .line 34
    invoke-static {v0, v2, v3, v1, p1}, Lcom/qingying/VideoListActivity;->k(Lcom/qingying/VideoListActivity;Landroid/widget/EditText;Landroid/app/AlertDialog;Lcom/qingying/Video;Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    iget-object v0, p0, Lcom/qingying/i;->d:Landroid/app/Activity;

    .line 39
    .line 40
    check-cast v0, Lcom/qingying/MainActivity;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/qingying/i;->e:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Lcom/qingying/Folder;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/qingying/i;->c:Landroid/app/AlertDialog;

    .line 47
    .line 48
    iget-object v3, p0, Lcom/qingying/i;->b:Landroid/widget/EditText;

    .line 49
    .line 50
    invoke-static {v0, v3, v1, v2, p1}, Lcom/qingying/MainActivity;->n(Lcom/qingying/MainActivity;Landroid/widget/EditText;Lcom/qingying/Folder;Landroid/app/AlertDialog;Landroid/view/View;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
