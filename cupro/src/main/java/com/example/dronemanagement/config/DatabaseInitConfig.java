package com.example.dronemanagement.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

@Configuration
public class DatabaseInitConfig {

    @Autowired
    private DataSource dataSource;

    @Bean
    public CommandLineRunner initDatabase() {
        return args -> {
            try (Connection conn = dataSource.getConnection();
                 Statement stmt = conn.createStatement()) {
                String sql = "CREATE TABLE IF NOT EXISTS drone (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "model VARCHAR(100) NOT NULL," +
                        "manufacturer VARCHAR(100)," +
                        "max_altitude DOUBLE," +
                        "max_speed DOUBLE," +
                        "battery_capacity INTEGER," +
                        "weight DOUBLE," +
                        "camera_resolution VARCHAR(50)," +
                        "range DOUBLE," +
                        "status VARCHAR(20) DEFAULT 'ACTIVE'," +
                        "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                        "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                        ")";
                stmt.execute(sql);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        };
    }
}
