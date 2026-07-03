package com.example.studentgrievancesystem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class adHomepage extends AppCompatActivity {
    private CardView viewGrievancesBox, viewFeedbackBox, resolveSolutionBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ad_homepage);


                viewGrievancesBox = findViewById(R.id.view_grievances_box);
                viewFeedbackBox = findViewById(R.id.view_feedback_box);
                resolveSolutionBox = findViewById(R.id.view_solution_box);


                viewGrievancesBox.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(adHomepage.this, ViewGrievance.class);
                        startActivity(intent);
                    }
                });


                viewFeedbackBox.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent = new Intent(adHomepage.this, ViewFeedback.class);
                        startActivity(intent);
                    }
                });

        resolveSolutionBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String grievanceId = "some_grievance_id";


                Intent intent = new Intent(adHomepage.this, Resolvegrievance.class);
                intent.putExtra("grievanceId", grievanceId);
                startActivity(intent);
            }
        });


            }
        }