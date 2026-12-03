# Student Portal Android Application

![Android Build](https://img.shields.io/badge/Build-Passing-brightgreen?style=for-the-badge&logo=android)
![Java Version](https://img.shields.io/badge/Language-Java_11-orange?style=for-the-badge&logo=java)
![Min SDK](https://img.shields.io/badge/Min_SDK-24_(Android_7.0)-blue?style=for-the-badge&logo=android)
![Target SDK](https://img.shields.io/badge/Target_SDK-35_(Android_15)-00C853?style=for-the-badge&logo=android)
![UI Paradigm](https://img.shields.io/badge/UI-XML_&_Material_3-blueviolet?style=for-the-badge)

A comprehensive, native Android Student Portal application developed as part of **Android Application Development** coursework. The project extends the base **Assignment 2** authentication and dashboard foundation by incorporating advanced **Assignment 3** navigation components, menus, tabbed layouts, and adapter-driven list views.

---

## 📋 Table of Contents
- [Project Description](#-project-description)
- [Academic Project Information](#-academic-project-information)
- [Technologies Used](#-technologies-used)
- [Application Features](#-application-features)
  - [Assignment 2 Features](#assignment-2-features)
  - [Assignment 3 Features](#assignment-3-features)
- [Demonstration Locations for Menus & Components](#-demonstration-locations-for-menus--components)
- [Application Screenshots](#-application-screenshots)
- [Project Structure](#-project-structure)
- [Installation and Setup](#-installation-and-setup)
- [How to Use](#-how-to-use)
- [Learning Outcomes](#-learning-outcomes)

---

## 📖 Project Description

The **Student Portal Android Application** serves as a centralized academic hub for students to manage courses, view schedules, monitor attendance, track assignment tasks, check academic results, and manage their profile.

Originally established in **Assignment 2** with local user authentication, persistent account storage (`SharedPreferences`), custom input validation, password recovery, and a card-based dashboard, the application was significantly extended in **Assignment 3** to integrate industry-standard Android UI components:
* **Navigation Drawer** with user profile header and sliding side menu.
* **Options Menu** in the Toolbar for high-level action overflow.
* **Context Menu** on list items triggered via long press.
* **Popup Menu** anchored to custom item overflow buttons.
* **Tab Navigation** powered by `TabLayout` and `ViewPager2`.
* **RecyclerView Data Display** with custom data models, repositories, and custom adapters.

---

## 🎓 Academic Project Information

* **Course**: Android Application Development
* **Project**: Student Portal Android Application
* **Assignments Covered**: Assignment 2 & Assignment 3
* **Platform**: Native Android (Java & XML)

---

## 🛠️ Technologies Used

* **Language**: Java (Java 11)
* **User Interface**: Android XML Layouts & Material 3 Design System
* **Development Environment**: Android Studio
* **Target Platform**: Android SDK (Min SDK API 24, Target SDK API 35)
* **UI & Navigation Components**:
  * `DrawerLayout` & `NavigationView` (Navigation Drawer)
  * `TabLayout` & `ViewPager2` (Tabbed Navigation with `TabLayoutMediator`)
  * `RecyclerView` & `CardView` (Custom List Display)
  * `MaterialToolbar` & `ActionBarDrawerToggle`
  * `OptionsMenu`, `ContextMenu`, and `PopupMenu`
  * `NestedScrollView` & `ScrollView`
* **Data Sources & Local Storage**:
  * `ArrayList<Course>` and `ArrayList<Assignment>` Data Sources
  * `SharedPreferences` (`StudentPortalPrefs`) for persistent user account storage and password updates

---

## 🚀 Application Features

### Assignment 2 Features

1. **Splash Screen**
   * Splash branding screen with logo, app title, tagline, and a 2-second automated transition delay (`SplashActivity.java`).
2. **Student Login**
   * Account sign-in supporting pre-configured demo credentials (`student@portal.edu` / `password123`) or newly registered accounts.
3. **Student Registration**
   * Form accepting Full Name, Email, Password, and Confirm Password with persistent storage in `SharedPreferences`.
4. **Comprehensive Input Validation**
   * Empty-field validation, whitespace checks, email regex format validation, duplicate account prevention, minimum password length (8 characters), and confirmation matching.
5. **Forgot Password & Password Reset**
   * Account recovery flow where students enter their email, receive a simulated reset key, update their password, and verify that old passwords are rejected upon login.
6. **Student Dashboard**
   * Home screen featuring a personalized welcome banner and a 6-card responsive `GridLayout` (Courses, Attendance, Assignments, Results, Timetable, Profile).
7. **Student Profile**
   * Profile view rendering user details loaded from local persistent storage (Name, Email, Student ID, Department, Semester) with `ConstraintLayout`.
8. **Session Management & Logout**
   * Validates `USER_EMAIL` session extras on protected screens; logout terminates session state and clears activity backstack (`FLAG_ACTIVITY_CLEAR_TASK`).
9. **Material 3 DayNight Support**
   * Light and Dark mode theme configurations with dynamic color attribute references (`?attr/colorSurface`, `?attr/colorPrimary`).

### Assignment 3 Features

1. **Custom Data Models**
   * `Course.java`: Model containing Course ID, Course Name, Instructor Name, Credit Hours, Grade, and Schedule.
   * `Assignment.java`: Model containing Assignment Title, Course Code, Due Date, and Status.
2. **Data Source Integration**
   * `CourseData.java`: Data repository populating an `ArrayList<Course>` with sample academic course objects.
   * `StudentDataSource.java`: Repository class providing structured course and assignment data lists.
3. **RecyclerView & CardView Display**
   * Custom `RecyclerView` implementation rendering items wrapped inside elevated `CardView` designs (`item_course.xml` and `item_assignment.xml`).
4. **Custom Adapters**
   * `CourseAdapter.java`: Extends `RecyclerView.Adapter` to bind `Course` data to custom item card views.
   * `AssignmentAdapter.java`: Extends `RecyclerView.Adapter` to bind `Assignment` data to custom item card views.
5. **Options Menu**
   * Toolbar overflow menu (`options_menu.xml`) containing **Home**, **Profile**, **Settings**, **About**, and **Logout** with selection handling in Java.
6. **Context Menu**
   * Registered on `RecyclerView` list item views. Long-pressing any course or assignment card displays a Context Menu with **View Details**, **Edit Item**, and **Delete Item**. Selecting **Delete** removes the item and updates `RecyclerView` dynamically (`notifyItemRemoved`).
7. **Popup Menu**
   * Anchored to a three-dot overflow icon button (`btnItemOverflow`) on each card item. Clicking it opens a `PopupMenu` (`item_popup_menu.xml`) with **View Details**, **Edit Item**, and **Delete Item** actions.
8. **Tab Navigation**
   * `TabLayout` + `ViewPager2` integration on `DashboardActivity` (**Home**, **Courses**, **Profile**) and `AcademicsActivity` (**Courses**, **Assignments**, **Schedule**).
9. **Navigation Drawer**
   * Sliding side menu (`DrawerLayout` & `NavigationView`) with hamburger toggle on the Toolbar.
   * Drawer header (`nav_header.xml`) renders student avatar image, student name, and email address.
   * Nav items: **Dashboard**, **Courses**, **Attendance**, **Assignments**, **Results**, **Timetable**, **Profile**, and **Logout** with active state highlighting.
10. **Item Click & Swipe Handling**
    * Handles regular card clicks, tab selection gestures, overflow menu clicks, and long-press context actions across all modules.

---

## 🎯 Demonstration Locations for Menus & Components

| Component / Feature | Screen / Activity | Interaction Method |
| :--- | :--- | :--- |
| **Options Menu** | `DashboardActivity`, `AcademicsActivity`, `ProfileActivity` | Click the three-dot overflow icon in the top right of the Toolbar. |
| **Context Menu** | `CoursesFragment` / `AssignmentsFragment` | **Long-press** any course or assignment item card in the list. |
| **Popup Menu** | `CoursesFragment` / `AssignmentsFragment` | **Click the 3-dot overflow icon** (`btnItemOverflow`) on the right side of any item card. |
| **Tab Navigation** | `DashboardActivity` & `AcademicsActivity` | Tap the tab headers (**Home**, **Courses**, **Profile**) or swipe horizontally across pages. |
| **Navigation Drawer** | `DashboardActivity` | Tap the **hamburger icon** in the top left of the Toolbar or swipe from the left edge. |

---

## 📸 Application Screenshots

> [!NOTE]
> Below are screenshot placeholders demonstrating key application screens and navigation components. Add your image files to the `docs/screenshots/` folder to display actual app captures.

| Splash Screen | Login Screen | Registration Screen |
| :---: | :---: | :---: |
| ![Splash Screen](docs/screenshots/splash.png) | ![Login Screen](docs/screenshots/login.png) | ![Registration Screen](docs/screenshots/register.png) |

| Dashboard Screen | Navigation Drawer | Options Menu |
| :---: | :---: | :---: |
| ![Dashboard Screen](docs/screenshots/dashboard.png) | ![Navigation Drawer](docs/screenshots/navigation_drawer.png) | ![Options Menu](docs/screenshots/options_menu.png) |

| Tab Navigation (Courses) | Context Menu (Long-Press) | Popup Menu (Three-Dot) |
| :---: | :---: | :---: |
| ![Tab Navigation](docs/screenshots/tab_navigation.png) | ![Context Menu](docs/screenshots/context_menu.png) | ![Popup Menu](docs/screenshots/popup_menu.png) |

---

## 📁 Project Structure

```
StudentPortal/
├── app/
│   ├── build.gradle.kts
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/com/example/studentportal/
│           │   ├── AcademicsActivity.java
│           │   ├── DashboardActivity.java
│           │   ├── ForgotPasswordActivity.java
│           │   ├── LoginActivity.java
│           │   ├── MainActivity.java
│           │   ├── ProfileActivity.java
│           │   ├── RegisterActivity.java
│           │   ├── ResetPasswordActivity.java
│           │   ├── SplashActivity.java
│           │   ├── adapter/
│           │   │   ├── AcademicsPagerAdapter.java
│           │   │   ├── AssignmentAdapter.java
│           │   │   ├── CourseAdapter.java
│           │   │   └── DashboardPagerAdapter.java
│           │   ├── data/
│           │   │   ├── CourseData.java
│           │   │   └── StudentDataSource.java
│           │   ├── fragment/
│           │   │   ├── AssignmentsFragment.java
│           │   │   ├── CoursesFragment.java
│           │   │   ├── HomeFragment.java
│           │   │   ├── ProfileFragment.java
│           │   │   └── TimetableFragment.java
│           │   └── model/
│           │       ├── Assignment.java
│           │       └── Course.java
│           └── res/
│               ├── drawable/
│               │   ├── bg_button_rounded.xml
│               │   ├── bg_card_rounded.xml
│               │   └── logo.jpg
│               ├── layout/
│               │   ├── activity_academics.xml
│               │   ├── activity_dashboard.xml
│               │   ├── activity_forgot_password.xml
│               │   ├── activity_login.xml
│               │   ├── activity_profile.xml
│               │   ├── activity_register.xml
│               │   ├── activity_reset_password.xml
│               │   ├── activity_splash.xml
│               │   ├── fragment_assignments.xml
│               │   ├── fragment_courses.xml
│               │   ├── fragment_home.xml
│               │   ├── fragment_profile.xml
│               │   ├── fragment_timetable.xml
│               │   ├── item_assignment.xml
│               │   ├── item_course.xml
│               │   └── nav_header.xml
│               ├── menu/
│               │   ├── drawer_menu.xml
│               │   ├── item_popup_menu.xml
│               │   └── options_menu.xml
│               ├── values/
│               │   ├── colors.xml
│               │   ├── strings.xml
│               │   └── themes.xml
│               └── values-night/
│                   ├── colors.xml
│                   └── themes.xml
├── build.gradle.kts
└── README.md
```

---

## 💻 Installation and Setup

### Prerequisites
* **Android Studio**: Jellyfish (2023.3.1) or newer recommended.
* **JDK**: Java Development Kit 11.
* **Android SDK**: API level 35 installed via SDK Manager.
* **Device / Emulator**: Android 7.0 (API 24) or higher.

### Step-by-Step Setup

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/your-username/student-portal-android.git
   cd student-portal-android
   ```

2. **Open in Android Studio**:
   * Launch Android Studio.
   * Select **Open** and choose the `StudentPortal` root folder.

3. **Gradle Sync**:
   * Allow Android Studio to complete Gradle sync and dependency resolution automatically.

4. **Run Application**:
   * Connect an Android device via USB debugging or start an Android Virtual Device (AVD).
   * Click the **Run** button (`Shift + F10`) or execute:
     ```bash
     ./gradlew :app:assembleDebug
     ```

---

## 📖 How to Use

1. **Launch App**: Open the app to view the Splash Screen branding.
2. **Account Sign-In**:
   * Use pre-configured demo credentials:
     * **Email**: `student@portal.edu`
     * **Password**: `password123`
   * Or click **Register** to create a new local account.
3. **Password Recovery**: Tap **Forgot Password?** to initiate simulated account recovery and reset passwords.
4. **Dashboard Navigation**:
   * Swipe horizontally or tap tabs (**Home**, **Courses**, **Profile**) on the Dashboard.
   * Tap any of the 6 feature cards (**Courses**, **Attendance**, **Assignments**, **Results**, **Timetable**, **Profile**).
5. **Navigation Drawer**: Tap the hamburger icon in the top left to open the side menu and jump to any module.
6. **Options Menu**: Tap the three-dot icon in the top right Toolbar to access **Home**, **Profile**, **Settings**, **About**, or **Logout**.
7. **Interactive List Options**:
   * Go to the **Courses** or **Assignments** section.
   * **Click the 3-dot item button** to test Popup Menu actions (View, Edit, Delete).
   * **Long-press any card item** to test Context Menu actions.
8. **Logout**: Tap **Logout** from the header, Options Menu, Navigation Drawer, or Profile screen to safely end session.

---

## 💡 Learning Outcomes

This project demonstrates core Android software engineering concepts:
* **UI Architecture**: Mastered `LinearLayout`, `ConstraintLayout`, and `GridLayout` paradigms.
* **Navigation Components**: Implemented `DrawerLayout`, `NavigationView`, `TabLayout`, and `ViewPager2`.
* **Menu Paradigms**: Implemented and differentiated Options Menus, Context Menus, and Popup Menus.
* **List Processing**: Implemented custom models, repositories (`ArrayList`), and custom `RecyclerView.Adapter` classes.
* **Local Data Persistence**: Utilized `SharedPreferences` for multi-user registration and credential authentication.
* **Lifecycle & Inset Management**: Handled edge-to-edge window insets (`ViewCompat.setOnApplyWindowInsetsListener`), IME resize, and activity backstack security.
