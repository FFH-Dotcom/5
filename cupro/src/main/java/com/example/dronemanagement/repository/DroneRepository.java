package com.example.dronemanagement.repository;

import com.example.dronemanagement.entity.Drone;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DroneRepository {

    List<Drone> findAll();

    Drone findById(Long id);

    List<Drone> findByModel(String model);

    int insert(Drone drone);

    int update(Drone drone);

    int deleteById(Long id);
}
