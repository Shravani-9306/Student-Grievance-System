package com.example.studentgrievancesystem;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ViewHistory extends AppCompatActivity {

    private RecyclerView recyclerView;
    private GrievanceAdapter grievanceAdapter;
    private List<String> grievanceList;
    private List<String> filteredList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_history);


        recyclerView = findViewById(R.id.rvGrievanceList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        grievanceList = new ArrayList<>();
        filteredList = new ArrayList<>();
        loadGrievanceData();


        grievanceAdapter = new GrievanceAdapter(this, filteredList);
        recyclerView.setAdapter(grievanceAdapter);


        EditText etSearch = findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterGrievances(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
    }


    private void loadGrievanceData() {
        grievanceList.add("Academic Grievance");
        grievanceList.add("Financial Grievance");
        grievanceList.add("Hostel/Accommodation Grievance");
        grievanceList.add("Examination and Results Grievances");
        grievanceList.add("Administrative Grievances");
        grievanceList.add("Disciplinary Grievances");
        grievanceList.add("Staff/Faculty Grievances");
        grievanceList.add("Infrastructure and Facilities Grievances");
        grievanceList.add("Discrimination and Harassment Grievances");
        grievanceList.add("Extra-curricular Grievances");

        filteredList.addAll(grievanceList);
    }


    private void filterGrievances(String query) {
        filteredList.clear();
        if (query.isEmpty()) {
            filteredList.addAll(grievanceList);
        } else {
            for (String grievance : grievanceList) {
                if (grievance.toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(grievance);
                }
            }
        }
        grievanceAdapter.notifyDataSetChanged();
    }
}
