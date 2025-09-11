package com.example.photo_studio.entities;

public class Photographer {
    private int id = 0;
    public String name;
    public String phone;
    public String email;
    public int expirience;

    public Photographer(String name, String phone, String email, int expirience) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.expirience = expirience;
    }

    public int getExperience() {
        return expirience;
    }
}