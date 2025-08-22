package traffic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {
    private static Connection con;

    public static void connect() {
        try {
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/traffic_system",
                "root",   // change if needed
                "yourpassword"    // your password
            );
            System.out.println("✅ Database connected.");
        } catch (SQLException e) {
            System.err.println("❌ Failed to connect to database: " + e.getMessage());
            con = null;
        }
    }

    public static Connection getConnection() {
        return con;
    }

    public static void log(String signal, int vehicleCount, int greenTime, boolean emergency) {
        try {
            if (con == null) {
                System.err.println("⚠️ Cannot log — no DB connection.");
                return;
            }

            String query = "INSERT INTO traffic_log (signal_name, vehicle_count, green_time, emergency) " +
                           "VALUES ('" + signal + "', " + vehicleCount + ", " + greenTime + ", " + emergency + ")";

            con.createStatement().executeUpdate(query);
            System.out.println("📥 Logged: " + signal + " | Vehicles=" + vehicleCount + " | Green=" + greenTime + " | Emergency=" + emergency);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void close() {
        try {
            if (con != null) {
                con.close();
                System.out.println("🔒 Database closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
