.class Lcom/qingying/PlayerActivity$PlaylistAdapter;
.super Landroid/widget/BaseAdapter;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qingying/PlayerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlaylistAdapter"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/qingying/PlayerActivity;


# direct methods
.method private constructor <init>(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/qingying/PlayerActivity$PlaylistAdapter;->this$0:Lcom/qingying/PlayerActivity;

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/qingying/PlayerActivity;Lcom/qingying/PlayerActivity$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/qingying/PlayerActivity$PlaylistAdapter;-><init>(Lcom/qingying/PlayerActivity;)V

    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity$PlaylistAdapter;->this$0:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$1400(Lcom/qingying/PlayerActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity$PlaylistAdapter;->this$0:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/qingying/PlayerActivity;->access$1400(Lcom/qingying/PlayerActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    .line 1
    int-to-long v0, p1

    .line 2
    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object p2, p0, Lcom/qingying/PlayerActivity$PlaylistAdapter;->this$0:Lcom/qingying/PlayerActivity;

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    sget v1, Lcom/qingying/R$layout;->row_playlist_item:I

    .line 12
    .line 13
    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    :goto_0
    iget-object p3, p0, Lcom/qingying/PlayerActivity$PlaylistAdapter;->this$0:Lcom/qingying/PlayerActivity;

    .line 18
    .line 19
    invoke-static {p3}, Lcom/qingying/PlayerActivity;->access$1400(Lcom/qingying/PlayerActivity;)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    check-cast p3, Lcom/qingying/Video;

    .line 28
    .line 29
    sget v1, Lcom/qingying/R$id;->itemName:I

    .line 30
    .line 31
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Landroid/widget/TextView;

    .line 36
    .line 37
    iget-object p3, p3, Lcom/qingying/Video;->name:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 40
    .line 41
    .line 42
    iget-object p3, p0, Lcom/qingying/PlayerActivity$PlaylistAdapter;->this$0:Lcom/qingying/PlayerActivity;

    .line 43
    .line 44
    invoke-static {p3}, Lcom/qingying/PlayerActivity;->access$1500(Lcom/qingying/PlayerActivity;)I

    .line 45
    .line 46
    .line 47
    move-result p3

    .line 48
    if-ne p1, p3, :cond_1

    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    move p1, v0

    .line 53
    :goto_1
    if-eqz p1, :cond_2

    .line 54
    .line 55
    const p3, -0x804b01

    .line 56
    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const p3, -0x221a12

    .line 60
    .line 61
    .line 62
    :goto_2
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 63
    .line 64
    .line 65
    sget p3, Lcom/qingying/R$id;->itemMark:I

    .line 66
    .line 67
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    const/16 v0, 0x8

    .line 75
    .line 76
    :goto_3
    invoke-virtual {p3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    return-object p2
.end method
