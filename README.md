# ETL Monitor & Alert — Android App

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" />
  <img src="https://img.shields.io/badge/Language-Java-orange?logo=java" />
  <img src="https://img.shields.io/badge/Architecture-MVVM-blue" />
  <img src="https://img.shields.io/badge/Database-Room-purple" />
  <img src="https://img.shields.io/badge/Min%20SDK-API%2026-brightgreen" />
  <img src="https://img.shields.io/badge/Status-In%20Development-yellow" />
</p>

A professional **ETL (Extract, Transform, Load) Pipeline Monitoring** Android application built with Java, XML, MVVM architecture, Room Database, and MPAndroidChart. Monitor your data pipelines in real-time with an intuitive dashboard, job tracking, execution history, alerts, and log viewer.

---

## 📱 Screenshots

> _Screenshots will be added after full build_

---

## ✨ Features

### ✅ Completed
- 🔐 **Login Screen** — Validation, remember-me, simulated auth (ready for real API)
- 🌟 **Splash Screen** — Auto-login if remember-me is checked
- 📊 **Dashboard** — 8 real-time stat cards + Pie chart + 7-day Bar chart
- 🗂 **Navigation Drawer** — Smooth navigation across all sections
- 🏗 **MVVM Architecture** — ViewModel + LiveData + Repository pattern
- 🗄 **Room Database** — Local persistence for Jobs, Executions, Logs
- 🧪 **Mock Data** — 8 ETL jobs pre-seeded (no backend required)

### 🔄 In Progress
- 📋 Job List — RecyclerView with search & filter
- 🔍 Job Detail — Pipeline flow visualization
- 📜 Execution History — Full run history with filters
- 🚨 Alerts & Failures — Failed jobs with retry support
- 📝 ETL Logs — INFO / WARNING / ERROR / DEBUG viewer

---

## 🏗 Architecture

```
┌─────────────────────────────────────────────────────────┐
│                    UI Layer (View)                       │
│   Activities / Fragments / Adapters / XML Layouts       │
└────────────────────────┬────────────────────────────────┘
                         │ observes LiveData
┌────────────────────────▼────────────────────────────────┐
│                  ViewModel Layer                         │
│        DashboardViewModel / JobListViewModel / ...      │
└────────────────────────┬────────────────────────────────┘
                         │ calls
┌────────────────────────▼────────────────────────────────┐
│                 Repository Layer                         │
│              ETLRepository (single source of truth)     │
└──────────┬─────────────────────────────┬────────────────┘
           │                             │
┌──────────▼──────────┐     ┌────────────▼───────────────┐
│   Room Database      │     │     Retrofit API Client     │
│  ETLJob / Execution  │     │  (ready for real backend)   │
│  ETLLog + 3 DAOs    │     │  + MockDataProvider         │
└─────────────────────┘     └────────────────────────────┘
```

---

## 🗂 Project Structure

```
app/src/main/
├── java/com/etlmonitor/app/
│   ├── activities/
│   │   ├── SplashActivity.java
│   │   ├── LoginActivity.java
│   │   └── MainActivity.java          ← Navigation Drawer host
│   ├── fragments/
│   │   └── DashboardFragment.java     ← Stat cards + Charts
│   ├── models/
│   │   ├── ETLJob.java                ← Room @Entity
│   │   ├── ETLExecution.java          ← Room @Entity
│   │   ├── ETLLog.java                ← Room @Entity
│   │   └── DashboardStats.java        ← Stats POJO
│   ├── database/
│   │   ├── AppDatabase.java           ← Room Database singleton
│   │   └── dao/
│   │       ├── ETLJobDao.java
│   │       ├── ETLExecutionDao.java
│   │       └── ETLLogDao.java
│   ├── repository/
│   │   └── ETLRepository.java         ← Data access layer
│   ├── api/
│   │   └── MockDataProvider.java      ← 8 mock ETL jobs
│   ├── viewmodel/
│   │   └── DashboardViewModel.java
│   ├── utils/
│   │   ├── Constants.java
│   │   ├── DateUtils.java
│   │   ├── StatusUtils.java
│   │   └── PreferenceManager.java
│   └── notifications/
│       └── NotificationHelper.java
└── res/
    ├── layout/
    │   ├── activity_splash.xml
    │   ├── activity_login.xml
    │   ├── activity_main.xml          ← DrawerLayout
    │   ├── fragment_dashboard.xml     ← 8 cards + 2 charts
    │   └── nav_header.xml
    ├── menu/
    │   └── nav_drawer_menu.xml
    ├── drawable/                      ← 10 shape drawables
    └── values/
        ├── colors.xml
        ├── strings.xml
        ├── themes.xml
        └── dimens.xml
```

---

## 🧰 Tech Stack

| Technology | Usage |
|---|---|
| **Java** | Primary language |
| **XML** | UI layouts |
| **MVVM** | Architecture pattern |
| **Room 2.6.1** | Local SQLite database |
| **LiveData** | Reactive UI updates |
| **ViewModel** | Lifecycle-aware state |
| **Retrofit 2.9.0** | REST API layer (ready) |
| **OkHttp 4.12.0** | HTTP client |
| **Gson** | JSON parsing |
| **MPAndroidChart 3.1.0** | Pie + Bar charts |
| **Material Components 1.11.0** | UI components |
| **RecyclerView** | Job / log lists |
| **CardView** | Stat cards |
| **SwipeRefreshLayout** | Pull-to-refresh |
| **Navigation Drawer** | Screen navigation |

---

## 📦 Dependencies (app/build.gradle)

```groovy
dependencies {
    // AndroidX
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.11.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.recyclerview:recyclerview:1.3.2'
    implementation 'androidx.cardview:cardview:1.0.0'
    implementation 'androidx.swiperefreshlayout:swiperefreshlayout:1.1.0'

    // Lifecycle
    implementation 'androidx.lifecycle:lifecycle-viewmodel:2.7.0'
    implementation 'androidx.lifecycle:lifecycle-livedata:2.7.0'

    // Room
    implementation 'androidx.room:room-runtime:2.6.1'
    annotationProcessor 'androidx.room:room-compiler:2.6.1'

    // Retrofit + OkHttp
    implementation 'com.squareup.retrofit2:retrofit:2.9.0'
    implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
    implementation 'com.squareup.okhttp3:okhttp:4.12.0'
    implementation 'com.squareup.okhttp3:logging-interceptor:4.12.0'

    // MPAndroidChart (via JitPack)
    implementation 'com.github.PhilJay:MPAndroidChart:v3.1.0'

    // Navigation
    implementation 'androidx.drawerlayout:drawerlayout:1.2.0'
}
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or newer
- JDK 8+
- Android SDK API 26+
- Internet connection (for Gradle sync)

### Setup

```bash
# 1. Clone the repository
git clone https://github.com/SwapnilNarwade1203/ETL-Monitor-and-Alert-Android-app.git

# 2. Open in Android Studio
#    File → Open → select the cloned folder

# 3. Sync Gradle
#    Android Studio will auto-prompt — click "Sync Now"

# 4. Run the app
#    Select an emulator (API 26+) and click Run
```

### Default Login Credentials
```
Username: admin
Password: admin123
```

---

## 📊 Mock ETL Jobs (Pre-seeded)

| Job Name | Source | Destination | Status | Records |
|---|---|---|---|---|
| Customer_Data_Load | MySQL | Data Warehouse | ✅ SUCCESS | 125,430 |
| Orders_ETL | PostgreSQL | Snowflake | 🔄 RUNNING | 82,540 |
| Claims_Data_Load | SQL Server | Data Warehouse | ❌ FAILED | 45,210 |
| Product_Sync | Oracle | BigQuery | ✅ SUCCESS | 18,750 |
| Financial_Report_ETL | SAP | Redshift | ⏳ PENDING | — |
| User_Behavior_Analytics | MongoDB | Elasticsearch | ✅ SUCCESS | 2,340,000 |
| Inventory_Update | MySQL | PostgreSQL | 🔄 RUNNING | 34,892 |
| HR_Data_Migration | SQL Server | Snowflake | ❌ FAILED | 12,000 |

---

## 🎨 Color Scheme

| Color | Hex | Usage |
|---|---|---|
| Primary | `#1565C0` | Toolbar, buttons |
| Primary Dark | `#0D47A1` | Status bar, login bg |
| Accent | `#00BCD4` | Highlights, inputs |
| Success | `#2E7D32` | SUCCESS status |
| Failed | `#C62828` | FAILED status |
| Running | `#E65100` | RUNNING status |
| Pending | `#37474F` | PENDING status |

---

## 🔌 Connecting to Real API

The app is pre-wired for Retrofit. To connect a real backend:

1. Update `app/src/main/java/com/etlmonitor/app/api/ApiService.java` with your endpoints
2. Set the base URL in `ApiClient.java`
3. Replace mock seeding in `ETLRepository` with Retrofit calls
4. Add authentication token handling in `LoginActivity`

---

## 🗺 Roadmap

- [x] Login & Splash Screen
- [x] Dashboard (Stats + Charts)
- [x] Navigation Drawer
- [x] Room Database + Mock Data
- [ ] Job List Screen (RecyclerView + Search + Filter)
- [ ] Job Detail Screen (Pipeline flow visualization)
- [ ] Execution History Screen
- [ ] Alerts & Failed Jobs Screen
- [ ] ETL Logs Screen
- [ ] Real API integration
- [ ] Push notifications for failures
- [ ] Dark mode support

---

## 🤝 Contributing

Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

---

## 📄 License

This project is licensed under the MIT License.

---

## 👨‍💻 Author

**Swapnil Narwade**
- GitHub: [@SwapnilNarwade1203](https://github.com/SwapnilNarwade1203)

---

<p align="center">Built with ❤️ using Android Studio + Java</p>