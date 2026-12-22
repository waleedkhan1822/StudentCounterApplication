package com.example.studentcounter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentsActivity extends AppCompatActivity {

    private ListView listStudents;
    private final ArrayList<String> studentRows = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_students);

        listStudents = findViewById(R.id.listStudents);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, studentRows);
        listStudents.setAdapter(adapter);

        loadStudents();
    }

    private void loadStudents() {
        FirebaseFirestore.getInstance()
                .collection("students")
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    studentRows.clear();

                    List<DocumentSnapshot> documents = new ArrayList<>(querySnapshot.getDocuments());
                    documents.sort(Comparator.comparing(DocumentSnapshot::getId));

                    for (DocumentSnapshot document : documents) {
                        String name = document.getString("name");
                        String section = document.getString("section");

                        studentRows.add("Document ID: " + document.getId()
                                + "\nName: " + (name == null ? "N/A" : name)
                                + "\nSection: " + (section == null ? "N/A" : section));
                    }

                    adapter.notifyDataSetChanged();

                    if (studentRows.isEmpty()) {
                        Toast.makeText(this, "No student records found.",
                                Toast.LENGTH_LONG).show();
                    }
                })
                .addOnFailureListener(error ->
                        Toast.makeText(this, "Could not load students: " + error.getMessage(),
                                Toast.LENGTH_LONG).show());
    }
}
