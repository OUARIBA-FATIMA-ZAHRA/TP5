package com.example;

import com.example.model.Salle;
import com.example.repository.*;
import com.example.service.*;

import javax.persistence.*;

public class App {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("gestion-reservations");

        EntityManager em = emf.createEntityManager();

        SalleRepository repo = new SalleRepositoryImpl(em);
        SalleService service = new SalleServiceImpl(em, repo);

        Salle s1 = new Salle("Salle A101", 30);
        s1.setBatiment("Bâtiment A");

        service.saveRoom(s1);

        System.out.println("Liste des salles :");
        service.getAllRooms()
                .forEach(s ->
                        System.out.println(
                                s.getNom() + " - "
                                        + s.getCapacite()
                        ));

        em.close();
        emf.close();
    }
}