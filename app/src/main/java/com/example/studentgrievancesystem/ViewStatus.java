package com.example.studentgrievancesystem;

import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ViewStatus extends AppCompatActivity {

    private TextView statusTextView, solutionTextView;
    private DatabaseReference grievanceRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_status);

        statusTextView = findViewById(R.id.statusTextView);
        solutionTextView = findViewById(R.id.solutionTextView);


        String grievanceId = "some_grievance_id";

        grievanceRef = FirebaseDatabase.getInstance().getReference("grievances").child(grievanceId);

        grievanceRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String status = snapshot.child("status").getValue(String.class);
                    String adminSolution = snapshot.child("adminSolution").getValue(String.class);

                    statusTextView.setText("Status: " + status);
                    solutionTextView.setText("Admin Solution: " + adminSolution);
                } else {
                    statusTextView.setText("Grievance not found");
                    solutionTextView.setText("");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                statusTextView.setText("Error: " + error.getMessage());
            }
        });
    }
}
