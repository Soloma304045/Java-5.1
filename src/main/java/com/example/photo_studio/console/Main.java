package com.example.photo_studio.console;

import com.example.photo_studio.entities.*;
import com.example.photo_studio.repositories.*;
import static com.example.photo_studio.services.RepositoryManager.*;
import java.util.List;

public class main {
    public static void main(String[] args) {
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
        Photographer p3 = new Photographer("Ketrin", 4);
        photographerRep.Add(p1);
        photographerRep.Add(p2);
        photographerRep.Add(p3);

        Photosession s1 = new Photosession(c1, p1, "Cosplay");
        Photosession s2 = new Photosession(c2, p1, "Special photosession");
        Photosession s3 = new Photosession(c3, p2, "Festival");
        Photosession s4 = new Photosession(c4, p2, "Nature");
        Photosession s5 = new Photosession(c2, p3, "Camping");
        photosessionRep.Add(s1);
        photosessionRep.Add(s2);
        photosessionRep.Add(s3);
        photosessionRep.Add(s4);
        photosessionRep.Add(s5);

        List<Photosession> sessionsByTomas = FindSessionsByClient(photosessionRep, 2);
        System.out.println("Photosessions by Tomas");
        sessionsByTomas.forEach(s -> System.out.println(" - " + s.name));

        List<Photographer> sortedPhotographers = SortPhotographers(photographerRep);
        System.out.println("\nSorted Photographers");
        sortedPhotographers.forEach(p -> System.out.println(" - " + p.name + ", " + p.getExperience()));
    }
}