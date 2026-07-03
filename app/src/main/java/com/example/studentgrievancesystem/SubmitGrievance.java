package com.example.studentgrievancesystem;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class SubmitGrievance extends AppCompatActivity {

    private static final int PICK_FILE_REQUEST_CODE = 1;
    private EditText etDescription, etContact;
    private AutoCompleteTextView grievanceCategory;
    private RadioGroup radioGroupPriority;
    private RadioButton selectedPriority;
    private Button btnAttachFile, btnSubmit, btnClear;
    private Uri fileUri;

    private DatabaseReference dbRef;

    private String[] grievanceCategories = {
            "Academic Grievances", "Administrative Grievances", "Financial Grievances",
            "Examination and Results Grievances", "Hostel/Accommodation Grievances",
            "Disciplinary Grievances", "Staff/Faculty Grievances",
            "Infrastructure and Facilities Grievances", "Discrimination and Harassment Grievances",
            "Extra-curricular Grievances"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submit_grievance);

        dbRef = FirebaseDatabase.getInstance().getReference("grievances");

        grievanceCategory = findViewById(R.id.auto_complete_textView);
        etDescription = findViewById(R.id.et_description);
        etContact = findViewById(R.id.contact);
        radioGroupPriority = findViewById(R.id.radio_group_priority);
        btnAttachFile = findViewById(R.id.btn_attach);
        btnSubmit = findViewById(R.id.btn_submit);
        btnClear = findViewById(R.id.btn_clear);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_dropdown_item_1line, grievanceCategories
        );
        grievanceCategory.setAdapter(adapter);
        grievanceCategory.setText(grievanceCategories[0], false);

        btnAttachFile.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("*/*");
            String[] mimeTypes = {"image/*", "video/*"};
            intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
            startActivityForResult(Intent.createChooser(intent, "Select File"), PICK_FILE_REQUEST_CODE);
        });

        btnSubmit.setOnClickListener(v -> {
            int selectedId = radioGroupPriority.getCheckedRadioButtonId();
            if (selectedId != -1) {
                selectedPriority = findViewById(selectedId);
            }

            if (validateForm()) {
                storeGrievance();
            }
        });

        btnClear.setOnClickListener(v -> clearForm());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_FILE_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            fileUri = data.getData();
            Toast.makeText(this, "File Selected: " + fileUri.getLastPathSegment(), Toast.LENGTH_SHORT).show();
        }
    }

    private boolean validateForm() {
        if (etDescription.getText().toString().trim().isEmpty()) {
            etDescription.setError("Description is required");
            return false;
        }

        if (selectedPriority == null) {
            Toast.makeText(this, "Please select a priority", Toast.LENGTH_SHORT).show();
            return false;
        }

        String contactInput = etContact.getText().toString().trim();

        if (contactInput.isEmpty()) {
            etContact.setError("Contact info is required");
            return false;
        }


        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";


        String mobilePattern = "^[0-9]{10}$";


        if (!contactInput.matches(emailPattern) && !contactInput.matches(mobilePattern)) {
            etContact.setError("Enter a valid email or 10-digit mobile number");
            return false;
        }

        return true;
    }


    private void storeGrievance() {
        String studentId = FirebaseAuth.getInstance().getCurrentUser() != null ?
                FirebaseAuth.getInstance().getCurrentUser().getUid() : "anonymous_student";

        Map<String, Object> grievance = new HashMap<>();
        grievance.put("studentId", studentId);
        grievance.put("category", grievanceCategory.getText().toString());
        grievance.put("description", etDescription.getText().toString());
        grievance.put("priority", selectedPriority.getText().toString());
        grievance.put("contactInfo", etContact.getText().toString());
        grievance.put("attachment", fileUri != null ? fileUri.toString() : "");
        grievance.put("status", "Pending");
        grievance.put("adminSolution", "");

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
        grievance.put("submittedAt", timestamp);

        dbRef.push()
                .setValue(grievance)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Grievance Submitted Successfully", Toast.LENGTH_SHORT).show();

                })
                .addOnFailureListener(e -> Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void clearForm() {
        grievanceCategory.setText(grievanceCategories[0], false);
        etDescription.setText("");
        radioGroupPriority.clearCheck();
        etContact.setText("");
        fileUri = null;
    }
}
