// Name: Brendan Agyeman Dapaah | Student ID: 22446248 | Question: Q3
import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Dr. Mensah", "STF-01", 4500.0),
                new HourlyEmployee("Kojo", "STF-02", 25.0, 175.0),
                new CommissionEmployee("Efua", "STF-03", 1500.0, 20000.0, 0.05),
                new Intern("Yaw", "INT-01")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  -> " + Payroll.describe(e));
        }

        System.out.printf(Locale.US, "Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf(Locale.US, "Kojo 10%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[1]));
        System.out.printf(Locale.US, "Kojo 15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[1], 15.0));
    }
}