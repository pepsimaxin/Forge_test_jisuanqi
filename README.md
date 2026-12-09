# Android 计算器（Kotlin + Jetpack Compose）

支持普通计算与科学计算，并适配横竖屏。

## 功能

- 普通计算：`+ - × ÷`、括号（可嵌套）、小数、一元负号、百分号（`x%`=x/100），连续表达式求值与退格/清空。
- 科学计算：`sin cos tan`（DEG/RAD 可切换）、`log`（常用对数）、`ln`、`√`、`x²`、`π`、`e`。函数需带括号，如 `sin(30)`。
- 布局：竖屏为基础键盘；横屏单页同时显示基础键与科学键。
- 状态保留：旋转或进程重建后，表达式与角度模式不丢失（`SavedStateHandle`）。
- 结果显示最多 10 位有效数字，去除无意义尾零；非法输入/除零显示“错误”，下一次按键恢复输入。

## 环境要求

- JDK 21（`JAVA_HOME` 已配置）。
- Android SDK：Platform 35、Build-Tools 35.0.0（`ANDROID_HOME` 指向 SDK 根目录）。
- 首次构建需联网下载 Gradle 发行版（8.9）与依赖。

## 构建

```bash
./gradlew assembleDebug
```

产物：`app/build/outputs/apk/debug/app-debug.apk`。

## 单元测试

```bash
./gradlew test
```

仅 JVM 单元测试（位于 `app/src/test`，覆盖引擎四则/括号/小数/负号/百分号/函数/常量/错误处理及 ViewModel 状态逻辑）；当前不设覆盖率要求。

## 运行

安装 debug APK 到 Android 设备或模拟器（minSdk 26、targetSdk 35）：

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## 代码结构

- `app/src/main/java/com/forge/calculator/engine`：表达式引擎（`Tokenizer`、`Parser`、`Evaluator`、`NumberFormatter`、`AngleMode`、`CalcException`），纯 Kotlin，不依赖 Android。
- `app/src/main/java/com/forge/calculator/ui`：Compose UI（`CalculatorScreen`、`DisplayArea`、`StandardKeypad`、`ScienceKeypad`）与 `CalculatorViewModel`。
- `app/src/test/java`：引擎与 ViewModel 单元测试。
