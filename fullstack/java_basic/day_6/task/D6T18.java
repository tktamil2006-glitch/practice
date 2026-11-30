
import java.sql.*;
import java.util.Scanner;

public class D6T18 {
    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "example-password");

            Statement st = con.createStatement();

            System.out.println("All Sales Records");
            ResultSet rs = st.executeQuery("SELECT * FROM sales");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("sale_id") + " " +
                        rs.getString("product_name") + " " +
                        rs.getDouble("sale_amount") + " " +
                        rs.getDate("sale_date"));
            }

            rs = st.executeQuery(
                    "SELECT SUM(sale_amount), AVG(sale_amount), MAX(sale_amount), MIN(sale_amount), COUNT(*) FROM sales");

            if (rs.next()) {
                System.out.println("\nTotal Revenue: " + rs.getDouble(1));
                System.out.println("Average Sales Amount: " + rs.getDouble(2));
                System.out.println("Highest Sales Amount: " + rs.getDouble(3));
                System.out.println("Lowest Sales Amount: " + rs.getDouble(4));
                System.out.println("Total Transactions: " + rs.getInt(5));
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter Date (yyyy-mm-dd): ");
            String date = sc.nextLine();

            String query = "SELECT * FROM sales WHERE sale_date=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, date);

            rs = ps.executeQuery();

            System.out.println("\nSales Records on " + date);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("sale_id") + " " +
                        rs.getString("product_name") + " " +
                        rs.getDouble("sale_amount") + " " +
                        rs.getDate("sale_date"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}