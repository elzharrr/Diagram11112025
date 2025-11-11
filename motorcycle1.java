package Bu_Pasha;

public class motorcycle1 extends TRANSPORTASI {
    private int engineCapacity;
    private Double Weight;

    public motorcycle1() {
        super("RX King", "180 km/h");
        engineCapacity = 220;
        Weight = 150.0;
    }
    public motorcycle1(String vn, String ms, int ec, double w) {
        super(vn, ms);
        engineCapacity = ec;
        Weight = w;
    }
    public void display() {
        System.out.println("Vehicle Name: " + vehiclename);
        System.out.println("Max Speed: " + MaxSpeed);
        System.out.println("Engine Capacity: " + engineCapacity);
        System.out.println("Fuel Type: " + Weight);
    }
}