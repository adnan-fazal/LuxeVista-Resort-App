package com.example.luxevista;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ServiceBookingActivity extends AppCompatActivity {

    Spinner serviceTypeSpinner;
    EditText dateInput, timeInput;
    Button bookServiceButton;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        int userId = prefs.getInt("user_id", -1);

        if (userId == -1) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_service_booking);

        serviceTypeSpinner = findViewById(R.id.spinnerServiceType);
        dateInput = findViewById(R.id.dateInput);
        timeInput = findViewById(R.id.timeInput);
        bookServiceButton = findViewById(R.id.bookServiceButton);
        db = new DatabaseHelper(this);

        String[] serviceOptions = {"Fine Dining", "Poolside Cabana", "Guided Beach Tour"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, serviceOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        serviceTypeSpinner.setAdapter(adapter);

        bookServiceButton.setOnClickListener(v -> {
            String type = serviceTypeSpinner.getSelectedItem().toString();
            String date = dateInput.getText().toString().trim();
            String time = timeInput.getText().toString().trim();

            boolean inserted = db.insertService(userId, type, date, time);
            if (inserted) {
                Toast.makeText(this, "Service Booked Successfully", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Booking Failed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
