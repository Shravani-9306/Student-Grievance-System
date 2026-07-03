package com.example.studentgrievancesystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class Feedback extends AppCompatActivity {

    private EditText etName, etEmail, etFeedback;
    private Switch switchAnonymous;
    private Button btnSubmit, btnReset;
    private TextView emoji1, emoji2, emoji3, emoji4, emoji5;

    private String selectedEmoji = "";

    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);


        db = FirebaseFirestore.getInstance();


        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etFeedback = findViewById(R.id.etFeedback);
        switchAnonymous = findViewById(R.id.switchAnonymous);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnReset = findViewById(R.id.btnReset);

        emoji1 = findViewById(R.id.emoji1);
        emoji2 = findViewById(R.id.emoji2);
        emoji3 = findViewById(R.id.emoji3);
        emoji4 = findViewById(R.id.emoji4);
        emoji5 = findViewById(R.id.emoji5);


        emoji1.setOnClickListener(v -> selectEmoji(emoji1));
        emoji2.setOnClickListener(v -> selectEmoji(emoji2));
        emoji3.setOnClickListener(v -> selectEmoji(emoji3));
        emoji4.setOnClickListener(v -> selectEmoji(emoji4));
        emoji5.setOnClickListener(v -> selectEmoji(emoji5));


        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String feedbackText = etFeedback.getText().toString().trim();

            boolean isAnonymous = switchAnonymous.isChecked();
            if (isAnonymous) {
                name = "Anonymous";
                email = "N/A";
            }

            if (feedbackText.isEmpty()) {
                Toast.makeText(Feedback.this, "Please provide feedback", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedEmoji.isEmpty()) {
                Toast.makeText(Feedback.this, "Please select an emoji rating", Toast.LENGTH_SHORT).show();
                return;
            }


            Map<String, Object> feedback = new HashMap<>();
            feedback.put("name", name);
            feedback.put("email", email);
            feedback.put("feedback", feedbackText);
            feedback.put("emojiRating", selectedEmoji);
            feedback.put("anonymous", isAnonymous);
            feedback.put("timestamp", System.currentTimeMillis());


            db.collection("Feedbacks")
                    .add(feedback)
                    .addOnSuccessListener(documentReference -> {
                        Toast.makeText(Feedback.this, "Feedback submitted successfully", Toast.LENGTH_SHORT).show();
                        resetForm();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(Feedback.this, "Failed to submit feedback", Toast.LENGTH_SHORT).show();
                    });
        });


        btnReset.setOnClickListener(v -> resetForm());
    }

    private void selectEmoji(TextView selected) {
        emoji1.setTextColor(getResources().getColor(R.color.default_emoji_color));
        emoji2.setTextColor(getResources().getColor(R.color.default_emoji_color));
        emoji3.setTextColor(getResources().getColor(R.color.default_emoji_color));
        emoji4.setTextColor(getResources().getColor(R.color.default_emoji_color));
        emoji5.setTextColor(getResources().getColor(R.color.default_emoji_color));

        selected.setTextColor(getResources().getColor(R.color.selected_emoji_color));
        selectedEmoji = selected.getText().toString();
    }

    private void resetForm() {
        etName.setText("");
        etEmail.setText("");
        etFeedback.setText("");
        switchAnonymous.setChecked(false);

        emoji1.setTextColor(getResources().getColor(R.color.default_emoji_color));
        emoji2.setTextColor(getResources().getColor(R.color.default_emoji_color));
        emoji3.setTextColor(getResources().getColor(R.color.default_emoji_color));
        emoji4.setTextColor(getResources().getColor(R.color.default_emoji_color));
        emoji5.setTextColor(getResources().getColor(R.color.default_emoji_color));

        selectedEmoji = "";
    }
}
