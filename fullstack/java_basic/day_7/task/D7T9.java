
import java.sql.*;

class StudentResult {
    private int resultId;
    private int studentId;
    private String studentName;
    private String subject;
    private int marks;
    private String result;

    public StudentResult(int resultId, int studentId, String studentName,
                         String subject, int marks, String result) {
        this.resultId = resultId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.result = result;
    }

    public int getResultId() {
        return resultId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getSubject() {
        return subject;
    }

    public int getMarks() {
        return marks;
    }

    public String getResult() {
        return result;
    }
}

interface ResultOperations {
    void insertResult(StudentResult sr) throws Exception;
    void retrieveResult(int studentId) throws Exception;
    void updateMarks(int studentId, int marks) throws Exception;
}

class ResultDAO implements ResultOperations {
    private Connection con;

    public ResultDAO(Connection con) {
        this.con = con;
    }

    @Override
    public void insertResult(StudentResult sr) throws Exception {
        String query = "insert into exam_results values(?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, sr.getResultId());
        ps.setInt(2, sr.getStudentId());
        ps.setString(3, sr.getStudentName());
        ps.setString(4, sr.getSubject());
        ps.setInt(5, sr.getMarks());
        ps.setString(6, sr.getResult());

        ps.executeUpdate();
    }

    @Override
    public void retrieveResult(int studentId) throws Exception {
        String query = "select * from exam_results where studentId=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                    rs.getInt("studentId") + " " +
                    rs.getString("studentName") + " " +
                    rs.getString("subject") + " " +
                    rs.getInt("marks"));
        }
    }

    @Override
    public void updateMarks(int studentId, int marks) throws Exception {
        String query = "update exam_results set marks=? where studentId=?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, marks);
        ps.setInt(2, studentId);

        ps.executeUpdate();
    }

    public void displayAbove80() throws Exception {
        ResultSet rs = con.createStatement().executeQuery(
                "select * from exam_results where marks > 80");

        while (rs.next()) {
            System.out.println(
                    rs.getString("studentName") + " " +
                    rs.getInt("marks"));
        }
    }

    public void averageMarks() throws Exception {
        ResultSet rs = con.createStatement().executeQuery(
                "select avg(marks) as avg_marks from exam_results");

        while (rs.next()) {
            System.out.println("Average Marks = " +
                    rs.getDouble("avg_marks"));
        }
    }

    public void highestMarks() throws Exception {
        ResultSet rs = con.createStatement().executeQuery(
                "select max(marks) as highest_marks from exam_results");

        while (rs.next()) {
            System.out.println("Highest Marks = " +
                    rs.getInt("highest_marks"));
        }
    }
}

public class D7T9 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root");

            Statement st = con.createStatement();

            st.executeUpdate(
                    "create table if not exists exam_results(" +
                    "resultId int primary key," +
                    "studentId int," +
                    "studentName varchar(100)," +
                    "subject varchar(50)," +
                    "marks int," +
                    "result varchar(20))");

            ResultDAO dao = new ResultDAO(con);

            dao.insertResult(new StudentResult(1, 101, "Kiran", "Java", 85, "Pass"));
            dao.insertResult(new StudentResult(2, 102, "Sneha", "Python", 92, "Pass"));
            dao.insertResult(new StudentResult(3, 103, "Arjun", "SQL", 75, "Pass"));

            System.out.println("Student Result:");
            dao.retrieveResult(102);

            dao.updateMarks(103, 88);

            System.out.println("\nStudents Scored Above 80:");
            dao.displayAbove80();

            System.out.println("\nAverage Marks:");
            dao.averageMarks();

            System.out.println("\nHighest Marks:");
            dao.highestMarks();

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}