package com.example.service;

import com.example.model.Salle;
import com.example.repository.SalleRepository;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.List;

public class SalleServiceImpl implements SalleService {

    private EntityManager em;
    private SalleRepository repository;

    public SalleServiceImpl(EntityManager em,
                            SalleRepository repository) {
        this.em = em;
        this.repository = repository;
    }

    @Override
    public void saveRoom(Salle salle) {

        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            repository.save(salle);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        }
    }

    @Override
    public List<Salle> getAllRooms() {
        return repository.findAll();
    }
}
