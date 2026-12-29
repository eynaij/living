.class public final synthetic Lcom/qingying/h;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/qingying/MainActivity;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/qingying/MainActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/qingying/h;->a:Lcom/qingying/MainActivity;

    .line 5
    .line 6
    iput p2, p0, Lcom/qingying/h;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/qingying/h;->a:Lcom/qingying/MainActivity;

    .line 2
    .line 3
    iget v1, p0, Lcom/qingying/h;->b:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/qingying/MainActivity;->a(Lcom/qingying/MainActivity;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
