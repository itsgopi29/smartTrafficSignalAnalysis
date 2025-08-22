🚦 Smart Traffic Data Analysis System
📌 Overview

This project demonstrates an end-to-end data analytics pipeline combining Java, MySQL, and Power BI to analyze and visualize traffic patterns.
The system logs traffic data such as vehicle counts, signal timings, and emergency cases, stores it in a MySQL database, and visualizes insights dynamically in Power BI.

🛠️ Tech Stack

Java → Data generation & simulation (traffic logs)

MySQL → Database design & storage

SQL → Querying & extracting insights

Power BI → Visualization & dynamic dashboard

🗂️ Database Schema

Database: traffic_system
Table: traffic_log

Column	Type	Description
id	INT (PK)	Unique log ID
signal_name	VARCHAR(20)	Traffic signal name
vehicle_count	INT	Number of vehicles passed
green_time	INT	Duration of green light (seconds)
emergency	BOOLEAN	Emergency case (TRUE/FALSE)
log_time	TIMESTAMP	Log timestamp
📊 SQL Queries Implemented

🚥 Top Signal by Vehicle Count

🚗 Total Vehicles Passed

🚑 Number & Percentage of Emergencies

⏱️ Average Green Time per Signal

⌚ Peak Traffic Hour

📈 Emergency Distribution per Signal

📌 Power BI Dashboard Features

Dynamic connection to MySQL (auto-refresh on new data)

KPI cards (Total Vehicles, Emergencies, Avg. Green Time)

Charts for:

Signal-wise vehicle traffic

Peak traffic hours

Emergency distribution

Real-time monitoring capability

🚀 Steps to Run the Project

Java Data Generation

Run the Java program to insert sample traffic records into MySQL.

MySQL Setup

Create database and table using traffic_system.sql.

Run SQL queries for insights.

Power BI Connection

Connect Power BI → Get Data → MySQL.

Load data & design dashboard.

Enable Scheduled Refresh for dynamic updates.

🌍 Real-Time Use Cases

Smart City Traffic Management – optimize signal timings based on vehicle load.

Emergency Response – prioritize green signals for ambulances/fire trucks.

Urban Planning – identify peak hours & busiest signals for road expansion planning.

📷 Sample Dashboard

1. <img width="1289" height="743" alt="image" src="https://github.com/user-attachments/assets/d67b8b89-6bda-4f9f-9302-85dc6a176903" />

2. <img width="1286" height="723" alt="Screenshot 2025-08-22 110815" src="https://github.com/user-attachments/assets/9a20519e-29e4-4961-9670-4d4aa8fbe8a6" />

📌 Author

👤 Your Name : Gopiraj M
📧 Your Email : gopiraj418@gmail.com 
