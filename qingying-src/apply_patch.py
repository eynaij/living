import os

BASE = "/workspace/qingying-src/decompiled"


def patch(rel, old, new):
    path = os.path.join(BASE, rel)
    with open(path, encoding="utf-8") as f:
        src = f.read()
    hits = src.count(old)
    if hits != 1:
        raise SystemExit("%s: expected 1 match, got %d" % (rel, hits))
    with open(path, "w", encoding="utf-8") as f:
        f.write(src.replace(old, new, 1))
    print("patched", rel)


PA = "smali/com/qingying/PlayerActivity.smali"

patch(PA, r""".method private captureFrame()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->prepared:Z""",
      r""".method private captureFrame()V
    .locals 5

    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    move-result v4

    if-nez v4, :member_ok

    const-string v4, "\u5c4f\u5e55\u622a\u56fe"

    invoke-static {p0, v4}, Lcom/qingying/MemberGate;->show(Landroid/app/Activity;Ljava/lang/String;)V

    return-void

    :member_ok
    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->prepared:Z""")

patch(PA, r""".method private cycleSpeed()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z""",
      r""".method private cycleSpeed()V
    .locals 7

    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    move-result v6

    if-nez v6, :member_ok

    const-string v6, "\u500d\u901f\u64ad\u653e"

    invoke-static {p0, v6}, Lcom/qingying/MemberGate;->show(Landroid/app/Activity;Ljava/lang/String;)V

    const/4 v6, 0x1

    invoke-direct {p0, v6}, Lcom/qingying/PlayerActivity;->setControlsVisible(Z)V

    return-void

    :member_ok
    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z""")

patch(PA, r""".method private synthetic lambda$new$4()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;""",
      r""".method private synthetic lambda$new$4()V
    .locals 4

    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    move-result v3

    if-nez v3, :member_ok

    const-string v3, "\u500d\u901f\u64ad\u653e"

    invoke-static {p0, v3}, Lcom/qingying/MemberGate;->show(Landroid/app/Activity;Ljava/lang/String;)V

    return-void

    :member_ok
    .line 1
    iget-object v0, p0, Lcom/qingying/PlayerActivity;->player:Landroid/media/MediaPlayer;""")

patch(PA, r""".method private toggleSpeedLock()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z""",
      r""".method private toggleSpeedLock()V
    .locals 5

    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    move-result v4

    if-nez v4, :member_ok

    const-string v4, "\u500d\u901f\u64ad\u653e"

    invoke-static {p0, v4}, Lcom/qingying/MemberGate;->show(Landroid/app/Activity;Ljava/lang/String;)V

    return-void

    :member_ok
    .line 1
    iget-boolean v0, p0, Lcom/qingying/PlayerActivity;->speedLocked:Z""")

patch(PA, r""".method public onCreate(Landroid/os/Bundle;)V
    .locals 4""",
      r""".method public onCreate(Landroid/os/Bundle;)V
    .locals 5""")

patch(PA, r"""    .line 132
    iput v0, p0, Lcom/qingying/PlayerActivity;->speed:F

    .line 133""",
      r"""    .line 132
    iput v0, p0, Lcom/qingying/PlayerActivity;->speed:F

    invoke-static {p0}, Lcom/qingying/MemberStore;->isActive(Landroid/content/Context;)Z

    move-result v4

    if-nez v4, :speed_member_ok

    const/high16 v4, 0x3f800000    # 1.0f

    iput v4, p0, Lcom/qingying/PlayerActivity;->speed:F

    :speed_member_ok
    .line 133""")

patch("smali/com/qingying/MemberGate.smali",
      r'''    const-string p1, "\u9700\u8981\u5f00\u901a\u4f1a\u5458\u3002\n\n\u4f1a\u5458\u5305\u542b\uff1a\u6587\u4ef6\u5939\u5d4c\u5957\u3001\u89c6\u9891\u8de8\u6587\u4ef6\u5939\u79fb\u52a8\u3001\u81ea\u5efa\u6587\u4ef6\u5939\u6570\u91cf\u4e0d\u9650\u3002"''',
      r'''    const-string p1, "\u9700\u8981\u5f00\u901a\u4f1a\u5458\u3002\n\n\u4f1a\u5458\u5305\u542b\uff1a\u500d\u901f\u64ad\u653e\u3001\u5c4f\u5e55\u622a\u56fe\u3001\u6587\u4ef6\u5939\u5d4c\u5957\u3001\u89c6\u9891\u8de8\u6587\u4ef6\u5939\u79fb\u52a8\u3001\u81ea\u5efa\u6587\u4ef6\u5939\u6570\u91cf\u4e0d\u9650\u3002"''')

patch("res/layout/activity_member.xml",
      'android:text="· 文件夹可以拖进另一个文件夹，形成多层结构\\n· 视频可以在任意文件夹之间移动、恢复原文件夹\\n· 自建文件夹数量不限（免费版最多 3 个）\\n\\n免费版仍可正常浏览、播放、收藏、记录进度、重命名与拖动排序。"',
      'android:text="· 倍速播放（0.5x–2x，含长按 3x 快进）\\n· 屏幕截图，一键保存当前画面到相册\\n· 文件夹可以拖进另一个文件夹，形成多层结构\\n· 视频可以在任意文件夹之间移动、恢复原文件夹\\n· 自建文件夹数量不限（免费版最多 3 个）\\n\\n免费版仍可正常浏览、播放、收藏、记录进度、重命名与拖动排序。"')

patch("res/layout/activity_player.xml",
      'android:text="双击暂停 · 左侧调亮度 · 右侧调音量\\n长按右加速 · 长按左快退 · 点左看列表"',
      'android:text="双击暂停 · 左侧调亮度 · 右侧调音量\\n长按右加速（会员） · 长按左快退 · 点左看列表"')

patch("apktool.yml", "  versionCode: 30\n  versionName: 1.16.0",
      "  versionCode: 31\n  versionName: 1.16.1")

print("all patches applied")
