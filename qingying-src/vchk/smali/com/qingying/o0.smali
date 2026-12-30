.class public final synthetic Lcom/qingying/o0;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# instance fields
.field public final synthetic a:Lcom/qingying/VideoListActivity;

.field public final synthetic b:Landroid/widget/ListView;


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/VideoListActivity;Landroid/widget/ListView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/qingying/o0;->a:Lcom/qingying/VideoListActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/qingying/o0;->b:Landroid/widget/ListView;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/qingying/o0;->a:Lcom/qingying/VideoListActivity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/qingying/o0;->b:Landroid/widget/ListView;

    .line 4
    .line 5
    move-object v2, p1

    .line 6
    move-object v3, p2

    .line 7
    move v4, p3

    .line 8
    move-wide v5, p4

    .line 9
    invoke-static/range {v0 .. v6}, Lcom/qingying/VideoListActivity;->g(Lcom/qingying/VideoListActivity;Landroid/widget/ListView;Landroid/widget/AdapterView;Landroid/view/View;IJ)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method
