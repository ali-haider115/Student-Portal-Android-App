# Student Portal Android Application

A native Android application designed to provide students with a centralized mobile portal for academic management. Built using Java and XML layout resources, the application features a modern Material 3 blue-and-white design system, full Light and Dark mode (DayNight) support, persistent local authentication, session security, interactive navigation components, and adapter-driven list views.

---

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
  - [Authentication](#authentication)
  - [Dashboard and Student Modules](#dashboard-and-student-modules)
  - [Navigation and Menus](#navigation-and-menus)
  - [Data Management](#data-management)
- [Demonstration Locations for Menus and Navigation](#demonstration-locations-for-menus-and-navigation)
- [Technologies Used](#technologies-used)
- [Application Screenshots](#application-screenshots)
- [Project Structure](#project-structure)
- [Installation and Setup](#installation-and-setup)
- [How to Use](#how-to-use)
- [Developer Information](#developer-information)
- [GitHub Repository Link](#github-repository-link)

---

## 📖 Project Overview

The **Student Portal Android Application** provides a comprehensive mobile interface for academic workflow management. Students can register accounts, securely log in, navigate feature modules through a card-based Dashboard, inspect course details, review pending and submitted assignments, check weekly class schedules, view academic results, and manage student profile information.

The application leverages native Android architectural patterns:
* **Local Persistence**: `SharedPreferences` manages multi-user registration, authentication credentials, and password recovery overrides.
* **Modern Navigation**: Integrates a sliding Navigation Drawer (`DrawerLayout` & `NavigationView`) and Tabbed Navigation (`TabLayout` & `ViewPager2`).
* **Menu Systems**: Implements an Options Menu in the Toolbar, long-press Context Menus on list cards, and anchored 3-dot Popup Menus on individual item views.
* **Adapter Architecture**: `RecyclerView` bound with custom data models, repositories (`ArrayList`), and custom adapter classes.

---

## 🚀 Features

### Authentication

* **Student Sign-In (`LoginActivity.java`)**
  * Authenticates users against locally saved registration credentials or pre-configured demo account (`student@portal.edu` / `password123`).
  * Supports automatic email pre-fill upon navigating from registration.
* **Student Account Registration (`RegisterActivity.java`)**
  * Registration form accepting Full Name, Email, Password, and Confirm Password.
  * Persists account credentials locally in `SharedPreferences`.
* **Input Validation**
  * Enforces required empty-field checks, email regex format validation, duplicate account prevention, minimum password length (8 characters), and confirmation password matching.
* **Password Recovery Flow (`ForgotPasswordActivity.java` & `ResetPasswordActivity.java`)**
  * Accepts registered email identifiers, passes recovery context via Intent extras, allows new password entry, updates local storage, and rejects old passwords on future sign-in attempts.

---

### Dashboard and Student Modules

* **Student Dashboard (`DashboardActivity.java` & `HomeFragment.java`)**
  * Displays a personalized welcome banner with the student's display name and a 2-column by 3-row `GridLayout` housing 6 interactive feature cards.
* **Student Profile (`ProfileActivity.java` & `ProfileFragment.java`)**
  * Renders saved user profile details (Name, Email, Student ID, Department, Semester) loaded from `SharedPreferences`. Built with `ConstraintLayout`.
* **Enrolled Courses (`CoursesFragment.java`)**
  * Renders active course enrollment records using `RecyclerView` cards displaying Course ID, Course Name, Instructor, Credit Hours, Grade, and Schedule.
* **Assignments (`AssignmentsFragment.java`)**
  * Displays pending and submitted academic assignments with course codes, due dates, and status tags.
* **Attendance Module**
  * Provides an interactive summary of attendance percentages, status, and class counts via modal dialogs.
* **Class Schedule & Timetable (`TimetableFragment.java`)**
  * Renders weekly class schedules categorized by day and time slots.
* **Academic Results & GPA Module**
  * Displays current semester GPA, cumulative GPA, and academic honors status.

---

### Navigation and Menus

* **Options Menu (`options_menu.xml`)**
  * Located in the top Toolbar. Contains **Home**, **Profile**, **Settings** (Theme Toggle & Preferences), **About**, and **Logout** with event handling in Java.
* **Context Menu**
  * Triggered by long-pressing any course or assignment card view. Displays **View Details**, **Edit Item**, and **Delete Item**. Selecting **Delete** removes the item from the list and calls `notifyItemRemoved()`.
* **Popup Menu (`item_popup_menu.xml`)**
  * Anchored to a three-dot overflow icon button (`btnItemOverflow`) on each `CardView` item. Displays **View Details**, **Edit Item**, and **Delete Item**.
* **Tab Navigation (`DashboardPagerAdapter.java` & `AcademicsPagerAdapter.java`)**
  * Implemented using `TabLayout` + `ViewPager2` + `TabLayoutMediator`. Serves **Home**, **Courses**, and **Profile** on the main Dashboard, and **Courses**, **Assignments**, and **Schedule** on the Academics view.
* **Navigation Drawer (`nav_header.xml` & `drawer_menu.xml`)**
  * Sliding drawer (`DrawerLayout` & `NavigationView`) opened via top-left Toolbar hamburger icon.
  * Header renders student avatar image, student display name, and email address.
  * Navigation items: **Dashboard**, **Courses**, **Attendance**, **Assignments**, **Results**, **Timetable**, **Profile**, and **Logout** with active item state highlighting.

---

### Data Management

* **Data Models**
  * `Course.java`: Model with properties `courseId`, `courseName`, `instructorName`, `creditHours`, `grade`, and `schedule`.
  * `Assignment.java`: Model with properties `title`, `courseCode`, `dueDate`, and `status`.
* **Data Sources**
  * `CourseData.java`: Repository class populating an `ArrayList<Course>` with course records.
  * `StudentDataSource.java`: Central repository class providing course and assignment data lists.
* **Adapters**
  * `CourseAdapter.java`: Custom `RecyclerView.Adapter` binding `Course` data to `item_course.xml`.
  * `AssignmentAdapter.java`: Custom `RecyclerView.Adapter` binding `Assignment` data to `item_assignment.xml`.
  * `DashboardPagerAdapter.java` & `AcademicsPagerAdapter.java`: `FragmentStateAdapter` implementations serving tabbed view pager fragments.
* **Data Display**
  * Renders list data inside elevated `CardView` items (`item_course.xml` and `item_assignment.xml`) using `RecyclerView`.

---

## 📌 Demonstration Locations for Menus and Navigation

| Feature | Location / Screen | How to Access & Trigger |
| :--- | :--- | :--- |
| **Options Menu** | Top Toolbar on `DashboardActivity`, `AcademicsActivity`, and `ProfileActivity` | Click the three-dot overflow icon in the top right of the Toolbar. |
| **Context Menu** | `RecyclerView` items in the **Courses** or **Assignments** tabs | **Long-press** any course or assignment item card in the list. |
| **Popup Menu** | `RecyclerView` items in the **Courses** or **Assignments** tabs | **Click the three-dot overflow icon** (`btnItemOverflow`) on the right side of any card item. |
| **Tab Navigation** | Main Dashboard & Academics screens | Tap tab titles (**Home**, **Courses**, **Profile**) or swipe horizontally. |
| **Navigation Drawer** | Main Dashboard screen | Tap the **hamburger icon** in the top-left Toolbar or swipe from the left screen edge. |

---

## 🛠️ Technologies Used

* **Programming Language**: Java (Java 11)
* **UI Markup**: Android XML Layouts & Material 3 Design System
* **Android SDK**: Min SDK API 24 (Android 7.0), Target SDK API 37 (Android 15)
* **Build System**: Gradle (`com.android.application` version `9.4.1`)
* **Libraries & Dependencies**:
  * `com.google.android.material:material:1.14.0` (Material Toolbar, Navigation View, TabLayout, CardView)
  * `androidx.appcompat:appcompat:1.8.0` (AppCompat Components, DayNight Themes, PopupMenu)
  * `androidx.constraintlayout:constraintlayout:2.2.2` (ConstraintLayout UI Positioning)
  * `androidx.viewpager2:viewpager2` (ViewPager2 Tab Paging)
  * `androidx.recyclerview:recyclerview` (RecyclerView List Rendering)
  * `androidx.drawerlayout:drawerlayout` (DrawerLayout Navigation Drawer)
  * `androidx.activity:activity-ktx:1.13.0` (Activity Extensions & EdgeToEdge Support)

---

## 📸 Application Screenshots

> [!NOTE]
> Screenshot placeholders below correspond to verified application screens. Replace placeholder links with actual screen capture images stored in your repository documentation directory (e.g., `docs/screenshots/`).

| Splash Screen | Login Screen | Registration Screen |
| :---: | :---: | :---: |
| <!-- Placeholder: docs/screenshots/splash.png --> `[Splash Screen Image]` | <!-- Placeholder: docs/screenshots/login.png --> `[Login Screen Image]` | <!-- Placeholder: docs/screenshots/register.png --> `[Registration Screen Image]` |

| Dashboard Screen | Navigation Drawer | Options Menu |
| :---: | :---: | :---: |
| <!-- Placeholder: docs/screenshots/dashboard.png --> `[Dashboard Screen Image]` | <!-- Placeholder: docs/screenshots/navigation_drawer.png --> `[Navigation Drawer Image]` | <!-- Placeholder: docs/screenshots/options_menu.png --> `[Options Menu Image]` |

| Tab Navigation (Courses) | Context Menu (Long-Press) | Popup Menu (Three-Dot Button) |
| :---: | :---: | :---: |
| <!-- Placeholder: docs/screenshots/tab_navigation.png --> `[Tab Navigation Image]` | <!-- Placeholder: docs/screenshots/context_menu.png --> `[Context Menu Image]` | <!-- Placeholder: docs/screenshots/popup_menu.png --> `[Popup Menu Image]` |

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
* **Android Studio**: Jellyfish (2023.3.1) or newer.
* **Java Development Kit (JDK)**: JDK 11.
* **Android SDK**: API level 37 installed via Android Studio SDK Manager.
* **Device / Emulator**: Android 7.0 (API level 24) or higher.

### Step-by-Step Setup

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/ali-haider115/Student-Portal-Android-App.git
   cd Student-Portal-Android-App
   ```

2. **Open in Android Studio**:
   * Open Android Studio.
   * Select **Open** and choose the root directory of the cloned project.

3. **Gradle Sync**:
   * Allow Android Studio to automatically download required dependencies and synchronize Gradle project files.

4. **Run the Application**:
   * Connect an Android physical device via USB debugging or launch an Android Virtual Device (AVD).
   * Click **Run** (`Shift + F10`) or execute the build command in terminal:
     ```bash
     ./gradlew :app:assembleDebug
     ```

---

## 📖 How to Use

1. **App Launch**: Open the application to view the Splash Screen branding.
2. **User Authentication**:
   * Log in with pre-configured demo credentials:
     * **Email**: `student@portal.edu`
     * **Password**: `password123`
   * Or tap **Register** to create a new student account locally.
3. **Password Recovery**: Tap **Forgot Password?** to launch simulated account recovery and reset passwords.
4. **Dashboard Navigation**:
   * Use the **Tab Navigation bar** (**Home**, **Courses**, **Profile**) or swipe horizontally.
   * Tap any of the 6 Dashboard cards (**Courses**, **Attendance**, **Assignments**, **Results**, **Timetable**, **Profile**) to open details or switch tabs.
5. **Navigation Drawer**: Tap the **hamburger icon** in the top left to expand the side menu and jump to any module.
6. **Options Menu**: Tap the **three-dot overflow icon** in the top right Toolbar to access **Home**, **Profile**, **Settings**, **About**, or **Logout**.
7. **Interactive List Cards (RecyclerView)**:
   * Go to the **Courses** or **Assignments** section.
   * **Click the 3-dot button** on an item card to trigger the **Popup Menu** (View Details, Edit, Delete).
   * **Long-press an item card** to trigger the **Context Menu** (View Details, Edit, Delete).
   * Selecting **Delete** removes the item card from the list instantly.
8. **Logout**: Tap **Logout** from the Toolbar Options Menu, Navigation Drawer, Profile screen, or Home banner to safely end the session.

---

## 👤 Developer Information

* **Repository Maintainer**: Ali Haider
* **GitHub Profile**: [@ali-haider115](https://github.com/ali-haider115)

---

## 🔗 GitHub Repository Link

* **Project Repository**: [https://github.com/ali-haider115/Student-Portal-Android-App.git](https://github.com/ali-haider115/Student-Portal-Android-App.git)
