public class IntercityBus extends Vehicle{
    
    private String companyName;;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String companyName){
        super(registrationNumber, capacity, baseFare);
        this.companyName = companyName;
    }

    public String getCompanyName(){
        return companyName;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | Company Name: " + companyName;
    }

}
