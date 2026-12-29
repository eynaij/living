.class public final synthetic Lcom/qingying/i0;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Landroid/widget/ImageView;


# direct methods
.method public synthetic constructor <init>(JLandroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/qingying/i0;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/qingying/i0;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/qingying/i0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/qingying/i0;->d:Landroid/widget/ImageView;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/qingying/i0;->c:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/qingying/i0;->d:Landroid/widget/ImageView;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/qingying/i0;->a:J

    .line 6
    .line 7
    iget-object v4, p0, Lcom/qingying/i0;->b:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {v2, v3, v4, v0, v1}, Lcom/qingying/ThumbLoader;->b(JLandroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
