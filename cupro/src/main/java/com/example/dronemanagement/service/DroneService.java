package com.example.dronemanagement.service;

import com.example.dronemanagement.entity.Drone;
import com.example.dronemanagement.entity.DroneDTO;

import java.util.List;

public interface DroneService {

    List<Drone> getAllDrones();

    Drone getDroneById(Long id);

    List<Drone> searchDronesByModel(String model);

    Drone createDrone(DroneDTO droneDTO);

    Drone updateDrone(Long id, DroneDTO droneDTO);

    void deleteDrone(Long id);

    Drone generateDroneWithAI();
}
