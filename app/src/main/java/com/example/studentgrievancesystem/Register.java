package com.example.studentgrievancesystem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.messaging.FirebaseMessaging;

import java.util.HashMap;
import java.util.Map;

public class Register extends AppCompatActivity {
    public static final String TAG = "TAG";
    EditText mFullname, mEmail, mPassword, mRepassword;
    Button mRegbtn;
    TextView mloginbtn;
    ProgressBar progressBar;
    FirebaseFirestore fstore;
    String userID;
    FirebaseAuth fAuth;


    boolean isPasswordVisible = false;
    boolean isRepasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        mFullname = findViewById(R.id.fullname);
        mEmail = findViewById(R.id.email);
        mPassword = findViewById(R.id.password);
        mRepassword = findViewById(R.id.repassword);
        mRegbtn = findViewById(R.id.regbtn);
        mloginbtn = findViewById(R.id.text);
        progressBar = findViewById(R.id.progressBar);

        fAuth = FirebaseAuth.getInstance();
        fstore = FirebaseFirestore.getInstance();

        if (fAuth.getCurrentUser() != null) {
            startActivity(new Intent(getApplicationContext(), HomePage.class));
            finish();
        }

        mloginbtn.setOnClickListener(view -> {
            startActivity(new Intent(getApplicationContext(), Login.class));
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

        mRepassword.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                if (event.getRawX() >= (mRepassword.getRight() - mRepassword.getCompoundDrawables()[2].getBounds().width())) {
                    if (isRepasswordVisible) {
                        mRepassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                        mRepassword.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_off_24, 0);
                        isRepasswordVisible = false;
                    } else {
                        mRepassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                        mRepassword.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.baseline_visibility_24, 0);
                        isRepasswordVisible = true;
                    }
                    mRepassword.setSelection(mRepassword.getText().length());
                    return true;
                }
            }
            return false;
        });


        mRegbtn.setOnClickListener(view -> {
            final String email = mEmail.getText().toString().trim();
            String password = mPassword.getText().toString().trim();
            String repassword = mRepassword.getText().toString().trim();
            final String fullname = mFullname.getText().toString().trim();

            if (TextUtils.isEmpty(fullname)) {
                mFullname.setError("Full Name is Required");
                return;
            }

            if (TextUtils.isEmpty(email)) {
                mEmail.setError("Email is Required");
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                mEmail.setError("Enter a valid Email ID");
                return;
            }

            if (TextUtils.isEmpty(password)) {
                mPassword.setError("Password is Required");
                return;
            }

            if (password.length() < 6) {
                mPassword.setError("Password must be >= 6 characters");
                return;
            }

            if (!password.equals(repassword)) {
                mRepassword.setError("Passwords do not match");
                return;
            }

            progressBar.setVisibility(View.VISIBLE);

            fAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    FirebaseUser fuser = fAuth.getCurrentUser();
                    assert fuser != null;
                    fuser.sendEmailVerification().addOnSuccessListener(unused -> {
                        Toast.makeText(Register.this, "Verification Email Sent", Toast.LENGTH_SHORT).show();
                    }).addOnFailureListener(e -> {
                        Log.d(TAG, "Email not sent: " + e.getMessage());
                    });

                    userID = fuser.getUid();
                    FirebaseMessaging.getInstance().getToken().addOnCompleteListener(tokenTask -> {
                        if (tokenTask.isSuccessful()) {
                            String fcmToken = tokenTask.getResult();

                            DocumentReference documentReference = fstore.collection("users").document(userID);
                            Map<String, Object> user = new HashMap<>();
                            user.put("fname", fullname);
                            user.put("email", email);
                            user.put("fcmToken", fcmToken);

                            documentReference.set(user)
                                    .addOnSuccessListener(unused -> Log.d(TAG, "User profile created with FCM token"))
                                    .addOnFailureListener(e -> Log.d(TAG, "Error saving user: " + e.toString()));
                        } else {
                            Log.w(TAG, "Fetching FCM token failed", tokenTask.getException());
                        }
                    });

                    Toast.makeText(Register.this, "Registered successfully", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(), Login.class));
                } else {
                    Toast.makeText(Register.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                }
                progressBar.setVisibility(View.GONE);
            });
        });
    }
}
