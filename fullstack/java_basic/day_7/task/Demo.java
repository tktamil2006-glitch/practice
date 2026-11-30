
import java.sql.*;
import java.util.*;

class Students{
  private int student_id;
  private String student_name;
  private String department;
  private int age;
  private double marks;
  public Students(int student_id, String student_name, String department, int age, double marks) {
    this.student_id = student_id;
    this.student_name = student_name;
    this.department = department;
    this.age = age;
    this.marks = marks;
  }
  public int getStudent_id() {
    return student_id;
  }
  public String getStudent_name() {
    return student_name;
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
  public String toString(){
    return student_id +" "+student_name+" "+department+" "+age+" "+marks;
  }

  

  
}

class Demo{
  static ArrayList<Students> students = new ArrayList<>();
  public static void main(String[] args) {
    try{

    Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/kishu","root","example-password");
    System.out.println("Database Connected");

    PreparedStatement ps=con.prepareStatement("select * from students");
    ResultSet rs=ps.executeQuery();
    while (rs.next()) {

    int id = rs.getInt("student_id");
    String name = rs.getString("student_name");
    String dept = rs.getString("department");
    int age = rs.getInt("age");
    double marks = rs.getDouble("marks");
    Students s=new Students(id,name,dept,age,marks);
    students.add(s);
}

rs.close();
ps.close();


System.out.println("All students recoard ");
for(Students s:students){
  System.out.println(s);
}
Scanner sc = new Scanner(System.in);
System.out.println("Enter the student id :");
int searchId=sc.nextInt();

boolean found = false;
for(Students k:students){
  if(k.getStudent_id()==searchId){
    System.out.println("student found");
    System.out.println(k);
    found = true;
    break;

  }
  
}

if(!found){
  System.out.println("id is not found");
}

System.out.println("Enter department");
sc.nextLine();
String dep=sc.nextLine();

for(Students s: students){
  if(s.getDepartment().equals(dep)){
    System.out.println(s);

  }
}

System.out.println("Enter student id:");
int id =sc.nextInt();

System.out.println("Enter new marks :");
double marks =sc.nextDouble();

PreparedStatement ps1=con.prepareStatement("update students set marks=? where student_id=?");
ps1.setDouble(1, marks);
ps1.setInt(2, id);
int row=ps1.executeUpdate();

if(row>0){
  for(Students s: students){
    if(s.getStudent_id()==id){
      s.setMarks(marks);
      break;
    }
  }
  System.out.println("updated successfully");


}else{
  System.out.println("student not found");
}


System.out.println("Enter student id to delete");
int ids=sc.nextInt();
PreparedStatement ps2=con.prepareStatement("delete from students where student_id=?");
ps2.setInt(1, ids);
int rows=ps2.executeUpdate();

if(rows > 0){

    Iterator<Students> itr = students.iterator();

    while(itr.hasNext()){

        Students s = itr.next();

        if(s.getStudent_id() == ids){
            itr.remove();
            break;
        }
    }

    System.out.println("Deleted Successfully");
}
else{
    System.out.println("Student Not Found");
}

System.out.println(
"Total Students = " + students.size()
);

    }catch(Exception e){
      System.out.println(e);
    }


  
}
  
}