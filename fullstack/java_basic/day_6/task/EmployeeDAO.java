
import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(Employee e) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO employee VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, e.getEmpId());
            ps.setString(2, e.getEmpName());
            ps.setString(3, e.getDepartment());
            ps.setString(4, e.getDesignation());
            ps.setDouble(5, e.getSalary());

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Added Successfully");
            else
                System.out.println("Failed to Add Employee");

            ps.close();
            con.close();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void viewAllEmployees() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employee";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " " +
                        rs.getString("emp_name") + " " +
                        rs.getString("department") + " " +
                        rs.getString("designation") + " " +
                        rs.getDouble("salary"));
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void searchEmployee(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employee WHERE emp_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                        "ID : " + rs.getInt("emp_id"));
                System.out.println(
                        "Name : " + rs.getString("emp_name"));
                System.out.println(
                        "Department : " + rs.getString("department"));
                System.out.println(
                        "Designation : " + rs.getString("designation"));
                System.out.println(
                        "Salary : " + rs.getDouble("salary"));
            } else {
                System.out.println("Employee Not Found");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void updateEmployee(int id, String name, String dept, String desg) {
        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "UPDATE employee SET emp_name=?, department=?, designation=? WHERE emp_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setString(3, desg);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Updated Successfully");
            else
                System.out.println("Employee Not Found");

            ps.close();
            con.close();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void updateSalary(int id, double salary) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE employee SET salary=? WHERE emp_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Salary Updated Successfully");
            else
                System.out.println("Employee Not Found");

            ps.close();
            con.close();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void deleteEmployee(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM employee WHERE emp_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Employee Deleted Successfully");
            else
                System.out.println("Employee Not Found");

            ps.close();
            con.close();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void displayByDepartment(String department) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employee WHERE department=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, department);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " " +
                        rs.getString("emp_name") + " " +
                        rs.getString("designation") + " " +
                        rs.getDouble("salary"));
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void highestPaidEmployee() {
        try {
            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM employee ORDER BY salary DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Highest Paid Employee");
                System.out.println("ID : " + rs.getInt("emp_id"));
                System.out.println("Name : " + rs.getString("emp_name"));
                System.out.println("Salary : " + rs.getDouble("salary"));
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void averageSalary() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT AVG(salary) FROM employee";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Average Salary : " + rs.getDouble(1));
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }
}