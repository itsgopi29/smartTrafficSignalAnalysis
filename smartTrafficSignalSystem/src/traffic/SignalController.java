package traffic;

public class SignalController {
    private TrafficSignal[] signals;

    public SignalController(TrafficSignal[] signals) {
        this.signals = signals;
    }

    public void startSimulation(int cycles) {
        for (int i = 0; i < cycles; i++) {
            System.out.println("\n=== Starting cycle " + (i + 1) + " ===");
            for (TrafficSignal current : signals) {

                // 🚨 Emergency Handling
                boolean emergency = Math.random() < 0.2; // 20% chance
                int greenTime = emergency ? 60 : 30;     // more time if emergency
                int vehicleCount = (int) (Math.random() * 50);

                // Print to console
                System.out.println("Signal: " + current.getName() +
                        " | Vehicles: " + vehicleCount +
                        " | GreenTime: " + greenTime +
                        " | Emergency: " + emergency);

                // Log into database
                DatabaseManager.log(
                    current.getName(),
                    vehicleCount,
                    greenTime,
                    emergency
                );

                // Simulate wait
                try {
                    Thread.sleep(1000); // 1 sec = 1 cycle step
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
