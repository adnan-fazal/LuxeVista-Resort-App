package com.example.luxevista;

public class Room {
    int id;
    String type, description, image;
    double price;

    public Room(int id, String type, String description, double price, String image) {
        this.id = id;
        this.type = type;
        this.description = description;
        this.price = price;
        this.image = image;
    }
}
