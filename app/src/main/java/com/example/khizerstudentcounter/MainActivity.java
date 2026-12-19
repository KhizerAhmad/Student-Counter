package com.example.khizerstudentcounter;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText studentName, classSection;
    Button addButton, showButton;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        studentName = findViewById(R.id.studentName);
        classSection = findViewById(R.id.classSection);
        addButton = findViewById(R.id.addButton);
        showButton = findViewById(R.id.showButton);

        db = FirebaseFirestore.getInstance();

        addButton.setOnClickListener(view -> addStudent());

        showButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, StudentListActivity.class);
            startActivity(intent);
        });
    }

    private void addStudent() {
        String name = studentName.getText().toString().trim();
        String section = classSection.getText().toString().trim();

        if (name.isEmpty() || section.isEmpty()) {
            Toast.makeText(this, "Name and section are required", Toast.LENGTH_SHORT).show();
            return;
        }

        // Keep the next student number in Firestore.
        DocumentReference counter = db.collection("counters").document("students");
        addButton.setEnabled(false);

        // Save the student and the next number together.
        db.runTransaction(transaction -> {
            DocumentSnapshot counterData = transaction.get(counter);
            long number = 1;

            if (counterData.exists()) {
                Long next = counterData.getLong("next");
                if (next == null || next < 1) {
                    throw new IllegalStateException("Invalid counter");
                }
                number = next;
            }

            String studentId = String.format(Locale.US, "Student-%02d", number);

            HashMap<String, Object> student = new HashMap<>();
            student.put("name", name);
            student.put("section", section);

            HashMap<String, Object> updatedCounter = new HashMap<>();
            updatedCounter.put("next", number + 1);

            DocumentReference studentRef = db.collection("students").document(studentId);
            transaction.set(studentRef, student);
            transaction.set(counter, updatedCounter);

            return studentId;
        }).addOnSuccessListener(id -> {
            Toast.makeText(this, "Student added: " + id, Toast.LENGTH_SHORT).show();
            studentName.setText("");
            classSection.setText("");
            addButton.setEnabled(true);
        }).addOnFailureListener(error -> {
            Toast.makeText(this, "Could not add student. Try again.", Toast.LENGTH_SHORT).show();
            addButton.setEnabled(true);
        });
    }
}
