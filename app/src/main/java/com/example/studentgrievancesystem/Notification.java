package com.example.studentgrievancesystem;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class Notification extends AppCompatActivity {

    private TextView notificationsList, notificationCount;
    private FirebaseFirestore db;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        notificationsList = findViewById(R.id.notifications_list);
        notificationCount = findViewById(R.id.notification_count);
        progressBar = findViewById(R.id.progressBar);
        db = FirebaseFirestore.getInstance();


        notificationsList.setVisibility(View.GONE);
        notificationCount.setVisibility(View.GONE);
        progressBar.setVisibility(View.VISIBLE);

        fetchNotifications();
    }

    private void fetchNotifications() {

        db.collection("Notifications")
                .orderBy("timestamp", Query.Direction.DESCENDING)  // Make sure "timestamp" exists in your Firestore documents
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    StringBuilder builder = new StringBuilder();
                    int count = 0;


                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                        count++;
                        String title = doc.getString("title");
                        String message = doc.getString("message");


                        builder.append("• ").append(title != null ? title : "No Title")
                                .append(":\n").append(message != null ? message : "No Message")
                                .append("\n\n");
                    }


                    progressBar.setVisibility(View.GONE);
                    notificationsList.setVisibility(View.VISIBLE);


                    notificationCount.setVisibility(View.VISIBLE);
                    notificationCount.setText("You have " + count + " notifications");


                    if (builder.length() > 0) {
                        notificationsList.setText(builder.toString());
                    } else {
                        notificationsList.setText("No new notifications.");
                    }
                })
                .addOnFailureListener(e -> {

                    progressBar.setVisibility(View.GONE);
                    notificationsList.setVisibility(View.VISIBLE);
                    notificationCount.setVisibility(View.GONE);
                    notificationsList.setText("Failed to load notifications. Error: " + e.getMessage());


                    e.printStackTrace();
                });
    }
}