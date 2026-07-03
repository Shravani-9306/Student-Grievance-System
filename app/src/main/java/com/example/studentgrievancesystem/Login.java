package com.example.studentgrievancesystem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

public class Login extends AppCompatActivity {
    EditText mEmail, mPassword;
    Button mLoginBtn;
    TextView mRegisterText;
    ProgressBar progressBar;
    FirebaseAuth fAuth;
    boolean isPasswordVisible = false;
    boolean isAdmin = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mEmail = findViewById(R.id.email);
        mPassword = findViewById(R.id.password);
        mLoginBtn = findViewById(R.id.loginbtn);
        mRegisterText = findViewById(R.id.text);
        progressBar = findViewById(R.id.progressBar);
        Toolbar toolbar = findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        fAuth = FirebaseAuth.getInstance();

        mRegisterText.setOnClickListener(v -> {
            if (!isAdmin) {
                startActivity(new Intent(getApplicationContext(), Register.class));
            } else {
                Toast.makeText(Login.this, "Admin cannot register.", Toast.LENGTH_SHORT).show();
            }
        });

        mPassword.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                if (event.getRawX() >= (mPassword.getRight() - mPassword.getCompoundDrawables()[2].getBounds().width())) {
                    if (isPasswordVisible) {
                        mPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                        mPassword.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_off_24, 0);
                        isPasswordVisible = false;
                    } else {
                        mPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                        mPassword.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_24, 0);
                        isPasswordVisible = true;
                    }
                    mPassword.setSelection(mPassword.getText().length());
                    return true;
                }
            }
            return false;
        });

        mLoginBtn.setOnClickListener(v -> {
            String email = mEmail.getText().toString().trim();
            String password = mPassword.getText().toString().trim();

            if (TextUtils.isEmpty(email)) {
                mEmail.setError("Email is required.");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                mEmail.setError("Please enter a valid email.");
                return;
            }

            if (TextUtils.isEmpty(password)) {
                mPassword.setError("Password is required.");
                return;
            }

            if (password.length() < 6) {
                mPassword.setError("Password must be >= 6 characters.");
                return;
            }

            progressBar.setVisibility(View.VISIBLE);

            if (isAdmin) {
                if (email.equals("sgs123@gmail.com") && password.equals("SGS3456")) {
                    Toast.makeText(Login.this, "Admin Logged in Successfully", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(), adHomepage.class));
                    finish();
                } else {
                    Toast.makeText(Login.this, "Invalid Admin Credentials", Toast.LENGTH_SHORT).show();
                    progressBar.setVisibility(View.GONE);
                }
            } else {
                fAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(Login.this, "Logged in Successfully", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(getApplicationContext(), HomePage.class));
                        finish();
                    } else {
                        String message = task.getException() != null ? task.getException().getMessage() : "Unknown error occurred.";
                        Toast.makeText(Login.this, "Error: " + message, Toast.LENGTH_SHORT).show();
                        progressBar.setVisibility(View.GONE);
                    }
                });
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.login_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.student) {
            isAdmin = false;
            mEmail.setHint("Enter Student Email");
            mRegisterText.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Student Login Selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if (itemId == R.id.admin) {
            isAdmin = true;
            mEmail.setHint("Enter Admin Email");
            mRegisterText.setVisibility(View.GONE);
            Toast.makeText(this, "Admin Login Selected", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
