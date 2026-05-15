# Android Demo App 完整教程

## 项目概述

这是一个简单的 Android Demo 应用，包含：
- 顶部标题文字
- "点击计数"按钮（蓝色）- 每次点击增加计数
- "弹出提示"按钮（绿色）- 弹出 Toast 提示
- "重置"按钮（橙色）- 重置计数

## 项目结构

```
android-demo/
├── build.gradle                 # 项目级构建配置
├── settings.gradle              # 项目设置（含阿里云镜像）
├── gradle.properties            # Gradle 属性（支持 AndroidX）
├── local.properties             # Android SDK 路径
├── gradlew / gradlew.bat        # Gradle Wrapper 脚本
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar   # Gradle Wrapper
│       └── gradle-wrapper.properties
└── app/
    ├── build.gradle             # 模块级构建配置
    ├── proguard-rules.pro
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/example/demo/
        │   └── MainActivity.java  # 主活动（Java）
        └── res/
            ├── layout/
            │   └── activity_main.xml  # 界面布局
            ├── values/
            │   ├── colors.xml
            │   └── themes.xml
            ├── drawable/
            │   ├── ic_launcher_background.xml
            │   └── ic_launcher_foreground.xml
            └── mipmap-{hdpi,mdpi,xhdpi,xxhdpi,xxxhdpi}/
                ├── ic_launcher.png
                └── ic_launcher_round.png
```

## 打包 APK

```bash
cd android-demo
./gradlew assembleDebug
```

APK 文件生成在：
```
app/build/outputs/apk/debug/app-debug.apk  (5.3MB)
```

## 发送 APK 到安卓手机

### 方法一：USB 数据线 + ADB（推荐）

1. **开启手机的"开发者选项"和"USB 调试"**
   - 设置 → 关于手机 → 连续点击"版本号"7次
   - 返回设置 → 开发者选项 → 开启"USB 调试"

2. **连接手机到电脑**
   - 用 USB 数据线连接手机
   - 手机弹出"允许 USB 调试？"提示 → 点击"确定"

3. **安装 APK**
   ```bash
   # 确认设备已连接
   ~/Library/Android/sdk/platform-tools/adb devices
   # 应该显示: 设备ID  device
   
   # 安装 APK
   ~/Library/Android/sdk/platform-tools/adb install app/build/outputs/apk/debug/app-debug.apk
   ```

### 方法二：通过微信/QQ/网盘

1. 将 `app-debug.apk` 文件发送到手机（微信文件传输助手、QQ、网盘等）
2. 在手机上下载 APK 文件
3. 点击安装（如果提示"禁止安装未知来源应用"，去设置中允许）

### 方法三：AirDrop（Mac + iPhone 互传不适用）

安卓不支持 AirDrop，请使用方法一或方法二。

## 修改代码

- **修改界面**：编辑 `app/src/main/res/layout/activity_main.xml`
- **修改功能**：编辑 `app/src/main/java/com/example/demo/MainActivity.java`
- 修改后重新运行 `./gradlew assembleDebug` 打包

## 打包 Release 版本（可选）

如果想生成正式发布版 APK：

1. 生成密钥：
   ```bash
   keytool -genkey -v -keystore my-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias my-alias
   ```

2. 在 `app/build.gradle` 的 `android` 块中添加签名配置

3. 运行：
   ```bash
   ./gradlew assembleRelease
   ```

---

**提示**：Debug 版本 APK 可以直接安装使用，无需签名。

## 上传到 Git 远程仓库（GitHub/GitLab/Gitee 等）

### 1. 本地已经初始化好了 Git

项目已在本机完成 Git 初始化和首次提交：
```bash
cd android-demo
git log --oneline  # 查看提交历史
```

### 2. 在 GitHub 上创建远程仓库

去 [github.com](https://github.com) 登录后：
- 点击右上角 `+` → **New repository**
- Repository name 填写 `android-demo`
- 选择 Public 或 Private
- **不要勾选** "Initialize this repository with a README"（我们已有）
- 点击 **Create repository**

### 3. 推送本地代码到远程仓库

创建好后，GitHub 会显示两行命令，复制并执行：

```bash
# 方式一：HTTPS（推荐，简单）
git remote add origin https://github.com/你的用户名/android-demo.git
git branch -M main
git push -u origin main

# 方式二：SSH（需要先配置 SSH Key）
git remote add origin git@github.com:你的用户名/android-demo.git
git branch -M main
git push -u origin main
```

> **注意**：如果用 HTTPS 方式，推送时会弹出窗口让你输入 GitHub 用户名和密码（密码用 **Personal Access Token**，不是登录密码）。
> [生成 Token 教程](https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/managing-your-personal-access-tokens)

### 4. 后续修改后更新代码

```bash
# 三步走
git add .
git commit -m "修改了xxx功能"
git push
```

### 5. 别人下载你的代码

```bash
git clone https://github.com/你的用户名/android-demo.git
cd android-demo
./gradlew assembleDebug   # 直接打包
```
