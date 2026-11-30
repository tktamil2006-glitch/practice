package java_basic.day_8.task.set1;

public class Inheritance {
    public static void main(String[] args) {
        ScholarshipStudent sc=new ScholarshipStudent();
        sc.display();
    }
}
class Student {
    int studentid=109;
    String  name="Dinesh";
    void display(){
        System.out.println( studentid+"     "+name);
    }

}
class ScholarshipStudent extends Student{
    double scholarshipAmount=100000.0;
    @Override
    void display(){
        System.out.println( studentid+"     "+name+"    "+scholarshipAmount);
    }
}