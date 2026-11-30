
import java.sql.*;

abstract class LibraryMember {

    private int memberId;
    private String memberName;

    public LibraryMember(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    abstract void calculateBorrowLimit();
}

class StudentMember extends LibraryMember {

    public StudentMember(int memberId, String memberName) {
        super(memberId, memberName);
    }

    @Override
    void calculateBorrowLimit() {
        System.out.println("Student Borrow Limit : 3 Books");
    }
}

class FacultyMember extends LibraryMember {

    public FacultyMember(int memberId, String memberName) {
        super(memberId, memberName);
    }

    @Override
    void calculateBorrowLimit() {
        System.out.println("Faculty Borrow Limit : 10 Books");
    }
}

class Book {

    private int bookId;
    private String bookName;
    private String author;
    private int availableCopies;

    public Book(int bookId, String bookName, String author, int availableCopies) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.availableCopies = availableCopies;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }
}

class LibraryDAO {

    Connection con;

    public LibraryDAO() throws Exception {
        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/day7",
                "root",
                "example-password");
    }

    public void addBook(Book b) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "insert into books values(?,?,?,?)");

        ps.setInt(1, b.getBookId());
        ps.setString(2, b.getBookName());
        ps.setString(3, b.getAuthor());
        ps.setInt(4, b.getAvailableCopies());

        ps.executeUpdate();

        System.out.println("Book Added");

        ps.close();
    }

    public void registerMember(LibraryMember m, String memberType) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "insert into members values(?,?,?)");

        ps.setInt(1, m.getMemberId());
        ps.setString(2, m.getMemberName());
        ps.setString(3, memberType);

        ps.executeUpdate();

        System.out.println("Member Registered");

        ps.close();
    }

    public void searchBook(int bookId) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "select * from books where bookId=?");

        ps.setInt(1, bookId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("bookId") + " " +
                    rs.getString("bookName") + " " +
                    rs.getString("author") + " " +
                    rs.getInt("availableCopies"));
        }

        rs.close();
        ps.close();
    }

    public void issueBook(int bookId) throws Exception {

        PreparedStatement ps1 = con.prepareStatement(
                "select availableCopies from books where bookId=?");

        ps1.setInt(1, bookId);

        ResultSet rs = ps1.executeQuery();

        int copies = 0;

        if (rs.next()) {
            copies = rs.getInt("availableCopies");
        }

        if (copies > 0) {

            copies--;

            PreparedStatement ps2 = con.prepareStatement(
                    "update books set availableCopies=? where bookId=?");

            ps2.setInt(1, copies);
            ps2.setInt(2, bookId);

            ps2.executeUpdate();

            System.out.println("Book Issued");

            ps2.close();
        }

        rs.close();
        ps1.close();
    }

    public void returnBook(int bookId) throws Exception {

        PreparedStatement ps1 = con.prepareStatement(
                "select availableCopies from books where bookId=?");

        ps1.setInt(1, bookId);

        ResultSet rs = ps1.executeQuery();

        int copies = 0;

        if (rs.next()) {
            copies = rs.getInt("availableCopies");
        }

        copies++;

        PreparedStatement ps2 = con.prepareStatement(
                "update books set availableCopies=? where bookId=?");

        ps2.setInt(1, copies);
        ps2.setInt(2, bookId);

        ps2.executeUpdate();

        System.out.println("Book Returned");

        ps2.close();
        rs.close();
        ps1.close();
    }

    public void displayBooks() throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "select * from books where availableCopies > 0");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("bookId") + " " +
                    rs.getString("bookName") + " " +
                    rs.getString("author") + " " +
                    rs.getInt("availableCopies"));
        }

        rs.close();
        ps.close();
    }
}

public class D7T5 {

    public static void main(String[] args) throws Exception {

        Book b1 = new Book(
                101,
                "Java Programming",
                "James Gosling",
                5);

        StudentMember s1 =
                new StudentMember(1, "Kishore");

        FacultyMember f1 =
                new FacultyMember(2, "Arjun");

        LibraryDAO dao = new LibraryDAO();

        dao.addBook(b1);

        dao.registerMember(s1, "Student");
        dao.registerMember(f1, "Faculty");

        s1.calculateBorrowLimit();
        f1.calculateBorrowLimit();

        System.out.println("\nBook Details");
        dao.searchBook(101);

        dao.issueBook(101);

        System.out.println("\nAfter Issue");
        dao.searchBook(101);

        dao.returnBook(101);

        System.out.println("\nAfter Return");
        dao.searchBook(101);

        System.out.println("\nAvailable Books");
        dao.displayBooks();
    }
}
