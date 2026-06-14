package com.example.dronemanagement.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DroneDTO {

    private Long id;
    private String model;
    private String manufacturer;
    private Double maxAltitude;
    private Double maxSpeed;
    private Integer batteryCapacity;
    private Double weight;
    private String cameraResolution;
    private Double range;
    private String status;
}
