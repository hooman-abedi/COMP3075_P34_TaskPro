# TaskPro – Student Planner (COMP3074, Team P34)

Android app that helps college students keep track of courses, assignments, quizzes and deadlines.
Built with **Kotlin, Jetpack Compose (Material 3), Navigation Compose and Room**.
Courses and tasks are stored on the device and work offline; public holidays come from the **Nager.Date web API**.

## Team

| Name | Student ID | Main responsibilities |
|------|-----------|------------------------|
| Martins Maduabuchi | 101496696 | Project coordination, Dashboard UI, integration |
| Hooman Abedi | 101570367 | Course screens, local storage, data model |
| Bak Aghedo | 101534808 | Navigation, task screens, validation |
| Winthrop Oviosun | 101488307 | Testing, documentation, UI review |

## Features (final implementation)

| ID | Requirement | Where in the app |
|----|-------------|------------------|
| FR-01 | Create, edit, delete courses | Courses tab, Course details |
| FR-02 | Create, edit, delete tasks | + button, Task details |
| FR-03 | Task linked to a course, with due date & time | Add/Edit Task (course dropdown, date & time pickers) |
| FR-04 | Priority Low / Medium / High | Add/Edit Task |
| FR-05 | Mark complete / incomplete | Checkbox on any task, Task details |
| FR-06 | Upcoming incomplete tasks on dashboard | Home: Due soon / To do / Overdue counters and the next 5 tasks |
| FR-07 | Tasks for a selected course | Course details |
| FR-08 | Calendar / deadline view | Calendar tab: month grid, deadline dots, holidays |
| FR-09 | Filter, sort and search tasks | Tasks tab: search box, status and course filters, sort menu |
| FR-10 | Local reminder notifications | Reminder option per task; on/off switch in Settings |
| FR-11 | Dark theme | Settings |
| FR-12 | Study-progress statistics | Home: overall and per-course progress |

Added for the final version:
- **External API:** Ontario public holidays from [Nager.Date](https://date.nager.at) are shown on the calendar, and the next holiday appears on the dashboard. The last response is cached for offline use.
- **Share a task** by email, SMS or any messaging app from Task Details.
- **Splash screen** with the app logo, a custom **app icon**, and an **About** screen listing all team members.
- App-wide **styles** (colour scheme, typography, shapes) defined in `ui/theme`.
- **Unit tests** for date logic, models, sample data and holiday parsing.

Also included: input validation, delete confirmations, overdue warnings, and a "Load sample data" button for demos.

## Project requirements met

| Requirement | How |
|-------------|-----|
| Storage | Room database (courses and tasks) + SharedPreferences (settings, holiday cache) |
| External API | Nager.Date public holidays API (`HolidayRepository`) |
| Device features | Local notifications (AlarmManager), boot receiver, share intents |

## Project structure

```
app/src/main/java/com/example/taskpro/
├── MainActivity.kt            – creates the database, settings, API repository and ViewModel
├── data/
│   ├── Course.kt, Task.kt     – Room entities (1 course → many tasks, cascade delete)
│   ├── CourseDao.kt, TaskDao.kt
│   ├── TaskDatabase.kt        – Room database
│   ├── TaskRepository.kt      – data access used by the ViewModel
│   ├── HolidayRepository.kt   – Nager.Date API client with offline cache
│   ├── HolidayParser.kt       – JSON → Holiday
│   ├── SettingsStore.kt       – name, dark theme, reminders, holidays (SharedPreferences)
│   └── SampleData.kt          – demo courses and tasks
├── notifications/             – ReminderScheduler (AlarmManager), ReminderReceiver, BootReceiver
├── util/DateUtils.kt          – date conversion and formatting
└── ui/
    ├── TaskViewModel.kt       – MVVM state (StateFlow) and actions
    ├── TaskProApp.kt          – splash, Navigation Compose graph, bottom navigation
    ├── components/            – shared UI pieces (task row, dialogs, chips...)
    ├── screens/               – Splash, Dashboard, Courses, CourseDetail, TaskList, TaskEdit,
    │                            TaskDetail, Calendar, Settings, About
    └── theme/                 – colours, typography, shapes (light & dark)
app/src/test/                  – JUnit unit tests
```

## Run it
1. Open the project folder in Android Studio and let Gradle sync (JDK 17+).
2. Run on an emulator or a device with Android 8.0 (API 26) or newer. Holidays need an internet connection the first time.
3. For a quick demo: **Settings → Load sample courses & tasks**.
4. Run the unit tests: `./gradlew test`, or right-click `app/src/test` → **Run Tests**.

## Notes
- Reminders use inexact alarms, so a notification can arrive a few minutes late. On Android 13+ the app asks for notification permission the first time a task with a reminder is saved.
- The holiday province is set in `HolidayRepository.PROVINCE` (default `CA-ON`).
