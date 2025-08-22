package traffic;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Analytics {
    public static void runReports() {
        try {
            if (DatabaseManager.getConnection() == null) {
                System.err.println("⚠️ Cannot run reports — no DB connection.");
                return;
            }

            Statement stmt = DatabaseManager.getConnection().createStatement();

            System.out.println("\n📊 Analytics Reports:");

            // 1. Max vehicles
            ResultSet rs1 = stmt.executeQuery(
                "SELECT signal_name, SUM(vehicle_count) AS total " +
                "FROM traffic_log GROUP BY signal_name ORDER BY total DESC LIMIT 1"
            );
            if (rs1.next()) {
                System.out.println("🚦 Signal with max vehicles: " +
                        rs1.getString("signal_name") + " (" + rs1.getInt("total") + ")");
            }

            // 2. Emergencies
            ResultSet rs2 = stmt.executeQuery("SELECT COUNT(*) AS cnt FROM traffic_log WHERE emergency = TRUE");
            if (rs2.next()) {
                System.out.println("🚨 Total emergencies logged: " + rs2.getInt("cnt"));
            }

            // 3. Avg green time
            ResultSet rs3 = stmt.executeQuery("SELECT signal_name, AVG(green_time) AS avg_time FROM traffic_log GROUP BY signal_name");
            System.out.println("⏱ Average green time per signal:");
            while (rs3.next()) {
                System.out.println("   " + rs3.getString("signal_name") + ": " + rs3.getDouble("avg_time"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
