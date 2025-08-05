package com.example.dating;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class profile_card extends AppCompatActivity {

    private ImageView profileImage1, profileImage2, profileImage3;
    private TextView nameAgeTextView, occupationDistanceTextView;
    private Button likeButton, rejectButton, starButton;
    private int currentImageIndex = 0;
    private int[] imageResources = {R.drawable.image1, R.drawable.image2, R.drawable.image3}; // Replace with your image resources
    private String[][] profileData = {
            {"Sarah, 28", "Software Engineer, 2 miles"},
            {"John, 32", "Doctor, 5 miles"},
            {"Emily, 25", "Artist, 1 mile"}
    };

    private ImageView chatIcon;
    private ImageView likesIcon;
    private ImageView profileIcon; // Added this line

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_card);

        profileImage1 = findViewById(R.id.profileImage1);
        profileImage2 = findViewById(R.id.profileImage2);
        profileImage3 = findViewById(R.id.profileImage3);
        nameAgeTextView = findViewById(R.id.nameAgeTextView);
        occupationDistanceTextView = findViewById(R.id.occupationDistanceTextView);
        likeButton = findViewById(R.id.likeButton);
        rejectButton = findViewById(R.id.rejectButton);
        starButton = findViewById(R.id.starButton);

        chatIcon = findViewById(R.id.chatIcon);
        likesIcon = findViewById(R.id.likesIcon);
        profileIcon = findViewById(R.id.profileIcon); // Added this line

        // Set initial image and text
        updateProfile(currentImageIndex);

        likeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(profile_card.this, "Liked!", Toast.LENGTH_SHORT).show();
                changeImage();
            }
        });

        rejectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(profile_card.this, "Rejected!", Toast.LENGTH_SHORT).show();
                changeImage();
            }
        });

        starButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(profile_card.this, "Starred!", Toast.LENGTH_SHORT).show();
                changeImage();
            }
        });

        chatIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent messagesIntent = new Intent(profile_card.this, MessagesActivity.class);
                startActivity(messagesIntent);
            }
        });

        likesIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent favoriteMatchesIntent = new Intent(profile_card.this, activity_favorite_matches.class);
                startActivity(favoriteMatchesIntent);
            }
        });

        // Added this block
        profileIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent completeProfileIntent = new Intent(profile_card.this, activity_complete_profile.class);
                startActivity(completeProfileIntent);
            }
        });
    }

    private void changeImage() {
        currentImageIndex = (currentImageIndex + 1) % imageResources.length;
        updateProfile(currentImageIndex);
    }

    private void updateProfile(int index) {
        // Hide all images
        profileImage1.setVisibility(View.GONE);
        profileImage2.setVisibility(View.GONE);
        profileImage3.setVisibility(View.GONE);

        // Show the correct image
        if (index == 0) {
            profileImage1.setVisibility(View.VISIBLE);
            profileImage1.setImageResource(imageResources[index]);
        } else if (index == 1) {
            profileImage2.setVisibility(View.VISIBLE);
            profileImage2.setImageResource(imageResources[index]);
        } else {
            profileImage3.setVisibility(View.VISIBLE);
            profileImage3.setImageResource(imageResources[index]);
        }

        // Update text
        nameAgeTextView.setText(profileData[index][0]);
        occupationDistanceTextView.setText(profileData[index][1]);
    }
}