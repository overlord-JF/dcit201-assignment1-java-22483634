// Name: Emmanuel John Quainoo | Student ID: 22483634 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }
    
    public static double calculateBonus(Employee employee, double percent) {
        if (percent < 0) {
            throw new IllegalArgumentException("Bonus percentage cannot be negative.");
        }
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourly) {
            return employee.getName() + " worked " + hourly.getHoursWorked() + " hours.";
        } else if (employee instanceof CommissionEmployee commission) {
            return employee.getName() + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";
        } else if (employee instanceof Intern) {
            return employee.getName() + " is on a fixed stipend.";
        } else {
            return employee.getName() + " is on a fixed salary.";
        }
    }
}
