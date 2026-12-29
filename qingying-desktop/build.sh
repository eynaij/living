#!/bin/sh
# 构建轻影桌面版：编译 → jar → 图标 → .deb
set -e
cd "$(dirname "$0")"

VERSION=1.14.0
JAVAC=${JAVAC:-javac}
JAR=${JAR:-jar}
JAVA=${JAVA:-java}

rm -rf out out-test build
mkdir -p out out-test build packaging

echo "==> 编译源码"
$JAVAC --release 17 -encoding UTF-8 -d out $(find src -name "*.java")

echo "==> 打包 jar"
$JAR --create --file build/qingying.jar --main-class qingying.desktop.App -C out .

echo "==> 生成图标"
$JAVAC --release 17 -encoding UTF-8 -cp out -d out-test test/qingying/desktop/BuildIcon.java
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
exec java -Dawt.useSystemAAFontSettings=on -Dswing.aatext=true -jar /usr/lib/qingying/qingying.jar "$@"
LAUNCH
chmod 755 "$APP/usr/bin/qingying"

cat > "$APP/usr/share/applications/qingying.desktop" <<'DESKTOP'
[Desktop Entry]
Type=Application
Name=轻影
GenericName=本地视频播放器
Comment=按文件夹整理本地视频，支持叠放成子文件夹
Exec=/usr/bin/qingying
Icon=qingying
Terminal=false
Categories=AudioVideo;Player;Video;
Keywords=video;player;轻影;视频;
DESKTOP

cat > "$APP/DEBIAN/control" <<CONTROL
Package: qingying
Version: ${VERSION}
Section: video
Priority: optional
Architecture: all
Depends: default-jre | java17-runtime | openjdk-17-jre
Recommends: ffmpeg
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

数据位置：
  ~/.config/qingying/qingying.properties   文件夹名称、排序、层级、收藏、播放记录
  ~/.cache/qingying/thumbs                 视频缩略图缓存
  ~/.cache/qingying/durations.properties   视频时长缓存

可选依赖：
  ffmpeg  用于生成缩略图与读取时长（sudo apt install ffmpeg）
  mpv/vlc 系统未配置默认播放器时用于播放

卸载后上述配置与缓存不会被自动删除，可手动删除。
README

chmod 644 "$APP/usr/share/doc/qingying/README" "$APP/DEBIAN/control"
chmod 755 "$APP/usr/share/applications/qingying.desktop"

echo "==> 构建 deb"
dpkg-deb --build --root-owner-group "$APP" "build/qingying_${VERSION}_all.deb" >/dev/null
echo "==> 完成"
ls -l "build/qingying_${VERSION}_all.deb" build/qingying.jar
