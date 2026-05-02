# 🎨 AndroidPaint - 安卓绘画软件

一款功能丰富的安卓绘画应用，支持多种笔刷、图层管理、颜色选择等专业绘图功能。

## ✨ 功能特性

- 🖌️ **多种笔刷** — 铅笔、马克笔、喷枪、毛笔、橡皮擦等
- 📚 **图层管理** — 新建、删除、合并、调整透明度
- 🎨 **调色板** — 自由选择颜色，支持最近使用颜色
- ↩️ **撤销/重做** — 无限撤销重做
- 📷 **导入图片** — 从相册导入图片作为画布或图层
- 💾 **导出分享** — 导出 PNG/JPEG 格式，支持分享
- ✏️ **画笔设置** — 调节笔刷大小、透明度、压力感应
- 🔍 **画布缩放** — 双指缩放、平移

## 🛠️ 技术栈

| 技术 | 用途 |
|:---|:---|
| **Kotlin** | 主要开发语言 |
| **Jetpack Compose** | UI 框架 |
| **Canvas API** | 绘图引擎 |
| **ViewModel + LiveData** | 状态管理 |
| **Room** | 本地数据持久化 |
| **Coroutines** | 异步处理 |

## 📁 项目结构

```
app/
├── src/main/java/com/jiafenbu/androidpaint/
│   ├── MainActivity.kt          # 主活动
│   ├── ui/
│   │   ├── MainScreen.kt        # 主界面
│   │   ├── canvas/
│   │   │   ├── DrawingCanvas.kt # 画布组件
│   │   │   └── CanvasViewModel.kt
│   │   ├── toolbar/
│   │   │   ├── ToolBar.kt       # 工具栏
│   │   │   └── ToolBarViewModel.kt
│   │   ├── layers/
│   │   │   ├── LayerPanel.kt    # 图层面板
│   │   │   └── LayerViewModel.kt
│   │   └── colorpicker/
│   │       └── ColorPicker.kt   # 颜色选择器
│   ├── model/
│   │   ├── Brush.kt             # 笔刷模型
│   │   ├── Layer.kt             # 图层模型
│   │   └── DrawingPath.kt      # 绘制路径
│   └── utils/
│       ├── ImageUtils.kt        # 图片工具
│       └── FileUtils.kt         # 文件工具
├── src/main/res/
└── build.gradle.kts
```

## 🚀 构建与运行

1. 克隆项目
```bash
git clone https://github.com/jiafenbu-dot/AndroidPaint.git
```

2. 用 Android Studio 打开

3. 同步 Gradle 依赖

4. 连接设备或启动模拟器运行

## 📋 开发计划

- [x] 项目初始化
- [ ] 基础绘图引擎
- [ ] 笔刷系统
- [ ] 图层管理
- [ ] 颜色选择器
- [ ] 撤销/重做
- [ ] 导入/导出
- [ ] 发布到 Google Play

## 📄 许可证

MIT License

---

**☀️ 阳光小暖 · 用代码画出精彩世界 🎨**
