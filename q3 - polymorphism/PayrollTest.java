public class PayrollTest {

    public static void main(String[] args) {

        Employee[] emp = {

            new Employee("Kofi", "123456", 4800),
            new CommisionEmployee("James", "223456", 4500, 800, 4.5),
            new HourlyEmployee("Akwasi", "113456", 2000, 6.7, 1000),
            new Intern("Farida", "456780", 1200)

        };

        for (Employee e : emp) {
            System.out.println(e);
            System.out.println(Payroll.describe(e));
            System.out.println();
        }

          System.out.println("Total Payroll: GHc " + Payroll.totalPayroll(emp));

                  System.out.println("10% Bonus: GHc " + Payroll.calculateBonus(emp[0]));

        // Print 20% bonus for first employee
        System.out.println("20% Bonus: GHc " + Payroll.calculateBonus(emp[0], 20));

    }

}
