

import java.sql.*;
import java.util.ArrayList;

class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int age;
    private double marks;

    public Student(int studentId, String studentName, String department, int age, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return studentId + " " + studentName + " " + department + " " + age + " " + marks;
    }
}

public class D7T11 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root");

            Statement st = con.createStatement();

            st.executeUpdate("create table if not exists students(student_id int primary key, student_name varchar(100), department varchar(50), age int, marks double)");

            st.executeUpdate("insert ignore into students values(101,'Kiran','CSE',20,85)");
            st.executeUpdate("insert ignore into students values(102,'Sneha','ECE',21,90)");
            st.executeUpdate("insert ignore into students values(103,'Arjun','CSE',22,75)");
            st.executeUpdate("insert ignore into students values(104,'Priya','EEE',20,88)");

            ArrayList<Student> students = new ArrayList<>();

            ResultSet rs = st.executeQuery("select * from students");

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("department"),
                        rs.getInt("age"),
                        rs.getDouble("marks"));

                students.add(s);
            }

            System.out.println("All Students:");
            for (Student s : students) {
                System.out.println(s);
            }

            int searchId = 102;
            System.out.println("\nSearch Student:");
            for (Student s : students) {
                if (s.getStudentId() == searchId) {
                    System.out.println(s);
                }
            }

            System.out.println("\nCSE Students:");
            for (Student s : students) {
                if (s.getDepartment().equalsIgnoreCase("CSE")) {
                    System.out.println(s);
                }
            }

            PreparedStatement ps1 = con.prepareStatement(
                    "update students set marks=? where student_id=?");
            ps1.setDouble(1, 95);
            ps1.setInt(2, 102);
            ps1.executeUpdate();

            for (Student s : students) {
                if (s.getStudentId() == 102) {
                    s.setMarks(95);
                }
            }

            PreparedStatement ps2 = con.prepareStatement(
                    "delete from students where student_id=?");
            ps2.setInt(1, 104);

            int rows = ps2.executeUpdate();

            if (rows > 0) {
                students.removeIf(s -> s.getStudentId() == 104);
            }

            System.out.println("\nAfter Update and Delete:");
            for (Student s : students) {
                System.out.println(s);
            }

            System.out.println("\nTotal Students: " + students.size());

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}