package com.example.luxevista;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    Button btnRooms, btnServices, btnSpa, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        int userId = prefs.getInt("user_id", -1);

        if (userId == -1) {
            // Not logged in, redirect to login
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_home);

        btnRooms = findViewById(R.id.btnRooms);
        btnServices = findViewById(R.id.btnServices);
        btnSpa = findViewById(R.id.btnSpa);
        btnLogout = findViewById(R.id.btnLogout);

        btnRooms.setOnClickListener(v -> startActivity(new Intent(this, RoomListActivity.class)));
        btnServices.setOnClickListener(v -> startActivity(new Intent(this, ServiceBookingActivity.class)));
        btnSpa.setOnClickListener(v -> startActivity(new Intent(this, SpaBookingActivity.class)));

        btnLogout.setOnClickListener(v -> {
            // Clear user session on logout
            prefs.edit().clear().apply();

            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
