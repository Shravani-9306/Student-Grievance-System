package com.example.studentgrievancesystem;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GrievanceAdapter extends RecyclerView.Adapter<GrievanceAdapter.GrievanceViewHolder> {

    private Context context;
    private List<String> grievanceList;


    public GrievanceAdapter(Context context, List<String> grievanceList) {
        this.context = context;
        this.grievanceList = grievanceList;
    }

    @NonNull
    @Override
    public GrievanceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_grievance, parent, false);
        return new GrievanceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GrievanceViewHolder holder, int position) {
        String grievance = grievanceList.get(position);
        holder.tvGrievance.setText(grievance);


        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, GrievanceHistory.class);
            intent.putExtra("grievanceType", grievance);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return grievanceList.size();
    }


    public static class GrievanceViewHolder extends RecyclerView.ViewHolder {

        TextView tvGrievance;

        public GrievanceViewHolder(@NonNull View itemView) {
            super(itemView);
            tvGrievance = itemView.findViewById(R.id.tvGrievance);
        }
    }
}
