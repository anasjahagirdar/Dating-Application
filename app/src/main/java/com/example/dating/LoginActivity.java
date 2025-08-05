package com.example.dating;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText editTextEmail;
    private EditText editTextPassword;
    private Button buttonLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get user input
                String email = editTextEmail.getText().toString();
                String password = editTextPassword.getText().toString();

                // Perform login logic here (e.g., validate credentials)
                // For demonstration, we'll just show a toast message
                Toast.makeText(LoginActivity.this, "Logging in with: " + email, Toast.LENGTH_SHORT).show();

                // Start the CompleteProfileActivity
                Intent intent = new Intent(LoginActivity.this, activity_complete_profile.class);
                startActivity(intent);
            }
        });
    }
}