package java_basic.day_8.task.set1;

public class Abstraction1 {
    public static void main(String[] args) {
        Student st=new Student(101, "dinesh", 100);
        st.display();
    }
}
class Student {
     private int studentId;
     private String studentName;
     private int marks;
     Student(int studentId,String studentName, int marks){
        this.studentId=studentId;
        this.studentName=studentName;
        this.marks=marks;
     }
     void display(){

        System.out.println(
            "id : "+getStudentId()+
            " name : "+getStudentName()+
            "marks :"+getMarks()
        );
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
     public int getMarks() {
         return marks;
     }
     public void setMarks(int marks) {
         this.marks = marks;
     }

}
