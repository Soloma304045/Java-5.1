package com.example.photo_studio.services;

import com.example.photo_studio.repositories.*;
import com.example.photo_studio.entities.*;
import static java.util.Comparator.comparingInt;
import java.util.List;

public class RepositoryManager {
    
    public static List<Photosession> 
            FindSessionsByClient(Repository<Photosession> photosessionRep, 
            int clientId) {
        return photosessionRep.GetAll().stream()
                .filter(p -> p.client.id == clientId)
                .toList();
    }

    public static List<Photographer> 
            SortPhotographers(Repository<Photographer> photographerRep) {
        return photographerRep.GetAll().stream()
                .sorted(comparingInt(Photographer::getExperience))
                .toList();
    }
}