package com.example.studentgrievancesystem;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class adLogin extends AppCompatActivity {

    private EditText emailEditText, passwordEditText;
    private Button loginButton;
    private ProgressBar progressBar;


    private static final String STATIC_EMAIL = "admin@example.com";
    private static final String STATIC_PASSWORD = "admin123";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ad_login);


        emailEditText = findViewById(R.id.email);
        passwordEditText = findViewById(R.id.password);
        loginButton = findViewById(R.id.loginbtn);
        progressBar = findViewById(R.id.progressBar);


        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser();
            }
        });
    }

    private void loginUser() {

        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();


        if (TextUtils.isEmpty(email)) {
            emailEditText.setError("Email is required.");
            return;
        }

        if (TextUtils.isEmpty(password)) {
            passwordEditText.setError("Password is required.");
            return;
        }


        progressBar.setVisibility(View.VISIBLE);


        if (email.equals(STATIC_EMAIL) && password.equals(STATIC_PASSWORD)) {

            Toast.makeText(adLogin.this, "Login successful.", Toast.LENGTH_SHORT).show();

        } else {

            Toast.makeText(adLogin.this, "Authentication failed. Invalid email or password.", Toast.LENGTH_LONG).show();
        }


        progressBar.setVisibility(View.INVISIBLE);
    }
}
