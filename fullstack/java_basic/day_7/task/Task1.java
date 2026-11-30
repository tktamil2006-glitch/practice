

import java.sql.*;
import  java.util.*;


class Students{
    private int studentId;
    private String studentName	;
    private int age	;

    private String department	;
    private String email;
    Students(int studentId,String studentName, int age, String department,String email){
        this.studentId=studentId;
        this.studentName=studentName;
        this.age=age;
        this.department=department;
        this.email=email;
    }
    public int getStudentId() {
        return studentId;
    }
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public int getAge() {
        return age;
    }
    public void setAgz2e(int age) {
        this.age = age;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
class StudentDAO{


    void insert1(Students obj){
        try {
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/students","root","example-password");

            
            PreparedStatement ps=con.prepareStatement("insert into students values(?,?,?,?,?)");
            ps.setInt(1,obj.getStudentId());
            ps.setString(2,obj.getStudentName());
            ps.setInt(3, obj.getAge());
            ps.setString(4, obj.getDepartment());
            ps.setString(5, obj.getEmail());
            ps.executeUpdate();
            System.out.println("insertion done ");
            ps.close();
            PreparedStatement ps1=con.prepareStatement("select * from students");
            ResultSet res=ps1.executeQuery();
            while(res.next()){
                System.out.println(res.getInt("studentId")+" "+
                res.getString("studentName")+" "+
                res.getInt("age")+" "+
                res.getString("department")+" "+
                res.getString("email") );
            }

            res.close();
            ps1.close();
            con.close();
        }
        catch(Exception e ){
            e.printStackTrace();
        }

    }
}
public class Task1 {

    public static void main(String[] args) {
        Students stu=new Students(101,"dinesh" ,19,"cse","Dinesh@gmail.com" );
        StudentDAO s=new StudentDAO();
        s.insert1(stu);
    }
    
}
