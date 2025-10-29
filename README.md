# Age Checker Demo（年龄验证与视频播放列表）

本项目是一个基于 Spring Boot + Thymeleaf 的演示应用：
- 首页进行生日输入与年龄验证（需满 18 岁）。
- 验证通过后进入视频播放页面，支持播放列表选择不同视频。

## 准备环境
- 安装 `Java 17+`（建议 17 或以上）。
- Windows 下无需单独安装 Maven，项目内提供 `mvnw.cmd`。

## 目录结构与资源放置
- 视频文件请放入：`src/main/resources/static/videos/`
- 加载与编译说明：播放列表通过后端接口动态扫描该目录下的 `.mp4` 文件，但读取的是“打包进 JAR 的资源”。因此，新增/删除视频需要在打包前完成；若在打包后才添加/删除文件，需要重新构建打包后才会生效：`mvnw.cmd clean package -DskipTests`。
- 正确操作流程：
  1) 将 `.mp4` 文件放入 `src/main/resources/static/videos/`
  2) 构建：`mvnw.cmd clean package -DskipTests`
  3) 运行：`java -jar target\IntelliJIdeaProject1_Age_Checkerdemo-0.0.1-SNAPSHOT.jar`
  4) 手动打开：`http://localhost:8081/`
- 命名与格式建议：仅支持 `.mp4`；显示名称会去掉 `.mp4` 并把下划线替换为空格。建议使用英文、数字、下划线命名，避免特殊字符导致路径/编码问题。
- 可选扩展：如需“无需重打包即可识别新文件”，可以改为从外部文件夹（例如 `D:/videos/`）读取并配置静态资源指向该目录；如需此方案我可以帮你改造。

## 快速开始
1. 构建打包
   - 在项目根目录执行：
     ```bash
     mvnw.cmd clean package -DskipTests
     ```
   - 成功后生成可运行 JAR：`target/IntelliJIdeaProject1_Age_Checkerdemo-0.0.1-SNAPSHOT.jar`

2. 运行应用（统一端口为 8081）
  - 直接运行 JAR（默认 8081）：
    ```bash
    java -jar target\IntelliJIdeaProject1_Age_Checkerdemo-0.0.1-SNAPSHOT.jar
    ```
    手动在浏览器打开：`http://localhost:8081/`
  - 如需修改端口：
    ```bash
    java -jar target\IntelliJIdeaProject1_Age_Checkerdemo-0.0.1-SNAPSHOT.jar --server.port=9090
    ```
  - 停止应用：在运行命令的窗口按 `Ctrl + C` 退出。

## 使用说明
- 打开首页，输入生日（格式 `yyyy-MM-dd`），点击提交。
- 验证通过后进入“欢迎进入”页面：
  - 页面包含 HTML5 视频播放器和“播放列表”。
  - 点击播放列表中的条目即可切换视频。
  - 支持“停止服务”按钮，用于在本机快速关闭服务进程。

## 实现说明
- 前端模板：
  - 首页：`templates/index.html`（增加了日期范围、即时校验和提示）
  - 播放页：`templates/success.html`（改造为播放器 + 播放列表）
- 样式：`static/css/style.css`（增加播放列表样式、错误提示样式）
- 后端接口：
  - `GET /api/videos`：返回位于 `static/videos/` 下的所有 `.mp4` 视频列表（名称与 URL）。
  - 视频文件通过 Spring Boot 静态资源直接访问：`/videos/<文件名>`。

## 常见问题
- 播放列表为空：
  - 请确认 `.mp4` 文件已放在 `src/main/resources/static/videos/` 目录。
- 视频无法播放：
  - 请确认文件扩展名为 `.mp4` 且文件未损坏。
- 端口冲突（默认 8081）：
  - 关闭已占用该端口的进程；或使用 `--server.port=<端口>` 指定其他端口。
  - 如需手动查找并结束进程：
    - 查找占用端口的 PID：`netstat -ano | findstr :8081`
    - 结束进程：`taskkill /PID <PID> /F`

## 开发与扩展建议
- 如需更友好的播放名称，可调整 `VideoController` 的 `sanitizeName` 函数或改为读取外部配置。
- 如需支持更多格式，修改资源匹配规则并在前端根据 MIME 类型设置 `video` 源类型。

---
如遇问题或需要进一步优化界面（例如分组、缩略图、自动下一集等），可以继续告诉我你的需求。