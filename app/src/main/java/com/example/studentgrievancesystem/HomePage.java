package com.example.studentgrievancesystem;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomePage extends AppCompatActivity {

    private CardView submitGrievanceBox, viewStatusBox, notificationsCard;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);


        submitGrievanceBox = findViewById(R.id.submit_grievance_box);
        viewStatusBox = findViewById(R.id.view_status_box);
        notificationsCard = findViewById(R.id.notifications_card);
        bottomNavigationView = findViewById(R.id.bottom_navigation);


        submitGrievanceBox.setOnClickListener(v -> {
            Intent intent = new Intent(HomePage.this, SubmitGrievance.class);
            startActivity(intent);
        });

        viewStatusBox.setOnClickListener(v -> {
            Intent intent = new Intent(HomePage.this, ViewStatus.class);
            startActivity(intent);
        });

        notificationsCard.setOnClickListener(v -> {
            Intent intent = new Intent(HomePage.this, Notification.class);
            startActivity(intent);
        });


        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.home) {
                return true;
            } else if (id == R.id.poll) {
                startActivity(new Intent(HomePage.this, PollActivity.class));
                return true;
            } else if (id == R.id.profile) {
                startActivity(new Intent(HomePage.this, ProfileActivity.class));
                return true;
            }

            return false;
        });
    }
}
