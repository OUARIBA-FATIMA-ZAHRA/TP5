package com.example.service;

import com.example.model.Salle;
import java.util.List;

public interface SalleService {

    void saveRoom(Salle salle);
    List<Salle> getAllRooms();
}
