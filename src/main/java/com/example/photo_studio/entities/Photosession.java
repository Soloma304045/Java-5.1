package com.example.photo_studio.entities;

import java.time.LocalDateTime;

public class Photosession {
    private int id = 0;
    public Client client;
    public Photographer photographer;
    public LocalDateTime date;
    public String location;
    public double price;

    public Photosession(Client client, Photographer photographer, LocalDateTime date, String location, double price) {
        this.client = client;
        this.photographer = photographer;
        this.date = date;
        this.location = location;
        this.price = price;
    }
}