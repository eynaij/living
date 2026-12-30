.class public final synthetic Lcom/qingying/e0;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic a:Lcom/qingying/PlayerActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/qingying/e0;->a:Lcom/qingying/PlayerActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/e0;->a:Lcom/qingying/PlayerActivity;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/qingying/PlayerActivity;->q(Lcom/qingying/PlayerActivity;Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
