.class public final synthetic Lcom/qingying/t;
.super Ljava/lang/Object;
.source "r8-map-id-45646bc960fc28501e4c254ae0ec400a6cca53b4ca1ac4db61aca7150a272efc"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/qingying/t;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/qingying/t;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/qingying/t;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/qingying/t;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/text/Collator;

    .line 9
    .line 10
    check-cast p1, Lcom/qingying/Video;

    .line 11
    .line 12
    check-cast p2, Lcom/qingying/Video;

    .line 13
    .line 14
    invoke-static {v0, p1, p2}, Lcom/qingying/VideoStore;->a(Ljava/text/Collator;Lcom/qingying/Video;Lcom/qingying/Video;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1

    .line 19
    :pswitch_0
    iget-object v0, p0, Lcom/qingying/t;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lorg/json/JSONObject;

    .line 22
    .line 23
    check-cast p1, Ljava/lang/String;

    .line 24
    .line 25
    check-cast p2, Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v0, p1, p2}, Lcom/qingying/PlayHistoryStore;->a(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    return p1

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
