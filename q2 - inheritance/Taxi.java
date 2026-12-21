public class Taxi extends Vehicle{

    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned){
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km){
        if(airConditioned == true){
            return 1.20 * super.calculateFare(km);
        }

        return super.calculateFare(km);
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "A/C: " + airConditioned;
    }

}

