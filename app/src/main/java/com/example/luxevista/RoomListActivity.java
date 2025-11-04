package com.example.luxevista;

import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RoomListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DatabaseHelper db;
    ArrayList<Room> roomList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_list);

        recyclerView = findViewById(R.id.recyclerViewRooms);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        db = new DatabaseHelper(this);

        // Insert sample rooms once (you can comment this out after first run)
        db.insertSampleRooms();

        roomList = new ArrayList<>();
        Cursor cursor = db.getAllRooms();
        while (cursor.moveToNext()) {
            Room room = new Room(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getDouble(3),
                    cursor.getString(4)
            );
            roomList.add(room);
        }

        RoomAdapter adapter = new RoomAdapter(this, roomList);
        recyclerView.setAdapter(adapter);
    }
}
