package com.example.luxevista;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BookedRoomsActivity extends AppCompatActivity {

    TextView bookingDetails;
    DatabaseHelper db;
    int userId = 1; // Replace with actual session user ID if implemented

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booked_rooms);

        bookingDetails = findViewById(R.id.bookingDetails);
        db = new DatabaseHelper(this);

        StringBuilder builder = new StringBuilder();
        Cursor cursor = db.getBookingsForUser(userId);

        if (cursor.getCount() == 0) {
            builder.append("No bookings found.");
        } else {
            while (cursor.moveToNext()) {
                int bookingId = cursor.getInt(0);
                int roomId = cursor.getInt(2);
                String checkin = cursor.getString(3);
                String checkout = cursor.getString(4);

                Cursor roomCursor = db.getRoomById(roomId);
                String roomName = "";
                if (roomCursor.moveToFirst()) {
                    roomName = roomCursor.getString(1); // room type
                }

                builder.append("Booking ID: ").append(bookingId).append("\n")
                        .append("Room: ").append(roomName).append("\n")
                        .append("Check-in: ").append(checkin).append("\n")
                        .append("Check-out: ").append(checkout).append("\n\n");
            }
        }

        bookingDetails.setText(builder.toString());
    }
}
