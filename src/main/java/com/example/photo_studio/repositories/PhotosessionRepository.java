package com.example.photo_studio.repositories;

import com.example.photo_studio.entities.*;
import java.util.ArrayList;
import java.util.List;

public class PhotosessionRepository implements Repository<Photosession> {
    private List<Photosession> photosessions = new ArrayList<>();
    private int nextId = 1;

    public void Add(Photosession photosession) {
        photosession.id = nextId++;
        photosessions.add(photosession);
    }

    public Photosession Get(int id) {
        return photosessions.stream()
                            .filter(p -> p.id == id)
                            .findFirst()
                            .orElse(null);
    }

    public List<Photosession> GetAll() {
        return photosessions;
    }
}