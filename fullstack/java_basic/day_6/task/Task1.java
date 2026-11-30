import java.sql.*;
import java.util.Scanner;

public class Task1 { 
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/students";
        String username ="root";
        String password ="example-password";
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("CONNECTION SUCESSFULLY>>>>>>");
            String querey="INSERT INTO student (student_id, student_name, age, department, email) VALUES (?, ?, ?, ?, ?)";;
            Scanner sc=new Scanner(System.in);
            System.out.println("enter student id .....");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println("ente student names............");
            String name=sc.nextLine();
            System.out.println("enter age");
            int age=sc.nextInt();
            sc.nextLine();
            System.out.println("enter department ");
            String dep=sc.nextLine();
            System.out.println("enter email .....");
            String em=sc.nextLine();
            

            PreparedStatement ps=con.prepareStatement(querey);
            
            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setInt(3, age);
            ps.setString(4,dep);
            ps.setString(5, em);
            ps.executeUpdate();
            System.out.println("update sudccess fully.......");
            String qu="Select* from student";
            PreparedStatement pd=con.prepareStatement(qu);
            ResultSet res=pd.executeQuery();
            while(res.next()){
                System.out.println(
                    res.getInt("student_id")+" "+
                    res.getString("student_name")+"  "+
                    res.getInt("age")+"  "+
                    res.getString("department")+"  "+
                    res.getString("email")
                );
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
