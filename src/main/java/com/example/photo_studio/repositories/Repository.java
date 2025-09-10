package com.example.photo_studio.repositories;

import java.util.List;

public interface Repository<T> {
    void Add(T item);
    T Get(int id);
    List<T> GetAll();
}