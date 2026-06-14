CREATE TABLE IF NOT EXISTS drone (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    model VARCHAR(100) NOT NULL,
    manufacturer VARCHAR(100),
    max_altitude DOUBLE,
    max_speed DOUBLE,
    battery_capacity INTEGER,
    weight DOUBLE,
    camera_resolution VARCHAR(50),
    range DOUBLE,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
