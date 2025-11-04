package com.example.luxevista;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SpaBookingActivity extends AppCompatActivity {

    EditText spaDateInput, spaTimeInput;
    Button spaBookButton;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Check if user is logged in via SharedPreferences
        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        int userId = prefs.getInt("user_id", -1);

        if (userId == -1) {
            Toast.makeText(this, "Please login first", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;  // Prevent further execution
        }

        setContentView(R.layout.activity_spa_booking);

        spaDateInput = findViewById(R.id.spaDateInput);
        spaTimeInput = findViewById(R.id.spaTimeInput);
        spaBookButton = findViewById(R.id.spaBookButton);

        db = new DatabaseHelper(this);

        spaBookButton.setOnClickListener(v -> {
            String date = spaDateInput.getText().toString().trim();
            String time = spaTimeInput.getText().toString().trim();

            if (date.isEmpty() || time.isEmpty()) {
                Toast.makeText(this, "Please enter both date and time", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean success = db.insertService(userId, "Spa", date, time);
            if (success) {
                Toast.makeText(this, "Spa Appointment Booked", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Failed to book spa", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
