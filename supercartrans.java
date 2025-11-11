package Bu_Pasha;

public class supercartrans extends cartrans {
    private int enginecapacity;
    private int dooramount;

    public supercartrans() {
        super("Lamborghini Aventador", "350 km/h", 120, 2);
        enginecapacity = 6500;
        dooramount = 2;
    }

    public supercartrans(String vn, String ms, int mf, int c, int ec, int da) {
        super(vn, ms, mf, c);
        enginecapacity = ec;
        dooramount = da;
    }

    public void display() {
        System.out.println("Vehicle Name: " + vehiclename);
        System.out.println("Max Speed: " + MaxSpeed);
        System.out.println("Max Fuel: " + maxfuel);
        System.out.println("Capacity: " + Capacity);
        System.out.println("Engine Capacity: " + enginecapacity);
        System.out.println("Door Amount: " + dooramount);
    }
}
