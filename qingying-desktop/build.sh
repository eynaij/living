#!/bin/sh
# 构建轻影桌面版：编译 → jar → 图标 → .deb
set -e
cd "$(dirname "$0")"

VERSION=1.14.0-13
JAVAC=${JAVAC:-javac}
JAR=${JAR:-jar}
JAVA=${JAVA:-java}

rm -rf out out-test build
mkdir -p out out-test build packaging

echo "==> 编译源码（字节码按 Java 8，兼容 Ubuntu 20.04 及以上）"
$JAVAC --release 8 -Xlint:-options -encoding UTF-8 -d out $(find src -name "*.java")

echo "==> 打包 jar"
$JAR --create --file build/qingying.jar --main-class qingying.desktop.App -C out .

echo "==> 生成图标"
$JAVAC --release 8 -Xlint:-options -encoding UTF-8 -cp out -d out-test test/qingying/desktop/BuildIcon.java
$JAVA -cp out:out-test qingying.desktop.BuildIcon packaging/qingying.png

echo "==> 组装 deb 目录"
APP=build/qingying_${VERSION}_all
rm -rf "$APP"
mkdir -p "$APP/DEBIAN" \
         "$APP/usr/lib/qingying" \
         "$APP/usr/bin" \
         "$APP/usr/share/applications" \
         "$APP/usr/share/icons/hicolor/256x256/apps" \
         "$APP/usr/share/doc/qingying"

cp build/qingying.jar "$APP/usr/lib/qingying/qingying.jar"
cp packaging/qingying.png "$APP/usr/share/icons/hicolor/256x256/apps/qingying.png"

cat > "$APP/usr/bin/qingying" <<'LAUNCH'
#!/bin/sh
# 轻影启动器：自动寻找可用的 Java，失败时弹窗提示并写入日志
JAR=/usr/lib/qingying/qingying.jar
LOG_DIR="${XDG_CACHE_HOME:-$HOME/.cache}/qingying"
LOG="$LOG_DIR/launch.log"
mkdir -p "$LOG_DIR" 2>/dev/null

fail() {
    printf '轻影启动失败：%s\n' "$1" | tee -a "$LOG" >&2
    if [ -n "$DISPLAY" ] && command -v zenity >/dev/null 2>&1; then
        zenity --error --title="轻影" --width=460 --text="$1" 2>/dev/null
    elif [ -n "$DISPLAY" ] && command -v kdialog >/dev/null 2>&1; then
        kdialog --title="轻影" --error "$1" 2>/dev/null
    fi
    exit 1
}

[ -r "$JAR" ] || fail "缺少程序文件 $JAR，请重新安装轻影。"

if [ -n "$JAVA_HOME" ] && [ -x "$JAVA_HOME/bin/java" ]; then
    JAVA_HOME_BIN="$JAVA_HOME/bin/java"
else
    JAVA_HOME_BIN=""
fi

JAVA_BIN=""
for candidate in "$JAVA_HOME_BIN" "$(command -v java 2>/dev/null)" \
        /usr/lib/jvm/*/bin/java /opt/*/bin/java /snap/*/current/bin/java; do
    [ -n "$candidate" ] || continue
    [ -x "$candidate" ] || continue
    if "$candidate" -version >/dev/null 2>&1; then
        JAVA_BIN="$candidate"
        break
    fi
done
[ -n "$JAVA_BIN" ] || fail "没有找到可用的 Java 运行环境。
请先在终端执行：sudo apt install default-jre"

if [ -z "$DISPLAY" ] && [ -z "$WAYLAND_DISPLAY" ]; then
    fail "没有检测到图形桌面（DISPLAY 与 WAYLAND_DISPLAY 都为空）。
请在 Ubuntu 桌面里启动轻影。"
fi

: > "$LOG"
# Java 16 起强封装，内置播放器需要读取 AWT 的 X11 窗口号才能把画面嵌进窗口
JAVA_MAJOR=$("$JAVA_BIN" -version 2>&1 | sed -n 's/.*version "\([0-9][0-9]*\).*/\1/p' | head -1)
OPENS=""
if [ -n "$JAVA_MAJOR" ] && [ "$JAVA_MAJOR" -ge 16 ] 2>/dev/null; then
    OPENS="--add-opens=java.desktop/sun.awt.X11=ALL-UNNAMED"
fi
"$JAVA_BIN" $OPENS -Dawt.useSystemAAFontSettings=on -Dswing.aatext=true \
    -Djava.awt.headless=false -Dfile.encoding=UTF-8 -Dsun.jnu.encoding=UTF-8 \
    -jar "$JAR" "$@" >>"$LOG" 2>&1
status=$?
if [ "$status" -ne 0 ]; then
    fail "程序异常退出（状态码 $status）。日志：$LOG
$(tail -n 4 "$LOG")"
fi
exit 0
LAUNCH
chmod 755 "$APP/usr/bin/qingying"

cat > "$APP/usr/share/applications/qingying.desktop" <<'DESKTOP'
[Desktop Entry]
Type=Application
Name=轻影
GenericName=本地视频播放器
Comment=按文件夹整理本地视频，支持叠放成子文件夹
Exec=/usr/bin/qingying %U
TryExec=/usr/bin/qingying
StartupWMClass=qingying
Icon=qingying
Terminal=false
Categories=AudioVideo;Player;Video;
MimeType=video/*;
Keywords=video;player;轻影;视频;
DESKTOP

cat > "$APP/DEBIAN/postinst" <<'POSTINST'
#!/bin/sh
set -e
# 刷新应用菜单与图标缓存，装好后可以直接在应用列表里右键「添加到收藏夹」
if command -v update-desktop-database >/dev/null 2>&1; then
    update-desktop-database -q /usr/share/applications || true
fi
if command -v gtk-update-icon-cache >/dev/null 2>&1; then
    gtk-update-icon-cache -q -t -f /usr/share/icons/hicolor || true
fi
exit 0
POSTINST
chmod 755 "$APP/DEBIAN/postinst"

cat > "$APP/DEBIAN/control" <<CONTROL
Package: qingying
Version: ${VERSION}
Section: video
Priority: optional
Architecture: all
Depends: default-jre | java8-runtime | java11-runtime | java17-runtime | java21-runtime,
 mpv, libxtst6, libxi6, libxrender1, libfontconfig1, libfreetype6
Recommends: ffmpeg, zenity
Maintainer: qingying <qingying@localhost>
Installed-Size: $(du -sk "$APP" | cut -f1)
Description: 轻影 - 本地视频文件夹管理器与播放器
 轻影把本机视频按文件夹整理，支持文件夹拖动排序、把文件夹叠放成
 子文件夹、视频跨文件夹移动、自建文件夹、收藏与播放记录。
 使用系统默认播放器播放视频，缩略图由 ffmpeg 生成（可选）。
CONTROL

cat > "$APP/usr/share/doc/qingying/README" <<'README'
轻影桌面版（Ubuntu）

启动：应用菜单搜索「轻影」，或在终端执行 qingying
      在应用列表里右键「轻影」→ 添加到收藏夹，即可固定到 Ubuntu 左侧 dock。

扫描范围：
  只扫描 ~/Desktop、~/Downloads、~/Documents、~/Videos、~/Pictures
  （中文系统自动识别 ~/桌面、~/下载、~/文档、~/视频、~/图片），
  显示其中含视频的文件夹；其他位置点右上角「＋ 目录」添加。
  隐藏目录和 *.dir 缓存目录不会被扫描。

层级：
  按磁盘目录结构逐级展示：顶层是上面这几个目录，点进去看子文件夹，
  一直到底层才是视频；返回按钮、ESC 或鼠标后退键逐级返回上一层。

界面缩放：
  默认按系统缩放比例自动放大界面（读取 Xft.dpi、GDK_SCALE、
  GNOME 文字缩放、KDE ScaleFactor），高分屏上不会再出现字太小。
  仍觉得小或大时，点右上角「A±」选择 100%–200%，立即生效并记住选择。

外部调用：
  用文件管理器选择「用轻影打开」视频，或执行 qingying /path/to/video.mp4，
  会跳过文件夹列表直接进入播放界面；传入目录则直接打开该目录。
  直接播放时关掉播放器窗口即退出程序。

返回：
  ESC 或鼠标侧键（后退键）从文件夹详情返回列表；
  播放中按鼠标侧键直接关闭播放器回到视频列表。

播放：
  双击视频由轻影内置播放器播放（mpv 画面嵌入轻影窗口）。
  顶部：收藏、截屏（存到 ~/图片/轻影截图）、上一集 / 下一集、全屏。
  底部：播放/暂停、±10 秒、逐帧前后、减速 / 倍速 / 加速（0.25×–5×）、进度、音量。
  快捷键：空格暂停，←/→ 快退快进 5 秒，Shift+←/→ 逐帧，[ ] 调倍速，
          S 截屏，F 全屏，Esc 退出全屏或关闭播放器。
  倍速会记住，下次播放沿用。
  画面上双击暂停/继续，滚轮调音量；播放结束不关窗口，自动回到开头并暂停。
  画面进程意外退出会自动重启并续播；异常堆栈记录在 ~/.cache/qingying/error.log。

数据位置：
  ~/.config/qingying/qingying.properties   文件夹名称、排序、层级、收藏、播放记录
  ~/.cache/qingying/thumbs                 视频缩略图缓存
  ~/.cache/qingying/durations.properties   视频时长缓存

可选依赖：
  ffmpeg  用于生成缩略图与读取时长（sudo apt install ffmpeg）
  mpv     内置播放器（安装包已自动安装，缺它时退回系统播放器）

卸载后上述配置与缓存不会被自动删除，可手动删除。
README

chmod 644 "$APP/usr/share/doc/qingying/README" "$APP/DEBIAN/control"
chmod 755 "$APP/usr/share/applications/qingying.desktop"

echo "==> 构建 deb"
dpkg-deb --build --root-owner-group "$APP" "build/qingying_${VERSION}_all.deb" >/dev/null
echo "==> 完成"
ls -l "build/qingying_${VERSION}_all.deb" build/qingying.jar
