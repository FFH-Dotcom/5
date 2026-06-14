package com.example.dronemanagement;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.dronemanagement.repository")
public class DroneManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(DroneManagementApplication.class, args);
    }
}