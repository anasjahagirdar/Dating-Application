package com.example.dating;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class activity_complete_profile extends AppCompatActivity {

    private ImageView imageView;
    private ActivityResultLauncher<Intent> imagePickerLauncher;
    private Button completeProfileButton;
    private LinearLayout interestsLayout; // Added LinearLayout for interests
    private List<Button> interestButtons = new ArrayList<>();
    private List<String> selectedInterests = new ArrayList<>();
    private int selectedColor;
    private int unselectedColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complete_profile);

        imageView = findViewById(R.id.imageView);
        completeProfileButton = findViewById(R.id.buttonContinue);
        interestsLayout = findViewById(R.id.linearLayoutInterests); // Initialize LinearLayout

        // Initialize interest buttons
        interestButtons.add(findViewById(R.id.buttonTravel));
        interestButtons.add(findViewById(R.id.buttonMusic));
        interestButtons.add(findViewById(R.id.buttonSports));

        selectedColor = ContextCompat.getColor(this, R.color.selected_interest_color);
        unselectedColor = ContextCompat.getColor(this, R.color.unselected_interest_color);

        // Set up click listeners for interest buttons
        for (Button button : interestButtons) {
            button.setOnClickListener(v -> toggleInterest(button));
        }

        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri imageUri = result.getData().getData();
                        try {
                            InputStream inputStream = getContentResolver().openInputStream(imageUri);
                            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                            Bitmap circularBitmap = CircleTransform.transform(bitmap);
                            imageView.setImageBitmap(circularBitmap);
                        } catch (FileNotFoundException e) {
                            e.printStackTrace();
                            Toast.makeText(this, "Error loading image", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );

        imageView.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK);
            intent.setType("image/*");
            imagePickerLauncher.launch(intent);
        });

        completeProfileButton.setOnClickListener(v -> {
            Intent intent = new Intent(activity_complete_profile.this, profile_card.class);
            startActivity(intent);
        });

        // Add More button click listener
        Button addMoreButton = findViewById(R.id.buttonAddMore);
        addMoreButton.setOnClickListener(v -> showAddInterestDialog());
    }

    private void toggleInterest(Button button) {
        String interest = button.getText().toString();
        if (selectedInterests.contains(interest)) {
            selectedInterests.remove(interest);
            button.setSelected(false);
            button.setBackgroundResource(R.drawable.interest_button_background);
            button.setTextColor(ContextCompat.getColor(this, android.R.color.black));
        } else {
            selectedInterests.add(interest);
            button.setSelected(true);
            button.setBackgroundColor(selectedColor);
            button.setTextColor(ContextCompat.getColor(this, android.R.color.white));
        }
    }

    private void showAddInterestDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_interest, null);
        builder.setView(dialogView);

        final EditText interestEditText = dialogView.findViewById(R.id.interestEditText);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String newInterest = interestEditText.getText().toString().trim();
            if (!newInterest.isEmpty()) {
                addInterestButton(newInterest);
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void addInterestButton(String interest) {
        Button newButton = new Button(this);
        newButton.setText(interest);
        newButton.setAllCaps(false);
        newButton.setBackgroundResource(R.drawable.interest_button_background);
        newButton.setTextColor(ContextCompat.getColor(this, android.R.color.black));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 8, 8, 0); // Add margins for spacing
        newButton.setLayoutParams(params);

        newButton.setOnClickListener(v -> toggleInterest(newButton));
        interestsLayout.addView(newButton);
        interestButtons.add(newButton);
    }
}