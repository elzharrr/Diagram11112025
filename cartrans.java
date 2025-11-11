package Bu_Pasha;

public class cartrans extends TRANSPORTASI {
    protected int maxfuel;
    protected int Capacity;

    public cartrans() {
        super("Mazda R8", "220 km/h");
        maxfuel = 90;
        Capacity = 2;
    }
    public cartrans(String vn, String ms, int mf, int c) {
        super(vn, ms);
        maxfuel = mf;
        Capacity = c;
    }
    public void display() {
        System.out.println("Vehicle Name: " + vehiclename);
        System.out.println("Max Speed: " + MaxSpeed);
        System.out.println("Max Fuel: " + maxfuel);
        System.out.println("Capacity: " + Capacity);
    }
}