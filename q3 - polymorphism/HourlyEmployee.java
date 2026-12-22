public class HourlyEmployee extends Employee{

    private double hourlyRate;
    private double hoursWorked;

    public  HourlyEmployee(String name, String staffId, double monthlySalary, double hourlyRate, double hoursWorked){
        super(name, staffId, monthlySalary);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay(){

        if(hoursWorked <= 160){
            return hourlyRate * hoursWorked;
        }
        double normal = 160 * hourlyRate;
        double overtime = (hoursWorked - 160) * 1.5 * hourlyRate;

        return normal + overtime;

    }

    @Override
    public String getRole(){
        return "Hourly";
    }

    public double getHoursWorked(){
        return hoursWorked;
    }

}
