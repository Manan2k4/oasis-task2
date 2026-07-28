# To-Do App

A local Android to-do application with a simple sign-up, login, and task-management flow.

## Features

- Register a local user account
- Log in with registered credentials
- Add tasks
- View saved tasks, newest first
- Delete tasks
- Log out and return to the login screen
- Persist data locally with SQLite

## Built with

- Java
- Android Views and XML layouts
- SQLite via `SQLiteOpenHelper`
- Android SDK 24+

## Run locally

1. Clone this repository.
2. Open it in Android Studio.
3. Allow Gradle to sync.
4. Run the app on an emulator or Android device.

## Notes

This is a learning project. Authentication and task storage are local to the device; it does not use a server or cloud service.

## Project structure

- `LoginActivity` — user sign-in
- `SignUpActivity` — local account registration
- `MainActivity` — add, display, and delete tasks
- `DatabaseHelper` — SQLite database creation and queries
