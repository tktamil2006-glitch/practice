
import java.util.Scanner;
import java.sql.*;

public class D6T14 {
  public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
    
    String url="jdbc:mysql://localhost:3306/day6";
    String name="root";
    String password="example-password";
    try{

    Connection con =DriverManager.getConnection(url,name,password);
    
    System.out.println("Enter the department to get emplye details");
    String dep=sc.nextLine();

    String query="select * from employees where department=? ";

    PreparedStatement ps=con.prepareStatement(query);
    ps.setString(1, dep);

    ResultSet rs=ps.executeQuery();
    while(rs.next()){
        System.out.println(
          rs.getInt("employee_id")+
          rs.getString("employee_name")+
          rs.getString("department")+
          rs.getDouble("salary")
        );
    }
    rs.close();
    ps.close();


    String countquery="select department,count(*) as countTotal from employees group by department";
    PreparedStatement ps1=con.prepareStatement(countquery);
    ResultSet rs1=ps1.executeQuery();
    while(rs1.next()){
      System.out.println(
        rs1.getString("department")+
        rs1.getInt("countTotal")
      );
    
    }
    rs1.close();
     ps1.close();
      
    String avgquery="select avg(salary) as AVGOFALL from employees";
    PreparedStatement ps2=con.prepareStatement(avgquery);
    ResultSet rs2=ps2.executeQuery();
    while(rs2.next()){
      System.out.println(
        
        rs2.getDouble("AVGOFALL")
      );
        }
        rs2.close();
      ps2.close();
      
      con.close();
      sc.close();


  

    
    }
    catch(Exception e){
      System.out.println(e);
    }




    
  }
  
}