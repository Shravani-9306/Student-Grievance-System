package com.example.studentgrievancesystem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class FeedbackAdapter extends RecyclerView.Adapter<FeedbackAdapter.FeedbackViewHolder> {

    Context context;
    ArrayList<FeedbackModel> list;

    public FeedbackAdapter(Context context, ArrayList<FeedbackModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public FeedbackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_feedback, parent, false);
        return new FeedbackViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeedbackViewHolder holder, int position) {
        FeedbackModel model = list.get(position);

        holder.txtName.setText("Name: " + model.getName());
        holder.txtEmail.setText("Email: " + model.getEmail());
        holder.txtFeedback.setText("Feedback: " + model.getFeedback());
        holder.txtEmoji.setText("Emoji: " + model.getEmojiRating());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class FeedbackViewHolder extends RecyclerView.ViewHolder {

        TextView txtName, txtEmail, txtFeedback, txtEmoji;

        public FeedbackViewHolder(@NonNull View itemView) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtName);
            txtEmail = itemView.findViewById(R.id.txtEmail);
            txtFeedback = itemView.findViewById(R.id.txtFeedback);
            txtEmoji = itemView.findViewById(R.id.txtEmoji);
        }
    }
}
