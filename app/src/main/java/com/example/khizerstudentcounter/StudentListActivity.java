package com.example.khizerstudentcounter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldPath;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Source;

import java.util.ArrayList;

public class StudentListActivity extends AppCompatActivity {

    TextView message;
    ListView studentList;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        message = findViewById(R.id.message);
        studentList = findViewById(R.id.studentList);
        db = FirebaseFirestore.getInstance();

        loadStudents();
    }

    private void loadStudents() {
        db.collection("students")
                .orderBy(FieldPath.documentId())
                .get(Source.SERVER)
                .addOnSuccessListener(result -> {
                    ArrayList<String> records = new ArrayList<>();

                    for (DocumentSnapshot student : result) {
                        String id = student.getId();
                        String name = student.getString("name");
                        String section = student.getString("section");

                        records.add(id + "\nName: " + name + "\nSection: " + section);
                    }

                    if (records.isEmpty()) {
                        message.setText("No students saved");
                    } else {
                        message.setText("Saved students");
                        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                                this, R.layout.student_row, records);
                        studentList.setAdapter(adapter);
                    }
                })
                .addOnFailureListener(error -> {
                    message.setText("Could not load students. Try again.");
                });
    }
}
