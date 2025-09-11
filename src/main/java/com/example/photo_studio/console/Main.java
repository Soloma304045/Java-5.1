package com.example.photo_studio.console;

import com.example.photo_studio.entities.*;
import com.example.photo_studio.repositories.*;
import static com.example.photo_studio.services.*;

public class Main {
    public static void main(string[] args) {
        Repository<Client> clientRep = new ClientRepository();
        Repository<Photographer> photographerRep = new PhotographerRepository();
        Repository<Photosession> photosessionRep = new PhotosessionRepository();

        Client c1 = new Client("Marta");
        Client c2 = new Client("Tomas");
        Client c3 = new Client("Jessy");
        Client c4 = new Client("Gill");
        clientRep.Add(c1);
        clientRep.Add(c2);
        clientRep.Add(c3);
        clientRep.Add(c4);

        Photographer p1 = new Photographer("Andrew", 7);
        Photographer p2 = new Photographer("Samantha", 12);
        photographerRep.Add(p1);
        photographerRep.Add(p2);

        Photosession s1 = new Photosession(c1, p1);
        Photosession s2 = new Photosession(c2, p1);
        Photosession s3 = new Photosession(c3, p2);
        Photosession s4 = new Photosession(c4, p2);
        photosessionRep.Add(s1);
        photosessionRep.Add(s2);
        photosessionRep.Add(s3);
        photosessionRep.Add(s4);

        List<Photosession> sessionsByTomas = FindSessionsByClient(photographerRep, 2);
        System.Out.println("Photosessions by Tomas");
        sessionsByTomas.forEach(s -> System.Out.println(" - " + s.id));

        List<Photographer> sortedPhotographers = SortPhotographers(photographerRep);
        System.Out.println("\nPhotosessions by Tomas");
        sortedPhotographers.forEach(p -> System.Out.println(" - " + p.name + ", " + p.getExperience));
    }
}