package Bu_Pasha;

public class TRANSPORTASI {
    String vehiclename;
    String MaxSpeed;

    public TRANSPORTASI(String vn, String ms){
        this.vehiclename = vn;
        this.MaxSpeed = ms;
    }
    public void setMake(String vn){
        this.vehiclename = vn;
    }
    public void setmake (String ms){
        this.MaxSpeed = ms;
    }
    public void display(){
        System.out.println("Vehicle Name: " + vehiclename);
        System.out.println("Max Speed: " + MaxSpeed);
    }
}   
    