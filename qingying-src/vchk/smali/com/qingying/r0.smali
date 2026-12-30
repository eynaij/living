.class public final synthetic Lcom/qingying/r0;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/util/function/ToIntFunction;


# instance fields
.field public final synthetic a:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/qingying/r0;->a:Ljava/util/List;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final applyAsInt(Ljava/lang/Object;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/qingying/r0;->a:Ljava/util/List;

    .line 2
    .line 3
    check-cast p1, Lcom/qingying/Folder;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/qingying/VideoListActivity;->d(Ljava/util/List;Lcom/qingying/Folder;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
