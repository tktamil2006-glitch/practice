
import java.sql.*;
import java.util.Scanner;



class employee{
 private  int employeeid;
 private String employeename;
 private String designation;
 private double salary;
 private String department ;

 public employee(int employeeid, String employeename, String designation, double salary, String department) {
  this.employeeid = employeeid;
  this.employeename = employeename;
  this.designation = designation;
  this.salary = salary;
  this.department = department;
 }

 public int getEmployeeid() {
  return employeeid;
 }

 public void setEmployeeid(int employeeid) {
  this.employeeid = employeeid;
 }

 public String getEmployeename() {
  return employeename;
 }

 public void setEmployeename(String employeename) {
  this.employeename = employeename;
 }

 public String getDesignation() {
  return designation;
 }

 public void setDesignation(String designation) {
  this.designation = designation;
 }

 public double getSalary() {
  return salary;
 }

 public void setSalary(double salary) {
  this.salary = salary;
 }

 public String getDepartment() {
  return department;
 }

 public void setDepartment(String department) {
  this.department = department;
 }
} 

class EmployeeDAOO{
    Connection con ;
    Scanner sc=new Scanner(System.in);
 
        EmployeeDAOO() throws Exception{
           con =DriverManager.getConnection("jdbc:mysql://localhost:3306/day7","root","example-password");

        }
 
      public void insertvalues(employee emp) throws Exception{
      PreparedStatement ps=con.prepareStatement("insert into employees values(?,?,?,?,?)");

      ps.setInt(1, emp.getEmployeeid());
      ps.setString(2,emp.getEmployeename());
      ps.setString(3,emp.getDesignation());
      ps.setDouble(4,emp.getSalary());
      ps.setString(5,emp.getDepartment());

      ps.executeUpdate();
      System.out.println("Employees inserted successfully");
      ps.close();

      }

      public void searchById(int id)throws Exception{
  
        PreparedStatement ps=con.prepareStatement("select * from employees where employeeid=?");
        ps.setInt(1, id);
        ResultSet rs=ps.executeQuery();
        while(rs.next()){
         System.out.println("Employee ID : " + rs.getInt("employeeId"));
            System.out.println("Employee Name : " + rs.getString("employeeName"));
            System.out.println("Designation : " + rs.getString("designation"));
            System.out.println("Salary : " + rs.getDouble("salary"));
            System.out.println("Department : " + rs.getString("department"));
        }


        
        rs.close();
        ps.close();
      }

    



        public void updateSalary(int employeeId) throws Exception {

        double newSalary = 50000;

        PreparedStatement ps = con.prepareStatement(
                "update employees set salary=? where employeeId=?");

        ps.setDouble(1, newSalary);
        ps.setInt(2, employeeId);

        ps.executeUpdate();

        System.out.println("Salary Updated");

        ps.close();



    }



     public void updateSalary(int employeeId, double percentage) throws Exception {

        PreparedStatement ps1 = con.prepareStatement(
                "select salary from employees where employeeId=?");

        ps1.setInt(1, employeeId);

        ResultSet rs = ps1.executeQuery();

        double currentSalary = 0;

        if (rs.next()) {
            currentSalary = rs.getDouble("salary");
        }

        double newSalary = currentSalary + (currentSalary * percentage / 100);

        PreparedStatement ps2 = con.prepareStatement(
                "update employees set salary=? where employeeId=?");

        ps2.setDouble(1, newSalary);
        ps2.setInt(2, employeeId);

        ps2.executeUpdate();

        System.out.println("Salary Updated With Increment");

        rs.close();
        ps1.close();
        ps2.close();
    }
}


  

  

public class Task2 {
  public static void main(String[] args)  {

    try{
    employee emp =new employee(101, "kishu", "it", 20000, "cse");
    EmployeeDAOO dao = new EmployeeDAOO();
   
        dao.insertvalues(emp);
     

        System.out.println("\nEmployee Details:");
        dao.searchById(101);

        dao.updateSalary(101);

        dao.updateSalary(101, 10);

        System.out.println("\nUpdated Employee Details:");
        dao.searchById(101);



    }catch (Exception e){
      System.out.println(e+"something went wrong");
    }
  }
  
}