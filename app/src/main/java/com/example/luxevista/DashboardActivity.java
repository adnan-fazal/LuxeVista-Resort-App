package com.example.luxevista;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    LinearLayout roomListLayout, serviceListLayout;
    DatabaseHelper db;
    int userId = 1; // Default user for demo

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        roomListLayout = findViewById(R.id.roomListLayout);
        serviceListLayout = findViewById(R.id.serviceListLayout);
        db = new DatabaseHelper(this);

        loadRoomBookings();
        loadServiceBookings();
    }

    private void loadRoomBookings() {
        Cursor cursor = db.getReadableDatabase().rawQuery("SELECT bookings.id, type, checkin, checkout FROM bookings INNER JOIN rooms ON bookings.room_id = rooms.id WHERE user_id=?", new String[]{String.valueOf(userId)});
        while (cursor.moveToNext()) {
            int bookingId = cursor.getInt(0);
            String roomType = cursor.getString(1);
            String checkin = cursor.getString(2);
            String checkout = cursor.getString(3);

            TextView bookingText = new TextView(this);
            bookingText.setText("Room: " + roomType + "\nCheck-in: " + checkin + "\nCheck-out: " + checkout);
            bookingText.setPadding(8, 8, 8, 8);

            Button deleteBtn = new Button(this);
            deleteBtn.setText("Delete");
            deleteBtn.setOnClickListener(v -> {
                db.deleteBooking(bookingId);
                recreate();
            });

            roomListLayout.addView(bookingText);
            roomListLayout.addView(deleteBtn);
        }
    }

    private void loadServiceBookings() {
        Cursor cursor = db.getReadableDatabase().rawQuery("SELECT service_type, date, time FROM services WHERE user_id=?", new String[]{String.valueOf(userId)});
        while (cursor.moveToNext()) {
            String service = cursor.getString(0);
            String date = cursor.getString(1);
            String time = cursor.getString(2);

            TextView serviceText = new TextView(this);
            serviceText.setText("Service: " + service + "\nDate: " + date + "\nTime: " + time);
            serviceText.setPadding(8, 8, 8, 24);
            serviceListLayout.addView(serviceText);
        }
    }
}
