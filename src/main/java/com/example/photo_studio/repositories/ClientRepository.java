package com.example.photo_studio.repositories;

import java.util.ArrayList;

import com.example.photo_studio.entities.*;
import java.util.ArrayList;
import java.util.List;

public class ClientRepository implements Repository<Client> {
    private List<Client> clients = new ArrayList<>();
    private int nextId = 1;

    public void Add(Client client) {
        client.id = nextId++;
        clients.add(client);
    }

    public Client Get(int id) {
        return clients.stream()
                      .filter(c -> c.id == id)
                      .findFirst()
                      .orElse(null);
    }

    public List<Client> GetAll() {
        return clients;
    }
}