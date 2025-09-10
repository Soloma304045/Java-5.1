package com.example.photo_studio.entities;

public class Photographer {
    private int id;
    public String name;
    public String phone;
    public String email;

    public Photographer(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
}