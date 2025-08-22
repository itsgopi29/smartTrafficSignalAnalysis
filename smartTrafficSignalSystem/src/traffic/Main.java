package traffic;

public class Main {
    public static void main(String[] args) {
        // connect to DB
        DatabaseManager.connect();

        // create signals
        TrafficSignal north = new TrafficSignal("North");
        TrafficSignal south = new TrafficSignal("South");
        TrafficSignal east = new TrafficSignal("East");
        TrafficSignal west = new TrafficSignal("West");

        TrafficSignal[] signals = { north, south, east, west };
        SignalController controller = new SignalController(signals);

        // run simulation
        controller.startSimulation(3);

        // run reports
        Analytics.runReports();

        // close DB
        DatabaseManager.close();
    }
}
