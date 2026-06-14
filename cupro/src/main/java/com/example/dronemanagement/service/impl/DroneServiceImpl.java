package com.example.dronemanagement.service.impl;

import com.example.dronemanagement.entity.Drone;
import com.example.dronemanagement.entity.DroneDTO;
import com.example.dronemanagement.repository.DroneRepository;
import com.example.dronemanagement.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Service
public class DroneServiceImpl implements DroneService {

    @Autowired
    private DroneRepository droneRepository;

    private static final List<String> MANUFACTURERS = Arrays.asList(
            "大疆创新", "Parrot", "Autel Robotics", "Yuneec", "Skydio",
            "DJI", "Hubsan", "Walkera", "Ehang", "PowerVision"
    );

    private static final List<String> MODELS = Arrays.asList(
            "Phantom 4 Pro", "Mavic Air 2", "Inspire 2", "Spark", "Mavic Mini",
            "Anafi", "Bebop 2", "Robomaster S1", "Typhoon H", "P4 Multispectral"
    );

    private static final List<String> CAMERA_RESOLUTIONS = Arrays.asList(
            "4K Ultra HD", "2.7K HD", "1080p Full HD", "5.2K", "8K"
    );

    private final Random random = new Random();

    @Override
    public List<Drone> getAllDrones() {
        return droneRepository.findAll();
    }

    @Override
    public Drone getDroneById(Long id) {
        return droneRepository.findById(id);
    }

    @Override
    public List<Drone> searchDronesByModel(String model) {
        return droneRepository.findByModel(model);
    }

    @Override
    public Drone createDrone(DroneDTO droneDTO) {
        Drone drone = convertToEntity(droneDTO);
        drone.setStatus("ACTIVE");
        droneRepository.insert(drone);
        return drone;
    }

    @Override
    public Drone updateDrone(Long id, DroneDTO droneDTO) {
        Drone existingDrone = droneRepository.findById(id);
        if (existingDrone == null) {
            throw new RuntimeException("无人机不存在，ID: " + id);
        }
        existingDrone.setModel(droneDTO.getModel());
        existingDrone.setManufacturer(droneDTO.getManufacturer());
        existingDrone.setMaxAltitude(droneDTO.getMaxAltitude());
        existingDrone.setMaxSpeed(droneDTO.getMaxSpeed());
        existingDrone.setBatteryCapacity(droneDTO.getBatteryCapacity());
        existingDrone.setWeight(droneDTO.getWeight());
        existingDrone.setCameraResolution(droneDTO.getCameraResolution());
        existingDrone.setRange(droneDTO.getRange());
        existingDrone.setStatus(droneDTO.getStatus());
        droneRepository.update(existingDrone);
        return existingDrone;
    }

    @Override
    public void deleteDrone(Long id) {
        Drone drone = droneRepository.findById(id);
        if (drone == null) {
            throw new RuntimeException("无人机不存在，ID: " + id);
        }
        droneRepository.deleteById(id);
    }

    @Override
    public Drone generateDroneWithAI() {
        Drone drone = Drone.builder()
                .model(MODELS.get(random.nextInt(MODELS.size())) + " " + (2020 + random.nextInt(6)))
                .manufacturer(MANUFACTURERS.get(random.nextInt(MANUFACTURERS.size())))
                .maxAltitude(100.0 + random.nextDouble() * 4900.0)
                .maxSpeed(30.0 + random.nextDouble() * 120.0)
                .batteryCapacity(15 + random.nextInt(45))
                .weight(0.3 + random.nextDouble() * 5.0)
                .cameraResolution(CAMERA_RESOLUTIONS.get(random.nextInt(CAMERA_RESOLUTIONS.size())))
                .range(1.0 + random.nextDouble() * 15.0)
                .status("ACTIVE")
                .build();
        droneRepository.insert(drone);
        return drone;
    }

    private Drone convertToEntity(DroneDTO dto) {
        return Drone.builder()
                .model(dto.getModel())
                .manufacturer(dto.getManufacturer())
                .maxAltitude(dto.getMaxAltitude())
                .maxSpeed(dto.getMaxSpeed())
                .batteryCapacity(dto.getBatteryCapacity())
                .weight(dto.getWeight())
                .cameraResolution(dto.getCameraResolution())
                .range(dto.getRange())
                .status(dto.getStatus())
                .build();
    }
}
