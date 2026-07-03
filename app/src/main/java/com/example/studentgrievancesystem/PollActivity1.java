package com.example.studentgrievancesystem;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PollActivity1 extends AppCompatActivity {

    private RadioGroup radioGroupPollOptions2;
    private Button submitPollButton;
    private TextView pollResultsLabel;
    private TextView pollResultOption1, pollResultOption2, pollResultOption3, pollResultOption4;


    private int academicGrievanceSatisfied = 45;
    private int academicGrievanceNeutral = 35;
    private int academicGrievanceDissatisfied = 10;

    private int financialGrievanceSatisfied = 50;
    private int financialGrievanceNeutral = 30;
    private int financialGrievanceDissatisfied = 20;

    private int hostelGrievanceSatisfied = 40;
    private int hostelGrievanceNeutral = 45;
    private int hostelGrievanceDissatisfied = 15;

    private int infrastructureGrievanceSatisfied = 60;
    private int infrastructureGrievanceNeutral = 30;
    private int infrastructureGrievanceDissatisfied = 10;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_poll1);


        radioGroupPollOptions2 = findViewById(R.id.radioGroup_poll_options_2);
        submitPollButton = findViewById(R.id.submit_poll_button);
        pollResultsLabel = findViewById(R.id.poll_results_label);
        pollResultOption1 = findViewById(R.id.poll_result_option_1);
        pollResultOption2 = findViewById(R.id.poll_result_option_2);
        pollResultOption3 = findViewById(R.id.poll_result_option_3);
        pollResultOption4 = findViewById(R.id.poll_result_option_4);


        String selectedOption = getIntent().getStringExtra("selectedOption");


        submitPollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = radioGroupPollOptions2.getCheckedRadioButtonId();

                if (selectedId != -1) {
                    RadioButton selectedRadioButton = findViewById(selectedId);
                    String satisfactionLevel = selectedRadioButton.getText().toString();


                    pollResultsLabel.setVisibility(View.GONE);
                    pollResultOption1.setVisibility(View.GONE);
                    pollResultOption2.setVisibility(View.GONE);
                    pollResultOption3.setVisibility(View.GONE);
                    pollResultOption4.setVisibility(View.GONE);


                    String toastMessage = "";


                    switch (selectedOption) {
                        case "Academic Grievance":
                            pollResultOption1.setText("Satisfied: " + academicGrievanceSatisfied + "%");
                            pollResultOption2.setText("Neutral: " + academicGrievanceNeutral + "%");
                            pollResultOption3.setText("Dissatisfied: " + academicGrievanceDissatisfied + "%");

                            toastMessage = "Academic Grievance - " + satisfactionLevel + ": " +
                                    getPercentage(academicGrievanceSatisfied, academicGrievanceNeutral, academicGrievanceDissatisfied, satisfactionLevel) + "%";
                            break;

                        case "Financial Grievance":
                            pollResultOption1.setText("Satisfied: " + financialGrievanceSatisfied + "%");
                            pollResultOption2.setText("Neutral: " + financialGrievanceNeutral + "%");
                            pollResultOption3.setText("Dissatisfied: " + financialGrievanceDissatisfied + "%");

                            toastMessage = "Financial Grievance - " + satisfactionLevel + ": " +
                                    getPercentage(financialGrievanceSatisfied, financialGrievanceNeutral, financialGrievanceDissatisfied, satisfactionLevel) + "%";
                            break;

                        case "Hostel/Accommodation Grievance":
                            pollResultOption1.setText("Satisfied: " + hostelGrievanceSatisfied + "%");
                            pollResultOption2.setText("Neutral: " + hostelGrievanceNeutral + "%");
                            pollResultOption3.setText("Dissatisfied: " + hostelGrievanceDissatisfied + "%");

                            toastMessage = "Hostel Grievance - " + satisfactionLevel + ": " +
                                    getPercentage(hostelGrievanceSatisfied, hostelGrievanceNeutral, hostelGrievanceDissatisfied, satisfactionLevel) + "%";
                            break;

                        case "Infrastructure Grievance":
                            pollResultOption1.setText("Satisfied: " + infrastructureGrievanceSatisfied + "%");
                            pollResultOption2.setText("Neutral: " + infrastructureGrievanceNeutral + "%");
                            pollResultOption3.setText("Dissatisfied: " + infrastructureGrievanceDissatisfied + "%");

                            toastMessage = "Infrastructure Grievance - " + satisfactionLevel + ": " +
                                    getPercentage(infrastructureGrievanceSatisfied, infrastructureGrievanceNeutral, infrastructureGrievanceDissatisfied, satisfactionLevel) + "%";
                            break;

                        default:
                            Toast.makeText(PollActivity1.this, "Unknown grievance type", Toast.LENGTH_SHORT).show();
                            return;
                    }


                    Toast.makeText(PollActivity1.this, toastMessage, Toast.LENGTH_LONG).show();


                    pollResultOption4.setVisibility(View.GONE);
                } else {
                    Toast.makeText(PollActivity1.this, "Please select a satisfaction level", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }


    private int getPercentage(int satisfied, int neutral, int dissatisfied, String level) {
        switch (level) {
            case "Satisfied":
                return satisfied;
            case "Neutral":
                return neutral;
            case "Dissatisfied":
                return dissatisfied;
            default:
                return 0;
        }
    }
}
