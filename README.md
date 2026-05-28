# Stora POS 📱💼

Stora is a beautifully designed, modern Point Of Sale (POS) Android application engineered following the highest standards and architecture patterns recommended by Google. 

Built entirely in **Kotlin** and **Jetpack Compose**, Stora features clean architecture separations, dynamic local SQLite persistence, reactive state flows, robust offline authentication, real-time device permission verifications, and professional Bluetooth thermal printing.

## Preview

![Preview](preview/preview1.png)
![Preview](preview/preview4.png)
![Preview](preview/preview2.png)
![Preview](preview/preview3.png)



## ✨ Key Features

* **🛒 Dynamic Shopping Cart**: Processes raw keypad Custom Cash inputs (`+` button) and registered stock products seamlessly. Shows interactive shopping cart summaries with dynamic quantities, itemized subtotals, and total cash parameters.
* **🖨️ Thermal Bluetooth Printing**: Wires fully functional Bluetooth capabilities to search, list, scan, pair, and connect with nearby Bluetooth thermal receipt printers. Formats and prints gorgeous, real-time transaction receipts offline.
* **📱 Adaptive Landscape & Tablet (Split-Screen)**: Beautifully optimized with premium split-screen responsive columns in landscape mode:
  * **Login Screen**: Shows elegant branding tagline on the left and form actions on the right.
  * **POS Checkout Grid**: Hides the keypad display amount, aligning compact keypad key matrices (36dp height) on the left and Note / Charge action buttons on the right.
  * **Scroll-to-Avoid-Keyboard**: Implements smart, keyboard-proof scrolling columns across all auth input fields and cash tender screens to completely prevent layout overlaps.
* **🗒️ Transaction Notes**: Allows cashiers to attach custom notes (e.g. buyer names, custom orders) to cash sales through a dynamic Material 3 Alert Dialog. Automatically links notes to room database entries.
* **🏷️ Inventory Management & CRUD**: Provides a complete "Manage Items" panel where cashiers can view registered stocks, delete items with safety dialog checks, or edit/update existings with auto-filled database information.
* **🧾 Real-time Transaction Ledger**: Saves completed sales upon cash tender, automatically calculating change with floating-safe rupiah cents precision. Displays chronologically sorted transactions, allowing clicking on rows to view detailed transaction receipts.
* **🔍 Secure Search Filters**: Supports fast, real-time query filtering across stock products and historical transaction ledgers.
* **🔑 Secure Local Authentication**: Implements robust signup credentials registration and password authentication directly in Room DB, validating sandi length (minimum 8 characters) and ensuring uniqueness.
* **🔒 Verified Device Permissions**: Fully integrated with the Android Native System Permissions API, requesting runtime `BLUETOOTH_CONNECT`, `BLUETOOTH_SCAN`, and `ACCESS_FINE_LOCATION` with active protected checkbox indicators.
* **👤 Persisted Session Workspace**: Integrates a thread-safe `@Singleton UserSessionManager` that seamlessly keeps the logged-in user profile updated on the `MoreScreen` tab throughout navigation stack clearances.

---

## 🏗️ Architecture & Stack

Stora utilizes a **Single Activity Architecture** utilizing robust MVVM separation of concerns, decoupled domain structures, and dependency injection:

* **UI Layer**: Jetpack Compose (Material 3) with dynamic animations, sleek dark modes, vibrant colors, custom font typography (Montserrat, Google Fonts), and responsive structures.
* **Business Logic (MVVM)**: Exposes re-active states using `StateFlow<T>` and `SharingStarted.WhileSubscribed` in viewModels to guarantee resource-friendly UI bindings.
* **Clean Architecture Domain**:
  * **Domain**: Decoupled clean data models (`User`, `Item`, `CartItem`, `Transaction`) and Repository Contracts.
  * **Data**: Room entities, modern Data Access Objects (DAOs), and Repository Wrappers.
* **Dependency Injection (DI)**: Dagger Hilt for seamless dependency registration and injection scopes (`@Singleton`, `@ViewModelScoped`).
* **Database Persistence**: Room SQLite for reliable, high-performance offline operations.
* **Navigation Graph**: Type-safe type-parameterized Compose Navigation supporting URL encoding/decoding.


## 📂 Project Structure

```text
dev.stefano.storanew
├── core
│   └── util                 # Rupiah Currency and String format utils
├── data
│   ├── local
│   │   ├── dao              # Item, Transaction, User Room DAOs
│   │   ├── entity           # Database table structures (ItemEntity, UserEntity, etc.)
│   │   └── AppDatabase.kt   # SQLite Room Database configurations
│   └── repository           # Clean Architecture database wrappers
├── di
│   └── DatabaseModule.kt    # Dagger Hilt Providers & Module Injection bindings
├── domain
│   ├── model                # Clean Domain models (User, Item, Transaction)
│   ├── repository           # Repository Interface Contracts
│   └── session              # Persisted Singleton UserSessionManager
└── ui
    ├── auth                 # Login, SignIn, SignUp, Password, DeviceSettings
    ├── checkout             # Keypad, Stock Products, CashTender, SuccessReceipt, ItemManagement
    ├── components           # Shared custom UI widgets (Buttons, BottomBar, ScreenWrappers)
    ├── more                 # User profile settings & global navigation tab callbacks
    ├── navigation           # NavRoutes & AppNavigation Graph controller
    ├── theme                # Material 3 typography, Montserrat fonts, Curated palettes
    ├── printer              # Bluetooth Thermal Printer scan and print routines
    └── transaction          # Dynamic Transaction History & Search Filters
```

---

## 🚀 Getting Started

### Prerequisites
* **Android Studio Ladybug** or newer.
* **Java Development Kit (JDK) 17** or newer.
* Android device or emulator running **API Level 26 (Android 8.0)** or higher.

### Run Configuration
1. Clone or open the project folder in Android Studio.
2. Allow Gradle sync to complete and automatically download Hilt, Room, and Navigation components.
3. Turn on Bluetooth on your testing Android device/emulator.
4. Launch the app, accept permissions, scan and connect to your Bluetooth Thermal Printer, and enjoy! 🚀
