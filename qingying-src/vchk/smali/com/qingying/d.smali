.class public final synthetic Lcom/qingying/d;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/app/Activity;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Ljava/io/Serializable;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/qingying/d;->a:I

    iput-object p1, p0, Lcom/qingying/d;->b:Landroid/app/Activity;

    iput-object p2, p0, Lcom/qingying/d;->d:Ljava/io/Serializable;

    iput-object p3, p0, Lcom/qingying/d;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/qingying/MemberActivity;Lcom/qingying/MemberStore$Plan;Ljava/lang/String;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lcom/qingying/d;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/qingying/d;->b:Landroid/app/Activity;

    iput-object p2, p0, Lcom/qingying/d;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcom/qingying/d;->d:Ljava/io/Serializable;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/qingying/d;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/d;->b:Landroid/app/Activity;

    .line 7
    .line 8
    check-cast v0, Lcom/qingying/VideoListActivity;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/qingying/d;->d:Ljava/io/Serializable;

    .line 11
    .line 12
    check-cast v1, [Z

    .line 13
    .line 14
    iget-object v2, p0, Lcom/qingying/d;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Ljava/util/List;

    .line 17
    .line 18
    invoke-static {v0, v1, v2, p1, p2}, Lcom/qingying/VideoListActivity;->s(Lcom/qingying/VideoListActivity;[ZLjava/util/List;Landroid/content/DialogInterface;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Lcom/qingying/d;->b:Landroid/app/Activity;

    .line 23
    .line 24
    check-cast v0, Lcom/qingying/VideoListActivity;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/qingying/d;->d:Ljava/io/Serializable;

    .line 27
    .line 28
    check-cast v1, Ljava/util/ArrayList;

    .line 29
    .line 30
    iget-object v2, p0, Lcom/qingying/d;->c:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v2, Lcom/qingying/Video;

    .line 33
    .line 34
    invoke-static {v0, v1, v2, p1, p2}, Lcom/qingying/VideoListActivity;->m(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Video;Landroid/content/DialogInterface;I)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    iget-object v0, p0, Lcom/qingying/d;->b:Landroid/app/Activity;

    .line 39
    .line 40
    check-cast v0, Lcom/qingying/VideoListActivity;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/qingying/d;->d:Ljava/io/Serializable;

    .line 43
    .line 44
    check-cast v1, Ljava/util/ArrayList;

    .line 45
    .line 46
    iget-object v2, p0, Lcom/qingying/d;->c:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Lcom/qingying/Folder;

    .line 49
    .line 50
    invoke-static {v0, v1, v2, p1, p2}, Lcom/qingying/VideoListActivity;->b(Lcom/qingying/VideoListActivity;Ljava/util/ArrayList;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_2
    iget-object v0, p0, Lcom/qingying/d;->b:Landroid/app/Activity;

    .line 55
    .line 56
    check-cast v0, Lcom/qingying/MemberActivity;

    .line 57
    .line 58
    iget-object v1, p0, Lcom/qingying/d;->c:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Lcom/qingying/MemberStore$Plan;

    .line 61
    .line 62
    iget-object v2, p0, Lcom/qingying/d;->d:Ljava/io/Serializable;

    .line 63
    .line 64
    check-cast v2, Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v0, v1, v2, p1, p2}, Lcom/qingying/MemberActivity;->b(Lcom/qingying/MemberActivity;Lcom/qingying/MemberStore$Plan;Ljava/lang/String;Landroid/content/DialogInterface;I)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_3
    iget-object v0, p0, Lcom/qingying/d;->b:Landroid/app/Activity;

    .line 71
    .line 72
    check-cast v0, Lcom/qingying/MainActivity;

    .line 73
    .line 74
    iget-object v1, p0, Lcom/qingying/d;->d:Ljava/io/Serializable;

    .line 75
    .line 76
    check-cast v1, Ljava/util/ArrayList;

    .line 77
    .line 78
    iget-object v2, p0, Lcom/qingying/d;->c:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v2, Lcom/qingying/Folder;

    .line 81
    .line 82
    invoke-static {v0, v1, v2, p1, p2}, Lcom/qingying/MainActivity;->k(Lcom/qingying/MainActivity;Ljava/util/ArrayList;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :pswitch_4
    iget-object v0, p0, Lcom/qingying/d;->b:Landroid/app/Activity;

    .line 87
    .line 88
    check-cast v0, Lcom/qingying/MainActivity;

    .line 89
    .line 90
    iget-object v1, p0, Lcom/qingying/d;->d:Ljava/io/Serializable;

    .line 91
    .line 92
    check-cast v1, Ljava/lang/String;

    .line 93
    .line 94
    iget-object v2, p0, Lcom/qingying/d;->c:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v2, Lcom/qingying/Folder;

    .line 97
    .line 98
    invoke-static {v0, v1, v2, p1, p2}, Lcom/qingying/MainActivity;->r(Lcom/qingying/MainActivity;Ljava/lang/String;Lcom/qingying/Folder;Landroid/content/DialogInterface;I)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    nop

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
