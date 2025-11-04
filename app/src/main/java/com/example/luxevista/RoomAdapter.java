package com.example.luxevista;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    Context context;
    ArrayList<Room> rooms;
    DatabaseHelper db;
    int userId = 1; // Replace later with session-based user ID

    public RoomAdapter(Context context, ArrayList<Room> rooms) {
        this.context = context;
        this.rooms = rooms;
        this.db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new RoomViewHolder(LayoutInflater.from(context).inflate(R.layout.room_item, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        Room room = rooms.get(position);
        holder.title.setText(room.type);
        holder.desc.setText(room.description);
        holder.price.setText("LKR " + room.price);
        int imageId = context.getResources().getIdentifier(room.image, "drawable", context.getPackageName());
        holder.image.setImageResource(imageId);

        holder.btnBook.setOnClickListener(v -> {
            boolean success = db.insertBooking(userId, room.id, "2025-07-10", "2025-07-12");
            if (success) {
                Toast.makeText(context, "Room booked!", Toast.LENGTH_SHORT).show();
                context.startActivity(new Intent(context, BookedRoomsActivity.class));
            } else {
                Toast.makeText(context, "Booking failed!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return rooms.size();
    }

    public class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView title, desc, price;
        ImageView image;
        Button btnBook;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.roomTitle);
            desc = itemView.findViewById(R.id.roomDesc);
            price = itemView.findViewById(R.id.roomPrice);
            image = itemView.findViewById(R.id.roomImage);
            btnBook = itemView.findViewById(R.id.btnBookRoom);
        }
    }
}
