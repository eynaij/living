.class public final synthetic Lcom/qingying/p;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/qingying/p;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/qingying/p;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/qingying/p;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/qingying/p;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/p;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/qingying/LoginActivity;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/qingying/p;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0, v1, p1}, Lcom/qingying/LoginActivity;->c(Lcom/qingying/LoginActivity;Ljava/lang/String;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lcom/qingying/p;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lcom/qingying/VideoListActivity;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/qingying/p;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Lcom/qingying/Folder;

    .line 25
    .line 26
    invoke-static {v0, v1, p1}, Lcom/qingying/VideoListActivity;->e(Lcom/qingying/VideoListActivity;Lcom/qingying/Folder;Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_1
    iget-object v0, p0, Lcom/qingying/p;->b:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Lcom/qingying/MemberActivity;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/qingying/p;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Lcom/qingying/MemberStore$Plan;

    .line 37
    .line 38
    invoke-static {v0, v1, p1}, Lcom/qingying/MemberActivity;->e(Lcom/qingying/MemberActivity;Lcom/qingying/MemberStore$Plan;Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_2
    iget-object v0, p0, Lcom/qingying/p;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lcom/qingying/MainActivity$FolderAdapter;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/qingying/p;->c:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, Lcom/qingying/Folder;

    .line 49
    .line 50
    invoke-static {v0, v1, p1}, Lcom/qingying/MainActivity$FolderAdapter;->a(Lcom/qingying/MainActivity$FolderAdapter;Lcom/qingying/Folder;Landroid/view/View;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
