package com.example.photo_studio.entities;

public class Client {
    private int id = 0;
    public String name;
    public String phone;
    public String email;

    public Client(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
}