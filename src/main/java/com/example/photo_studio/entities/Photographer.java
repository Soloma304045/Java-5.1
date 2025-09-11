package com.example.photo_studio.entities;

public class Photographer {
    private int id = 0;
    public String name;
    public String phone;
    public String email;
    public int expirience;

    public Photographer(String name, int expirience) {
        this.name = name;
        this.expirience = expirience;
    }

    public int getExperience() {
        return expirience;
    }

    public void SetPhone(String phone) {
        this.phone = phone;
    }

    public void SetEmail(String email) {
        this.email = email;
    }
}