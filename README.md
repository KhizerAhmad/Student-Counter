# Student Counter - Assignment 04

Mobile Application Development (CS02310)

- Student: Khizer Ahmed
- SAP ID: 70146890
- Section: 7-W

## About the app

A simple Android application using Java, XML and Cloud Firestore. The first screen
adds a student. The second screen shows saved records. The counter stays in
Firestore, so IDs continue even if the application is restarted.

## Setup in Android Studio

1. Extract the ZIP and open the StudentCounter folder in Android Studio.
2. Install the Android SDK required by the project (compile SDK 37), if prompted.
3. Create your own Firebase project and enable Cloud Firestore.
4. Register an Android app using the package name
   `com.example.khizerstudentcounter`.
5. Download the Firebase project's `google-services.json` into the app folder.
   It is not included, so this app will not access anyone else's Firebase data.
6. Configure restricted Firestore rules and use your own authorized test project.
   For a classroom demo use a dedicated test database, not production data.
7. Sync the Gradle project and run the app on an emulator or Android phone.

## How the code works

- MainActivity.java: checks the two input fields and saves an entry.
- StudentListActivity.java: reads the documents and displays them in a ListView.
- activity_main.xml: simple entry form with two buttons.
- activity_student_list.xml: list screen.
- student_row.xml: simple text layout for a student record.

The `counters/students` document holds a numeric `next` field. A new counter
starts at 1. A Firestore transaction writes both the student document and the
updated counter value together. No student IDs are hard-coded.

## Test with three students

Start with an empty, dedicated test database. Do not clear someone else's database.

| Save order | Name | Section | Expected ID |
| --- | --- | --- | --- |
| 1 | Ayesha Malik | 7-W | Student-01 |
| 2 | Bilal Khan | 7-X | Student-02 |
| 3 (after restarting) | Sara Ali | 7-W | Student-03 |

1. Add Ayesha and Bilal.
2. Close the app completely and reopen it.
3. Add Sara. Her ID should be Student-03.
4. Tap Show Students. All three records should be displayed.
5. Try saving with a field blank. It should show the validation message.
6. In your own Firebase Console, confirm there are three student documents and
   `counters/students.next` is 4. Capture your real screenshots.

These are expected results, not automated test results. The code allows more
than three records; three is simply the assignment's example.
