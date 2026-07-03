package com.example.studentgrievancesystem;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Edit_profile_bottom_sheet extends AppCompatActivity {

    private EditText editName, editEmail, editPhone;
    private Button btnSave;


    private FirebaseFirestore db;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile_bottom_sheet);


        db = FirebaseFirestore.getInstance();
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();


        editName = findViewById(R.id.edit_name);
        editEmail = findViewById(R.id.edit_email);
        editPhone = findViewById(R.id.edit_phone);
        btnSave = findViewById(R.id.btn_save);


        loadProfileData();


        btnSave.setOnClickListener(v -> saveProfileData());
    }

    private void loadProfileData() {
        db.collection("users").document(userId).get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {

                        editName.setText(documentSnapshot.getString("name"));
                        editEmail.setText(documentSnapshot.getString("email"));
                        editPhone.setText(documentSnapshot.getString("phone"));
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(Edit_profile_bottom_sheet.this, "Failed to load profile", Toast.LENGTH_SHORT).show();
                });
    }

    private void saveProfileData() {
        String name = editName.getText().toString();
        String email = editEmail.getText().toString();
        String phone = editPhone.getText().toString();


        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Name and Email are required", Toast.LENGTH_SHORT).show();
            return;
        }


        Map<String, Object> updatedProfile = new HashMap<>();
        updatedProfile.put("name", name);
        updatedProfile.put("email", email);
        updatedProfile.put("phone", phone);


        db.collection("users").document(userId).update(updatedProfile)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(Edit_profile_bottom_sheet.this, "Profile Updated Successfully", Toast.LENGTH_SHORT).show();


                    Intent intent = new Intent(Edit_profile_bottom_sheet.this, ProfileActivity.class);
                    startActivity(intent);
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(Edit_profile_bottom_sheet.this, "Failed to update profile", Toast.LENGTH_SHORT).show();
                });
    }
}
