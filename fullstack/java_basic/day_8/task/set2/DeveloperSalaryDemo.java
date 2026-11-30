package java_basic.day_8.task.set2;
class EmployeeBase {
    protected int employeeId;
    protected String employeeName;
    protected double basicSalary;

    public EmployeeBase(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends EmployeeBase {
    public Developer(int employeeId, String employeeName, double basicSalary) {
        super(employeeId, employeeName, basicSalary);
    }

    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * 0.10); // 10% bonus
    }
}

public class DeveloperSalaryDemo {
    public static void main(String[] args) {
        Developer dev = new Developer(201, "Priya Sharma", 50000.00);
        System.out.println("Developer ID   : " + dev.employeeId);
        System.out.println("Developer Name : " + dev.employeeName);
        System.out.println("Final Salary   : Rs." + dev.calculateSalary());
    }
}