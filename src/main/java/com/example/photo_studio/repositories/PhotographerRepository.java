package com.example.photo_studio.repositories;

import com.example.photo_studio.entities.*;
import java.util.ArrayList;
import java.util.List;

public class PhotographerRepository implements Repository<Photographer> {
    private List<Photographer> photographers = new ArrayList<>();
    private int nextId = 1;

    public void Add(Photographer photographer) {
        photographer.id = nextId++;
        photographers.add(photographer);
    }

    public Photographer Get(int id) {
        return photographers.stream()
                            .filter(p -> p.id == id)
                            .findFirst()
                            .orElse(null);
    }

    public List<Photographer> GetAll() {
        return photographers;
    }
}