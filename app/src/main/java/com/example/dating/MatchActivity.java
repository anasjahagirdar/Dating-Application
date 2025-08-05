package com.example.dating;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MatchActivity extends AppCompatActivity {

    private ImageView backButton;
    private TextView backTextView;
    private ImageView userImageView;
    private ImageView matchedUserImageView;
    private Button sendMessageButton;
    private Button sendGiftsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_match);

        backButton = findViewById(R.id.backButton);
        backTextView = findViewById(R.id.backTextView);
        userImageView = findViewById(R.id.userImageView);
        matchedUserImageView = findViewById(R.id.matchedUserImageView);
        sendMessageButton = findViewById(R.id.sendMessageButton);
        sendGiftsButton = findViewById(R.id.sendGiftsButton);

        // Set image1 on both ImageViews
        userImageView.setImageResource(R.drawable.image1);
        matchedUserImageView.setImageResource(R.drawable.image2);

        // Add click listeners or other functionality as needed
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Go back to the previous activity
            }
        });

        backTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Go back to the previous activity
            }
        });

        sendMessageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Implement send message functionality
            }
        });

        sendGiftsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open PremiumActivity when "Send Gifts" is clicked
                Intent intent = new Intent(MatchActivity.this, PremiumActivity.class);
                startActivity(intent);
            }
        });
    }
}