
import java.sql.*;

class Person {

    private int id;
    private String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void displayDetails() {
        System.out.println("Person Details");
    }
}

class Patient extends Person {

    private int age;
    private String disease;
    private String doctorName;
    private double consultationFee;

    public Patient(int patientId, String patientName, int age,
                   String disease, String doctorName,
                   double consultationFee) {

        super(patientId, patientName);
        this.age = age;
        this.disease = disease;
        this.doctorName = doctorName;
        this.consultationFee = consultationFee;
    }

    public int getAge() {
        return age;
    }

    public String getDisease() {
        return disease;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public void displayDetails() {
        System.out.println("Patient : " + getName());
    }
}

class Doctor extends Person {

    public Doctor(int id, String name) {
        super(id, name);
    }

    @Override
    public void displayDetails() {
        System.out.println("Doctor : " + getName());
    }
}

class PatientDAO {

    Connection con;

    public PatientDAO() throws Exception {
        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/day7",
                "root",
                "example-password");
    }

    public void registerPatient(Patient p) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "insert into patients values(?,?,?,?,?,?)");

        ps.setInt(1, p.getId());
        ps.setString(2, p.getName());
        ps.setInt(3, p.getAge());
        ps.setString(4, p.getDisease());
        ps.setString(5, p.getDoctorName());
        ps.setDouble(6, p.getConsultationFee());

        ps.executeUpdate();

        System.out.println("Patient Registered");

        ps.close();
    }

    public void displayAllPatients() throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "select * from patients");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("patientId") + " " +
                    rs.getString("patientName") + " " +
                    rs.getInt("age") + " " +
                    rs.getString("disease") + " " +
                    rs.getString("doctorName") + " " +
                    rs.getDouble("consultationFee"));
        }

        rs.close();
        ps.close();
    }

    public void searchPatient(int patientId) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "select * from patients where patientId=?");

        ps.setInt(1, patientId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("patientId") + " " +
                    rs.getString("patientName") + " " +
                    rs.getInt("age") + " " +
                    rs.getString("disease") + " " +
                    rs.getString("doctorName") + " " +
                    rs.getDouble("consultationFee"));
        }

        rs.close();
        ps.close();
    }

    public void updateDoctor(int patientId, String doctorName) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "update patients set doctorName=? where patientId=?");

        ps.setString(1, doctorName);
        ps.setInt(2, patientId);

        ps.executeUpdate();

        System.out.println("Doctor Updated");

        ps.close();
    }

    public void deletePatient(int patientId) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "delete from patients where patientId=?");

        ps.setInt(1, patientId);

        ps.executeUpdate();

        System.out.println("Patient Deleted");

        ps.close();
    }
}

public class D7T6 {

    public static void main(String[] args) throws Exception {

        Patient p1 = new Patient(
                101,
                "Kishore",
                20,
                "Fever",
                "Dr.Ravi",
                500);

        Doctor d1 = new Doctor(
                201,
                "Dr.Ravi");

        PatientDAO dao = new PatientDAO();

        p1.displayDetails();
        d1.displayDetails();

        dao.registerPatient(p1);

        System.out.println("\nAll Patients");
        dao.displayAllPatients();

        System.out.println("\nSearch Patient");
        dao.searchPatient(101);

        dao.updateDoctor(101, "Dr.Kumar");

        System.out.println("\nAfter Doctor Update");
        dao.searchPatient(101);

        dao.deletePatient(101);
    }
}