package Bu_Pasha;

public class TRANSPORTASItest {
    public static void main(String[] args) {
        System.out.println("=== TRANSPORTASI ===");
        TRANSPORTASI vehicle1 = new TRANSPORTASI("Civic Ferio", "180 km/h");
        vehicle1.display();
        System.out.println("=========================");
        motorcycle1 bike1 = new motorcycle1("Astrea Grand", "120 km/h", 1000, 50.0);
        bike1.display();
        System.out.println("=========================");
        cartrans car1 = new cartrans("Mazda R8", "220 km/h", 90, 2);
        car1.display();
        System.out.println("=========================");
        supercartrans supercar1 = new supercartrans("Lamborghini Aventador", "350 km/h", 120, 2, 6500, 2);
        supercar1.display();
        System.out.println("=========================");
        traintrans train1 = new traintrans("Sritanjung Train", "210 km/h", 100, 4);
        train1.display();
        System.out.println("=========================");
    }
}