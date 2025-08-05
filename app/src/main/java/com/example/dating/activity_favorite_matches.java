package com.example.dating;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class activity_favorite_matches extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite_matches);

        LinearLayout match1Layout = findViewById(R.id.match1Layout);
        LinearLayout match2Layout = findViewById(R.id.match2Layout);

        match1Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity_favorite_matches.this, MatchActivity.class);
                startActivity(intent);
            }
        });

        match2Layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity_favorite_matches.this, MatchActivity.class);
                startActivity(intent);
            }
        });
        // Add similar click listeners for other matches.
    }
}