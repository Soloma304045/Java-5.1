package com.example.photo_studio.entities;

import java.time.LocalDateTime;

public class Photosession {
    public int id = 0;
    public Client client;
    public Photographer photographer;
    public LocalDateTime date;
    public String location;
    public String name;
    public double price;

    public Photosession(Client client, Photographer photographer, String name) {
        this.client = client;
        this.photographer = photographer;
        this.name = name;
    }

    public void SetDate(LocalDateTime date) {
        this.date = date;
    }

    public void SetLocation(String location) {
        this.location = location;
    }

    public void SetPrice(double price) {
        this.price = price;
    }
}