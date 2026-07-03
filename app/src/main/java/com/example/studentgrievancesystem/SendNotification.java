package com.example.studentgrievancesystem;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;


public class SendNotification extends AppCompatActivity {

    private EditText notificationMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_notification);

        notificationMessage = findViewById(R.id.notification_message);


        Button sendNotificationBtn = findViewById(R.id.send_notification_btn);
        sendNotificationBtn.setOnClickListener(v -> {
            String message = notificationMessage.getText().toString();
            if (!message.isEmpty()) {

                Toast.makeText(this, "Notification Sent!", Toast.LENGTH_SHORT).show();
                notificationMessage.setText("");
            } else {
                Toast.makeText(this, "Please enter a message", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
