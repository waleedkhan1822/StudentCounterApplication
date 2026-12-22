# MOBILE APPLICATION DEVELOPMENT — CS02310
## Assignment 04: Firebase Cloud Firestore — Student Counter Application

**Student Name:** Fakiha Nadeem  
**Student ID:** 70150132  
**Section:** W  
**GitHub Repository URL:** [Paste your public repository URL here]

## 1. Application Description
The Student Counter application allows a user to enter a student's name and section, save the record in Firebase Cloud Firestore, and view all saved student records. Each record receives a sequential document ID such as Student-01, Student-02, and Student-03.

## 2. Counter Persistence Approach
The application stores the next available number in the Firestore document `counters/studentCounter`, using the field `nextNumber`. When a student is saved, a Firestore transaction reads this value, creates the student document with the corresponding ID, and increments the counter. Both operations occur in the same transaction. This means the counter is stored remotely and does not reset when the application is closed or reopened.

## 3. Application Screenshots
**Figure 1 — Student input screen:**  
[Insert your screenshot here]

**Figure 2 — Student records display screen:**  
[Insert your screenshot here]

## 4. Firebase Console Evidence
**Figure 3 — `students` collection with Student-01, Student-02, and Student-03:**  
[Insert your Firebase Console screenshot here]

**Figure 4 — Counter continuation after restarting the application (Student-04):**  
[Insert your evidence screenshot here]

## 5. Testing
Replace the result column with the actual result observed after running your application.

| Test | Action | Expected Result | Actual Result |
|---|---|---|---|
| 1 | Save at least three different student records. | Firestore contains Student-01, Student-02, and Student-03. | [Enter actual result] |
| 2 | Close and reopen the app, then save another record. | The next ID continues, for example Student-04. | [Enter actual result] |
| 3 | Open the student display screen. | All saved records and their details are displayed. | [Enter actual result] |
| 4 | Try to save with one or more empty fields. | Save is prevented and a validation message appears. | [Enter actual result] |

## 6. Issue Encountered and Resolution
**Example to adapt only if this was the issue you actually encountered:** Initially, the student ID counter could restart when the application was reopened because it was stored only in the app's temporary memory. This was resolved by storing the next number in a Firestore counter document and updating it in the same transaction as the student record.

## 7. Conclusion
The application demonstrates student record creation and retrieval using Firebase Cloud Firestore. It validates user input, generates sequential document IDs using a persistent counter, and displays the saved student information.
