package com.example.photo_studio.entities;

public class Client {
    private int id = 0;
    public String name;
    public String phone;
    public String email;

    public Client(String name) {
        this.name = name;
    }

    public void SetPhone(String phone) {
        this.phone = phone;
    }

    public void SetEmail(String email) {
        this.enail = email;
    }
}