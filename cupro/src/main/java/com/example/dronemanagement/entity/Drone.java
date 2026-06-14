package com.example.dronemanagement.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Drone {

    private Long id;

    @NotBlank(message = "型号不能为空")
    private String model;

    private String manufacturer;

    @Positive(message = "最大高度必须为正数")
    private Double maxAltitude;

    @Positive(message = "最大速度必须为正数")
    private Double maxSpeed;

    @Positive(message = "电池容量必须为正数")
    private Integer batteryCapacity;

    @Positive(message = "重量必须为正数")
    private Double weight;

    private String cameraResolution;

    @Positive(message = "航程必须为正数")
    private Double range;

    @Builder.Default
    private String status = "ACTIVE";

    private Date createdAt;

    private Date updatedAt;
}
