package com.example.studentcounter;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private EditText editStudentName, editSection;
    private Button btnSaveStudent, btnViewStudents;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = FirebaseFirestore.getInstance();
        editStudentName = findViewById(R.id.editStudentName);
        editSection = findViewById(R.id.editSection);
        btnSaveStudent = findViewById(R.id.btnSaveStudent);
        btnViewStudents = findViewById(R.id.btnViewStudents);

        btnSaveStudent.setOnClickListener(v -> saveStudent());
        btnViewStudents.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, StudentsActivity.class)));
    }

    private void saveStudent() {
        String name = editStudentName.getText().toString().trim();
        String section = editSection.getText().toString().trim();

        if (name.isEmpty() || section.isEmpty()) {
            Toast.makeText(this, "Please enter both student name and section.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        btnSaveStudent.setEnabled(false);

        // The counter and student record are written in one Firestore transaction.
        // This prevents duplicate IDs if two saves happen close together.
        db.runTransaction(transaction -> {
            com.google.firebase.firestore.DocumentReference counterRef =
                    db.collection("counters").document("studentCounter");

            com.google.firebase.firestore.DocumentSnapshot counterSnapshot =
                    transaction.get(counterRef);

            long nextNumber = 1;
            if (counterSnapshot.exists() && counterSnapshot.getLong("nextNumber") != null) {
                nextNumber = counterSnapshot.getLong("nextNumber");
            }

            String studentId = String.format(Locale.US, "Student-%02d", nextNumber);
            com.google.firebase.firestore.DocumentReference studentRef =
                    db.collection("students").document(studentId);

            Map<String, Object> student = new HashMap<>();
            student.put("name", name);
            student.put("section", section);

            transaction.set(studentRef, student);

            Map<String, Object> counter = new HashMap<>();
            counter.put("nextNumber", nextNumber + 1);
            transaction.set(counterRef, counter);

            return studentId;
        }).addOnSuccessListener(studentId -> {
            btnSaveStudent.setEnabled(true);
            editStudentName.setText("");
            editSection.setText("");
            Toast.makeText(this, "Saved successfully as " + studentId,
                    Toast.LENGTH_LONG).show();
        }).addOnFailureListener(error -> {
            btnSaveStudent.setEnabled(true);
            Toast.makeText(this, "Save failed: " + error.getMessage(),
                    Toast.LENGTH_LONG).show();
        });
    }
}
