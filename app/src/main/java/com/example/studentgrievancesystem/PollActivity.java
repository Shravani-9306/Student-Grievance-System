package com.example.studentgrievancesystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;

public class PollActivity extends AppCompatActivity {

    private RadioGroup radioGroupPollOptions;
    private Button submitPollButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_poll);


        radioGroupPollOptions = findViewById(R.id.radioGroup_poll_options);
        submitPollButton = findViewById(R.id.submit_poll_button);


        submitPollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int selectedId = radioGroupPollOptions.getCheckedRadioButtonId();

                if (selectedId != -1) {

                    RadioButton selectedRadioButton = findViewById(selectedId);
                    String selectedOption = selectedRadioButton.getText().toString();


                    Intent intent = new Intent(PollActivity.this, PollActivity1.class);
                    intent.putExtra("selectedOption", selectedOption);
                    startActivity(intent);
                }
            }
        });
    }
}
