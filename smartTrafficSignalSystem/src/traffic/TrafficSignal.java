package traffic;

public class TrafficSignal {
    private String name;
    private String state;

    public TrafficSignal(String name) {
        this.name = name;
        this.state = "RED";
    }

    public String getName() {
        return name;
    }

    public void setState(String state) {
        this.state = state;
        System.out.println("🚦 " + name + " is " + state);
    }
}
