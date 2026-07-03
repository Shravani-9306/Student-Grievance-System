package com.example.studentgrievancesystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class ProfileActivity extends AppCompatActivity {

    private TextView profileName, profileEmail;
    private Button btnEditProfile, btnLogout, btnFeedback;


    private FirebaseFirestore db;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);


        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();


        profileName = findViewById(R.id.profile_name);
        profileEmail = findViewById(R.id.profile_email);
        btnEditProfile = findViewById(R.id.btn_edit_profile);
        btnLogout = findViewById(R.id.btn_logout);
        btnFeedback = findViewById(R.id.Feedback);


        loadProfileData();


        btnEditProfile.setOnClickListener(v -> {

            Intent intent = new Intent(ProfileActivity.this, Edit_profile_bottom_sheet.class);
            startActivity(intent);
        });


        btnLogout.setOnClickListener(v -> {

            FirebaseAuth.getInstance().signOut();


            Intent intent = new Intent(ProfileActivity.this, Login.class);
            startActivity(intent);
            finish();
        });


        btnFeedback.setOnClickListener(v -> {

            Intent intent = new Intent(ProfileActivity.this, Feedback.class);
            startActivity(intent);
        });
    }

    private void loadProfileData() {
        db.collection("users").document(userId).get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {

                        profileName.setText(documentSnapshot.getString("name"));
                        profileEmail.setText(documentSnapshot.getString("email"));
                    }
                })
                .addOnFailureListener(e -> {

                });
    }
}
