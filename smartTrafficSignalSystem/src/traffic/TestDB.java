package traffic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestDB {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/traffic_system";
        String user = "root";   // change if you created another user
        String pass = "yourpassword";   // change accordingly

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);

            // ✅ Insert sample data
            String insertQuery = "INSERT INTO traffic_log(signal_name, vehicle_count, green_time, emergency) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);
            ps.setString(1, "Signal-A");
            ps.setInt(2, 10);
            ps.setInt(3, 30);
            ps.setBoolean(4, false);
            ps.executeUpdate();
            System.out.println("🚗 Data inserted successfully!");

            // ✅ Retrieve data
            String selectQuery = "SELECT * FROM traffic_log";
            ResultSet rs = con.createStatement().executeQuery(selectQuery);

            System.out.println("\n📊 Traffic Log Data:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("signal_name") + " | " +
                    rs.getInt("vehicle_count") + " vehicles | " +
                    rs.getInt("green_time") + " sec green | " +
                    (rs.getBoolean("emergency") ? "🚨 Emergency" : "Normal") +
                    " | " + rs.getTimestamp("log_time")
                );
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
