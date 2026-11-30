
import java.sql.*;
import java.util.Scanner;

public class D6T15 {

    public static void insertAttendance(Connection con, Scanner sc) throws SQLException {

        System.out.println("Enter Attendance ID:");
        int attendance = sc.nextInt();

        System.out.println("Enter Student ID:");
        int studentId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Student Name:");
        String studentName = sc.nextLine();

        System.out.println("Enter Total Classes:");
        int totalClasses = sc.nextInt();

        System.out.println("Enter Attended Classes:");
        int attendedClasses = sc.nextInt();

        if (totalClasses <= 0 || attendedClasses < 0 || attendedClasses > totalClasses) {
            System.out.println("Invalid attendance details");
            return;
        }

        double percentage = (attendedClasses * 100.0) / totalClasses;

        String query = "INSERT INTO attendance "
                + "(attendance, student_id, student_name, total_classes, attended_classes, attendence_percentage) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, attendance);
        ps.setInt(2, studentId);
        ps.setString(3, studentName);
        ps.setInt(4, totalClasses);
        ps.setInt(5, attendedClasses);
        ps.setDouble(6, percentage);

        int rows = ps.executeUpdate();

        System.out.println(rows + " record inserted successfully");

        ps.close();
    }

    public static void displayAll(Connection con) throws SQLException {

        String query = "SELECT * FROM attendance";

        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                    rs.getInt("attendance") + " " +
                    rs.getInt("student_id") + " " +
                    rs.getString("student_name") + " " +
                    rs.getInt("total_classes") + " " +
                    rs.getInt("attended_classes") + " " +
                    rs.getDouble("attendence_percentage") + "%"
            );
        }

        rs.close();
        ps.close();
    }

    public static void searchStudent(Connection con, Scanner sc) throws SQLException {

        System.out.println("Enter Student ID:");
        int studentId = sc.nextInt();

        String query = "SELECT * FROM attendance WHERE student_id=?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            found = true;

            System.out.println(
                    rs.getInt("attendance") + " " +
                    rs.getInt("student_id") + " " +
                    rs.getString("student_name") + " " +
                    rs.getInt("total_classes") + " " +
                    rs.getInt("attended_classes") + " " +
                    rs.getDouble("attendence_percentage") + "%"
            );
        }

        if (!found) {
            System.out.println("Student not found");
        }

        rs.close();
        ps.close();
    }

    public static void calculatePercentage(Connection con, Scanner sc) throws SQLException {

        System.out.println("Enter Student ID:");
        int studentId = sc.nextInt();

        String query = "SELECT total_classes, attended_classes FROM attendance WHERE student_id=?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            int totalClasses = rs.getInt("total_classes");
            int attendedClasses = rs.getInt("attended_classes");

            double percentage = (attendedClasses * 100.0) / totalClasses;

            String updateQuery = "UPDATE attendance SET attendence_percentage=? WHERE student_id=?";

            PreparedStatement ps1 = con.prepareStatement(updateQuery);

            ps1.setDouble(1, percentage);
            ps1.setInt(2, studentId);

            ps1.executeUpdate();

            System.out.println("Attendance Percentage: " + percentage + "%");

            ps1.close();

        } else {
            System.out.println("Student not found");
        }

        rs.close();
        ps.close();
    }

    public static void updateAttendance(Connection con, Scanner sc) throws SQLException {

        System.out.println("Enter Student ID:");
        int studentId = sc.nextInt();

        String query = "SELECT total_classes, attended_classes FROM attendance WHERE student_id=?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            int totalClasses = rs.getInt("total_classes");
            int attendedClasses = rs.getInt("attended_classes");

            System.out.println("Was the student present in the new class? (1 = Yes, 0 = No)");
            int present = sc.nextInt();

            if (present != 0 && present != 1) {
                System.out.println("Invalid input");
                rs.close();
                ps.close();
                return;
            }

            totalClasses++;

            if (present == 1) {
                attendedClasses++;
            }

            double percentage = (attendedClasses * 100.0) / totalClasses;

            String updateQuery = "UPDATE attendance SET total_classes=?, attended_classes=?, attendence_percentage=? WHERE student_id=?";

            PreparedStatement ps1 = con.prepareStatement(updateQuery);

            ps1.setInt(1, totalClasses);
            ps1.setInt(2, attendedClasses);
            ps1.setDouble(3, percentage);
            ps1.setInt(4, studentId);

            ps1.executeUpdate();

            System.out.println("Attendance updated successfully");
            System.out.println("New Attendance Percentage: " + percentage + "%");

            ps1.close();

        } else {
            System.out.println("Student not found");
        }

        rs.close();
        ps.close();
    }

    public static void displayBelow75(Connection con) throws SQLException {

        String query = "SELECT * FROM attendance WHERE attendence_percentage < 75";

        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            found = true;

            System.out.println(
                    rs.getInt("student_id") + " " +
                    rs.getString("student_name") + " " +
                    rs.getDouble("attendence_percentage") + "%"
            );
        }

        if (!found) {
            System.out.println("No students below 75% attendance");
        }

        rs.close();
        ps.close();
    }

    public static void displayAbove90(Connection con) throws SQLException {

        String query = "SELECT * FROM attendance WHERE attendence_percentage > 90";

        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            found = true;

            System.out.println(
                    rs.getInt("student_id") + " " +
                    rs.getString("student_name") + " " +
                    rs.getDouble("attendence_percentage") + "%"
            );
        }

        if (!found) {
            System.out.println("No students above 90% attendance");
        }

        rs.close();
        ps.close();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/day6";
        String name = "root";
        String password = "example-password";

        try {

            Connection con = DriverManager.getConnection(url, name, password);

            System.out.println("Database Connection Successful");

            int choice;

            do {

                System.out.println("\n===== STUDENT ATTENDANCE MANAGEMENT =====");
                System.out.println("1. Insert Attendance Details");
                System.out.println("2. Display All Attendance Records");
                System.out.println("3. Search Attendance Using Student ID");
                System.out.println("4. Calculate Attendance Percentage");
                System.out.println("5. Update Attendance After New Class");
                System.out.println("6. Display Students Below 75%");
                System.out.println("7. Display Students Above 90%");
                System.out.println("0. Exit");

                System.out.println("Enter Your Choice:");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        insertAttendance(con, sc);
                        break;

                    case 2:
                        displayAll(con);
                        break;

                    case 3:
                        searchStudent(con, sc);
                        break;

                    case 4:
                        calculatePercentage(con, sc);
                        break;

                    case 5:
                        updateAttendance(con, sc);
                        break;

                    case 6:
                        displayBelow75(con);
                        break;

                    case 7:
                        displayAbove90(con);
                        break;

                    case 0:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 0);

            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}