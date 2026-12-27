// Name: Emmanuel John Quainoo | Student ID: 22483634 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000.00),
            new HourlyEmployee("Kojo Asare", "ST002", 25.00, 170),
            new CommissionEmployee("Abena Owusu", "ST003", 2000.00, 10000.00, 0.05),
            new Intern("Yaw Boateng", "ST004")
        };

        System.out.println("=== QUESTION 3: POLYMORPHISM TEST ===");
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Ama's default 10%% bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));
        System.out.printf("Ama's 15%% bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\nEmployee descriptions:");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
