# 安卓设置启动器
一键打开 Android 原生系统设置。

单一 Android Activity 启动标准 `android.settings.SETTINGS` Intent；成功即退出启动器，系统不允许或无入口时显示错误。没有任何网络权限、遥测、服务、后台任务、系统设置写入或私有组件调用。已在一台 PICO Space Pro（PICO OS6）真机确认启动器成功打开 Android 原生系统设置；其他设备及系统版本未测试。与 PICO Store Lab 无关。

## 从源码构建
安装 JDK 17、Android SDK Platform 37 与官方 Android Build Tools；设置 ANDROID_HOME 或 IDE SDK 路径。运行 `gradlew.bat assembleRelease`（Windows）或 `./gradlew assembleRelease`。Gradle 9.6.0、AGP 9.4.0、公共 Google/Maven Central/Gradle Plugin Portal。输出 app/build/outputs/apk/release/app-release-unsigned.apk。正式发行 APK 在独立本地签名后提供，私钥不属于仓库；自行构建可用自己的签名。不得将不同签名 APK 覆盖同包已装版本。

## 验证
本地 Java 逻辑测试覆盖启动一次、系统拒绝及入口不可用。PICO Space Pro（OS6）已完成一次真实启动验证；没有改变任何系统设置。测试可用 javac 编译 app/src/main/java/dev/bobotea/os6settings/SettingsLaunch.java 与 tests/SettingsLaunchTest.java，并运行 dev.bobotea.os6settings.SettingsLaunchTest。