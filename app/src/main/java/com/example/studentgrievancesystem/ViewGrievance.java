package com.example.studentgrievancesystem;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class ViewGrievance extends AppCompatActivity {

    private RecyclerView grievanceRecyclerView;
    private adGrievanceAdapter grievanceAdapter;
    private List<adGrievance> grievanceList;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_grievance);


        databaseReference = FirebaseDatabase.getInstance().getReference("grievances");

        grievanceRecyclerView = findViewById(R.id.grievanceRecyclerView);
        grievanceRecyclerView.setLayoutManager(new LinearLayoutManager(this));


        grievanceList = new ArrayList<>();


        grievanceAdapter = new adGrievanceAdapter(this, grievanceList);


        grievanceRecyclerView.setAdapter(grievanceAdapter);


        loadGrievancesFromDatabase();
    }

    private void loadGrievancesFromDatabase() {

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                grievanceList.clear();


                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {

                    String category = snapshot.child("category").getValue(String.class);
                    String contactInfo = snapshot.child("contactInfo").getValue(String.class);
                    String description = snapshot.child("description").getValue(String.class);
                    String priority = snapshot.child("priority").getValue(String.class);


                    adGrievance grievance = new adGrievance(category, contactInfo, description, priority, null, null);  // Pass 6 arguments if that's what the constructor expects.

                    grievanceList.add(grievance);
                }


                grievanceAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {

            }
        });
    }
}
