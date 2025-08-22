package traffic;

import java.util.Random;

public class VehicleGenerator {
    private static Random random = new Random();

    // generate random vehicle count (0–50 cars)
    public static int generateVehicleCount() {
        return random.nextInt(51);
    }

    // randomly decide if an emergency vehicle arrives (10% chance)
    public static boolean isEmergencyVehicle() {
        return random.nextInt(10) == 0; // true if 0 comes out
    }
}
