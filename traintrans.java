package Bu_Pasha;

public class traintrans extends TRANSPORTASI {
    private int passangercapacity;
    private int carriageamount;

    public traintrans() {
        super("Sritanjung", "210 km/h");
        passangercapacity = 100;
        carriageamount = 4;
    }

    public traintrans(String vn, String ms, int pc, int ca) {
        super(vn, ms);
        passangercapacity = pc;
        carriageamount = ca;
    }
 
    public void display() {
        System.out.println("Vehicle Name: " + vehiclename);
        System.out.println("Max Speed: " + MaxSpeed);
        System.out.println("Passenger Capacity: " + passangercapacity);
        System.out.println("Carriage Amount: " + carriageamount);
    }
}
