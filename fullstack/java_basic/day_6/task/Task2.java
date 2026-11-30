import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/students";
        String username="root";
        String password="example-password";
        try{
            Connection con =DriverManager.getConnection(url,username,password);
            System.out.println("connesction complete");
            String qurey="insert into employees values(?,?,?,?,?)";
            Scanner sc= new Scanner(System.in);
            System.out.println("enter id ");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println("enter name");
            String name=sc.nextLine();
            System.out.println("enter designe ");
            String des=sc.nextLine();
            System.out.println("enter slaleary ");
            Double sal=sc.nextDouble();
            sc.nextLine();
            System.out.println("enter dapartment");
            String dep=sc.nextLine();
            PreparedStatement ps=con.prepareStatement(qurey);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3,des);
            ps.setDouble(4,sal);
            ps.setString(5,dep);
            ps.executeUpdate();
            System.out.println("execution done completeted");
            String q1="select * from employees";
            PreparedStatement ps1=con.prepareStatement(q1);
            ResultSet rs=ps1.executeQuery(q1);
            while(rs.next()){
                System.out.println(
                    rs.getInt("employee_id")+"  "+
                    rs.getString("employee_name")+"  "+
                    rs.getString("designation")+"  "+
                    rs.getDouble("salary")+"  "+
                    rs.getString("department")
                );
            }
            String se="select *from employees where employee_id=101";
            PreparedStatement ps2=con.prepareStatement(se);
            ResultSet r=ps2.executeQuery();
            while (r.next()) {
                System.out.println(
                    r.getInt("employee_id")+"  "+
                    r.getString("employee_name")+"  "+
                    r.getString("designation")+"  "+
                    r.getDouble("salary")+"  "+
                    r.getString("department")
                );
                
            }
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
