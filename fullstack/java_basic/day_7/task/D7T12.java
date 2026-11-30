
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

class Employee {
    private int employeeId;
    private String employeeName;
    private String department;
    private double salary;

    public Employee(int employeeId, String employeeName, String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return employeeId + " " + employeeName + " " + department + " " + salary;
    }
}

public class D7T12 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root");

            Statement st = con.createStatement();

            st.executeUpdate("create table if not exists employees(employee_id int primary key, employee_name varchar(100), department varchar(50), salary double)");

            st.executeUpdate("insert ignore into employees values(101,'Kiran','IT',50000)");
            st.executeUpdate("insert ignore into employees values(102,'Sneha','HR',45000)");
            st.executeUpdate("insert ignore into employees values(103,'Arjun','IT',60000)");
            st.executeUpdate("insert ignore into employees values(104,'Priya','Finance',55000)");

            HashMap<Integer, Employee> employees = new HashMap<>();

            ResultSet rs = st.executeQuery("select * from employees");

            while (rs.next()) {
                Employee emp = new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                );

                employees.put(emp.getEmployeeId(), emp);
            }

            System.out.println("All Employees:");
            for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }

            int searchId = 102;

            System.out.println("\nSearch Employee:");
            Employee emp = employees.get(searchId);
            if (emp != null) {
                System.out.println(emp);
            }

            System.out.println("\nEmployee ID Exists: " +
                    employees.containsKey(searchId));

            PreparedStatement ps = con.prepareStatement(
                    "update employees set salary=? where employee_id=?");
            ps.setDouble(1, 70000);
            ps.setInt(2, 103);

            ps.executeUpdate();

            if (employees.containsKey(103)) {
                employees.get(103).setSalary(70000);
            }

            employees.remove(104);

            System.out.println("\nIT Department Employees:");
            for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
                Employee e = entry.getValue();

                if (e.getDepartment().equalsIgnoreCase("IT")) {
                    System.out.println(e);
                }
            }

            System.out.println("\nAfter Update and Remove:");
            for (Map.Entry<Integer, Employee> entry : employees.entrySet()) {
                System.out.println(entry.getValue());
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}