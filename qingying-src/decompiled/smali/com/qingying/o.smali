.class public final synthetic Lcom/qingying/o;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/view/View$OnDragListener;


# instance fields
.field public final synthetic a:Lcom/qingying/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/MainActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/qingying/o;->a:Lcom/qingying/MainActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onDrag(Landroid/view/View;Landroid/view/DragEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/o;->a:Lcom/qingying/MainActivity;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/qingying/MainActivity;->b(Lcom/qingying/MainActivity;Landroid/view/View;Landroid/view/DragEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
