# Student Counter Application — Assignment 04

## Objective
An Android application that saves student names and sections in Firebase Cloud Firestore, assigns sequential document IDs (`Student-01`, `Student-02`, ...), and displays saved records.

## Features
- Student name and section input
- Empty-field validation
- Firestore student record creation
- Persistent sequential counter
- Student record retrieval and display
- User-friendly success, empty, and failure messages

## Technologies
- Android Studio
- Java
- XML
- Firebase Cloud Firestore
- Git and GitHub

## Firebase setup
1. Create a Firebase project in the Firebase Console.
2. Add an Android app with package name `com.example.studentcounter`.
3. Download `google-services.json` and place it in the `app/` directory.
4. Enable Cloud Firestore.
5. Open this project in Android Studio and sync Gradle.
6. Run the app on an emulator or Android device.

For development/testing only, temporary Firestore rules may be used. Do not use open test-mode rules in production. A production app must use Firebase Authentication and restrictive security rules.

## Firestore structure
- `students` collection: documents `Student-01`, `Student-02`, etc.; each document has `name` and `section`.
- `counters/studentCounter`: stores `nextNumber`.

The counter and student document are updated in a single Firestore transaction. The transaction reads the persistent next number, creates the corresponding student document, and increments the counter atomically. Therefore, the sequence continues after app restarts and concurrent saves are less likely to create duplicate IDs.

## GitHub safety
Do not commit `google-services.json`, `local.properties`, API keys, passwords, signing keys, or other private configuration. The `.gitignore` file excludes `google-services.json` and `local.properties`. Each person cloning the repository must add their own Firebase configuration file to `app/google-services.json`.

## Screenshots
Add your own screenshots of:
1. Student input screen
2. Student records display screen
3. Firestore `students` collection showing at least three documents
4. The next record (for example, `Student-04`) after restarting the app
