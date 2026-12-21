public class VehicleTest {
    
    public static void main(String[] args){

        Vehicle[] vehicles = {
            new Trotro("GR - 3468", 13, 4.50, "Amasaman"),
            new Taxi("GX - 1234", 40.00, true),
            new IntercityBus("GC - 5678", 40, 6.00, "CX Holdings"),
            new VipBus("FV - 0086", 28, 15.50, "Damson AS", true)
    };

        for(Vehicle v : vehicles){
            System.out.println(v.getDetails());
            System.out.println("20km fare: " + v.calculateFare(20));
    }

}



}
