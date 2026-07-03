# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

**MPhuongApp** is a native Android application (Java) built as a learning/demo project covering core Android development concepts: SQLite, SharedPreferences, BroadcastReceiver, Contacts API, multi-threading, and ListView-based CRUD UIs.

- **Package:** `com.example.mphuongapp`
- **Min SDK:** 24 | **Target SDK:** 36
- **Language:** Java (no Kotlin)
- **Build system:** Gradle with Kotlin DSL (`build.gradle.kts`)

## Build & Run Commands

```bash
# Build debug APK
./gradlew assembleDebug

# Install on connected device/emulator
./gradlew installDebug

# Run unit tests (JVM)
./gradlew test

# Run instrumented tests (requires device/emulator)
./gradlew connectedAndroidTest

# Run a single unit test class
./gradlew test --tests "com.example.mphuongapp.ExampleUnitTest"

# Clean build
./gradlew clean
```

## Architecture & Code Structure

### Package layout

```
app/src/main/java/
├── models/           # Plain Java model classes (no Android dependencies)
│   ├── DataWarehouse.java   # Central in-memory data store (see below)
│   ├── Category, Product, Employee, Customer, Order, OrderDetail, OrderStatus
│   ├── UserAccount, Department, MyContact
│
├── adapters/         # ListView adapters
│   ├── CategoryAdapter.java
│   ├── EmployeeAdapter.java
│   └── OrderAdapter.java
│
└── com/example/mphuongapp/
    ├── dals/         # Data Access Layer — SQLite & ContentProvider queries
    │   ├── CategoryDAO.java    # SQLite CRUD for category table
    │   └── MyContactDAO.java  # Reads device contacts via ContactsContract
    ├── LoginActivity.java      # Entry point
    ├── MainActivity.java       # Admin dashboard (post-login)
    └── *Activity.java          # Feature screens (see below)
```

### Data flow

There are **two parallel data systems**:

1. **`DataWarehouse`** (static, in-memory) — A singleton-style class initialized with hardcoded seed data (20 products, 10 customers, 10 employees, 100 auto-generated orders). All screens that display orders, products, employees, and customers read from this class via static getters. No persistence; data resets on app restart.

2. **SQLite via DAOs** (`dals/`) — Used only for `Category` CRUD and `MyContact` reads. `CategoryDAO` opens/creates `MPhuong.db` directly via `Context.openOrCreateDatabase`. The same database file is also pre-seeded from `assets/MPhuong.db` (copied on first launch by `LoginActivity.copyDataBase()`).

### Login flow

`LoginActivity` is the launcher Activity. On successful login (validated against `ListUserAccount`):
- **Admin** role → `MainActivity` (receives `UserAccount` via `Intent` extra `"USER_LOGIN"`)
- **Employee** role → `EmployeeAdvancedManagementActivity`

Login credentials are persisted in `SharedPreferences` (`"LoginInfo"` preference file) when "Save login" is checked. The login button is disabled when there is no network connection (monitored via a `BroadcastReceiver` on `CONNECTIVITY_ACTION`).

### Key Activities

| Activity | Purpose |
|---|---|
| `LoginActivity` | Auth, DB copy from assets, network state monitoring |
| `MainActivity` | Admin home; displays welcome message, checks customer birthdays from `DataWarehouse` |
| `EmployeeManagementActivity` / `EmployeeAdvancedManagementActivity` | Employee list with filter/sort |
| `OrderManagement` | Order list filtered by status (menu) and date range (DatePicker) |
| `CategoryActivity` / `CategoryNewActivity` | Category CRUD backed by SQLite via `CategoryDAO` |
| `MyContactActivity` | Reads device phonebook via `MyContactDAO` |
| `CalculatorActivity` | Standalone calculator |
| `MultiThreadingActivity` | Multi-threading demo |
| `SMSSpywareActivity` | SMS reading demo (requires READ_SMS permission) |

### Database

`MPhuong.db` (SQLite) lives in `assets/` and is copied to the app's private database directory on first launch. `CategoryDAO` creates the `category` table if it doesn't exist (`CREATE TABLE IF NOT EXISTS`). The `UserAccount` table is pre-populated in the bundled DB file.

### ListView pattern

All list screens follow the same pattern:
1. Activity fetches data (from `DataWarehouse` or a DAO)
2. Data is wrapped in a custom `Adapter` (extends `BaseAdapter` or `ArrayAdapter`)
3. Adapter inflates a custom item layout XML from `res/layout/`
4. Activity handles filter/search by rebuilding the adapter with a filtered list
