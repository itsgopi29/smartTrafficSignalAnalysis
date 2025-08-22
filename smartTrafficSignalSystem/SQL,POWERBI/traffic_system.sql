CREATE DATABASE traffic_system;

USE traffic_system;

CREATE TABLE traffic_log (
    id INT AUTO_INCREMENT PRIMARY KEY,
    signal_name VARCHAR(20),
    vehicle_count INT,
    green_time INT,
    emergency BOOLEAN,
    log_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
-- 1️⃣ Which signal handled the maximum vehicles (top 1)
SELECT signal_name, SUM(vehicle_count) AS total_vehicles
FROM traffic_log
GROUP BY signal_name
ORDER BY total_vehicles DESC
LIMIT 1;

-- 2️⃣ Total vehicles passed through the system
SELECT SUM(vehicle_count) AS total_system_vehicles
FROM traffic_log;

-- 3️⃣ How many emergencies logged & their percentage
SELECT 
    COUNT(*) AS emergency_cases,
    ROUND(100.0 * COUNT(*) / (SELECT COUNT(*) FROM traffic_log), 2) AS emergency_percentage
FROM traffic_log
WHERE emergency = TRUE;

-- 4️⃣ Average green time per signal
SELECT signal_name, ROUND(AVG(green_time), 2) AS avg_green_time
FROM traffic_log 
GROUP BY signal_name;

-- 5️⃣ Peak traffic hour (based on logs)
SELECT HOUR(log_time) AS hour, SUM(vehicle_count) AS total_vehicles
FROM traffic_log
GROUP BY HOUR(log_time)
ORDER BY total_vehicles DESC
LIMIT 1;

-- 6️⃣ Emergency distribution per signal
SELECT signal_name, COUNT(*) AS emergencies
FROM traffic_log
WHERE emergency = TRUE
GROUP BY signal_name
ORDER BY emergencies DESC;

select * from traffic_log