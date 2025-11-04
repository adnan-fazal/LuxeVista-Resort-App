package com.example.luxevista;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "LuxeVista.db";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, email TEXT UNIQUE, password TEXT)");
        db.execSQL("CREATE TABLE rooms(id INTEGER PRIMARY KEY AUTOINCREMENT, type TEXT, description TEXT, price REAL, image TEXT)");
        db.execSQL("CREATE TABLE bookings(id INTEGER PRIMARY KEY AUTOINCREMENT, user_id INTEGER, room_id INTEGER, checkin TEXT, checkout TEXT)");
        db.execSQL("CREATE TABLE services(id INTEGER PRIMARY KEY AUTOINCREMENT, user_id INTEGER, service_type TEXT, date TEXT, time TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS rooms");
        db.execSQL("DROP TABLE IF EXISTS bookings");
        db.execSQL("DROP TABLE IF EXISTS services");
        onCreate(db);
    }

    public boolean insertUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("email", email);
        values.put("password", password);
        long result = db.insert("users", null, values);
        return result != -1;
    }

    public Cursor validateLogin(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM users WHERE email = ? AND password = ?", new String[]{email, password});
    }

    public boolean insertBooking(int userId, int roomId, String checkin, String checkout) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("room_id", roomId);
        values.put("checkin", checkin);
        values.put("checkout", checkout);
        long result = db.insert("bookings", null, values);
        return result != -1;
    }

    public boolean insertService(int userId, String type, String date, String time) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("service_type", type);
        values.put("date", date);
        values.put("time", time);
        long result = db.insert("services", null, values);
        return result != -1;
    }

    public Cursor getAllRooms() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM rooms", null);
    }

    public void insertSampleRooms() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("INSERT INTO rooms (type, description, price, image) VALUES ('Ocean View Suite', 'Spacious room with ocean view.', 450.00, 'room1')");
        db.execSQL("INSERT INTO rooms (type, description, price, image) VALUES ('Deluxe Room', 'Cozy room with king bed.', 300.00, 'room2')");
        db.execSQL("INSERT INTO rooms (type, description, price, image) VALUES ('Beachfront Cabana', 'Luxury cabana near beach.', 600.00, 'room3')");
    }

    public boolean deleteBooking(int bookingId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete("bookings", "id=?", new String[]{String.valueOf(bookingId)});
        return result > 0;
    }

    // 🔽 Newly added for showing bookings
    public Cursor getBookingsForUser(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM bookings WHERE user_id = ?", new String[]{String.valueOf(userId)});
    }

    public Cursor getRoomById(int roomId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM rooms WHERE id = ?", new String[]{String.valueOf(roomId)});
    }
}
