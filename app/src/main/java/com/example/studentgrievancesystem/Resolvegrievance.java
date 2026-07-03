package com.example.studentgrievancesystem;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Resolvegrievance extends AppCompatActivity {

    private EditText etAdminSolution;
    private Button btnSubmitSolution;

    private DatabaseReference dbRef;
    private FirebaseFirestore firestore;
    private String grievanceId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resolvegrievance);

        etAdminSolution = findViewById(R.id.solution_input);
        btnSubmitSolution = findViewById(R.id.submit_solution_button);

        grievanceId = getIntent().getStringExtra("grievanceId");

        dbRef = FirebaseDatabase.getInstance().getReference("grievances").child(grievanceId);
        firestore = FirebaseFirestore.getInstance();

        btnSubmitSolution.setOnClickListener(v -> {
            String adminSolution = etAdminSolution.getText().toString().trim();

            if (TextUtils.isEmpty(adminSolution)) {
                etAdminSolution.setError("Solution is required");
            } else {
                submitSolution(adminSolution);
            }
        });
    }

    private void submitSolution(String solution) {
        dbRef.child("adminSolution").setValue(solution)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        dbRef.child("status").setValue("Resolved")
                                .addOnCompleteListener(statusTask -> {
                                    if (statusTask.isSuccessful()) {
                                        sendNotification();
                                        Toast.makeText(Resolvegrievance.this, "Solution submitted successfully!", Toast.LENGTH_SHORT).show();
                                        etAdminSolution.setText("");
                                        btnSubmitSolution.setEnabled(false);
                                        finish();
                                    } else {
                                        Toast.makeText(Resolvegrievance.this, "Failed to update status", Toast.LENGTH_SHORT).show();
                                    }
                                });
                    } else {
                        Toast.makeText(Resolvegrievance.this, "Failed to submit solution", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void sendNotification() {
        Map<String, Object> notification = new HashMap<>();
        notification.put("title", "Grievance Resolved");
        notification.put("message", "Grievance ID " + grievanceId + " has been resolved.");
        notification.put("timestamp", FieldValue.serverTimestamp());

        firestore.collection("Notifications")
                .add(notification)
                .addOnSuccessListener(documentReference -> {

                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Notification failed", Toast.LENGTH_SHORT).show();
                });
    }
}