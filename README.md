# 网络天气应用（Android 实验八）

> 姓名：李逸凡　学号：2024110518　课程：Android 移动应用开发

## 项目简介

基于 Kotlin + Jetpack Compose 实现的网络天气应用。应用启动后在后台线程读取本地
`assets/cities.json`，使用 Gson 解析城市列表并展示；点击城市后进入天气详情页，通过
Retrofit 请求 Open-Meteo 天气接口，显示实时天气与未来 7 天预报。

## 功能特性

- 多线程（协程 IO 调度器）读取本地城市列表 JSON，Gson 反序列化为 `City` 对象
- 主界面展示 22 个城市，支持按城市名 / 省份搜索
- 选择城市进入第二个界面，显示城市简介、实时温度、体感温度、天气现象、湿度、
  风速风向、气压、降水、日出日落、紫外线与降水概率
- 未来 7 天天气预报（天气图标、最高/最低温、降水概率）
- 加载中、请求失败重试、手动刷新（右上角刷新按钮）
- 全部天气图标为本地矢量图，按 WMO 天气代码映射

## 技术栈

- Kotlin 2.2 + Jetpack Compose（Material 3）
- Retrofit 2.11 + Gson 转换器 + OkHttp 日志拦截器
- Kotlin Coroutines / `Dispatchers.IO`
- Navigation Compose（两个界面）
- MVVM：`ViewModel` + `StateFlow` + 密封类 UI 状态

## 数据来源

[Open-Meteo](https://open-meteo.com/) 免费天气 API，无需注册或 API Key：
`https://api.open-meteo.com/v1/forecast`

## 运行方式

使用 Android Studio 打开项目并运行，或执行：

```bash
./gradlew assembleDebug
```

生成 APK：`app/build/outputs/apk/debug/app-debug.apk`

环境：minSdk 24，targetSdk 36，compileSdk 37.1，JDK 21。

## 项目结构

```
app/src/main/
├── assets/cities.json                 # 本地城市列表（22 个城市，含经纬度与简介）
├── java/com/example/a2024110518/
│   ├── MainActivity.kt                # 单 Activity + Navigation Compose
│   ├── data/
│   │   ├── City.kt                    # 城市数据模型
│   │   ├── CityRepository.kt          # IO 线程读取 JSON + Gson 解析
│   │   ├── WeatherApi.kt              # Retrofit 接口
│   │   ├── RetrofitClient.kt          # Retrofit / OkHttp 配置
│   │   ├── WeatherModels.kt           # 天气响应数据模型
│   │   ├── WeatherRepository.kt       # 天气请求封装
│   │   └── WeatherCode.kt             # WMO 代码 -> 中文描述 + 本地图标
│   └── ui/
│       ├── CityListScreen.kt          # 城市列表界面
│       ├── WeatherDetailScreen.kt     # 天气详情界面
│       ├── CityListViewModel.kt
│       ├── WeatherViewModel.kt
│       └── CommonComponents.kt        # 加载 / 错误 / 重试组件
└── res/drawable/ic_weather_*.xml      # 本地天气图标
```

## 界面截图

城市列表与天气详情：

![城市列表与天气详情](screenshots/app_list_detail.png)

未来 7 天预报：

![未来 7 天预报](screenshots/app_forecast.png)

## 实验报告

实验报告见仓库根目录：`实验八+网络天气应用.docx`

## 仓库地址

https://github.com/rainfalling6/2024110518-weather
