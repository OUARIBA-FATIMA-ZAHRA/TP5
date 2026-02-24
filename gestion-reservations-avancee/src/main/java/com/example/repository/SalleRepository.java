package com.example.repository;

import com.example.model.Salle;
import java.util.List;

public interface SalleRepository {

    void save(Salle salle);
    List<Salle> findAll();
}