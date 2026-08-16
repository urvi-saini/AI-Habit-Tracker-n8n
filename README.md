# Premium Native Android Habit Tracker

A Kotlin + Jetpack Compose Habit Tracker built around MVVM, Clean Architecture, Room, Hilt, StateFlow-ready repositories, and modern Material 3 UI.

## Features
- Dashboard
- Habit management
- Add/Edit/Delete habit foundation
- Calendar
- Statistics
- Journal
- Settings
- Light/Dark/System theme
- Notifications entry point
- Import/Export entry point
- Backup/Restore entry point
- Achievements
- Room entities for all seven required data areas

## Architecture
- Presentation: Compose UI and navigation
- Domain: models and repository contracts
- Data: Room entities, DAOs, database, repository implementations
- App: Hilt setup and application entry point

## Build
Open the project in Android Studio and allow Gradle to sync. Then run the `app` configuration.

> Note: This project was repaired from the generated assignment output. A real Gradle sync/build and physical-device test must still be performed before claiming release readiness.

## Assignment
The required feature set and deliverables follow the supplied assignment brief: Android Studio project, source code, GitHub repository, APK, README, project report, and presentation.
