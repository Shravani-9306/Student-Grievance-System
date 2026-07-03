package com.example.studentgrievancesystem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class adGrievanceAdapter extends RecyclerView.Adapter<adGrievanceAdapter.GrievanceViewHolder> {

    private Context context;
    private List<adGrievance> grievanceList;

    public adGrievanceAdapter(Context context, List<adGrievance> grievanceList) {
        this.context = context;
        this.grievanceList = grievanceList;
    }

    @NonNull
    @Override
    public GrievanceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.grievance_item, parent, false);
        return new GrievanceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GrievanceViewHolder holder, int position) {
        adGrievance grievance = grievanceList.get(position);


        holder.grievanceTitle.setText(grievance.getCategory());
        holder.grievanceDescription.setText(grievance.getDescription());
    }

    @Override
    public int getItemCount() {
        return grievanceList.size();
    }

    public static class GrievanceViewHolder extends RecyclerView.ViewHolder {

        TextView grievanceTitle, grievanceDescription;

        public GrievanceViewHolder(@NonNull View itemView) {
            super(itemView);

            grievanceTitle = itemView.findViewById(R.id.grievanceTitle);
            grievanceDescription = itemView.findViewById(R.id.grievanceDescription);
        }
    }
}
