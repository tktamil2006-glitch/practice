
import java.sql.*;

public class D6T19 {
    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "example-password");

            String query1 =
                "SELECT c.customer_name, p.product_name " +
                "FROM customers c " +
                "JOIN orders o ON c.customer_id = o.customer_id " +
                "JOIN products p ON o.product_id = p.product_id";

            PreparedStatement ps1 = con.prepareStatement(query1);
            ResultSet rs = ps1.executeQuery();

            System.out.println("Customer Names with Purchased Products");

            while (rs.next()) {
                System.out.println(
                    rs.getString("customer_name") + " - " +
                    rs.getString("product_name"));
            }

            String query2 =
                "SELECT p.product_name, o.quantity, " +
                "(p.price * o.quantity) AS total_amount " +
                "FROM orders o " +
                "JOIN products p ON o.product_id = p.product_id";

            PreparedStatement ps2 = con.prepareStatement(query2);
            rs = ps2.executeQuery();

            System.out.println("\nProduct Name, Quantity and Total Amount");

            while (rs.next()) {
                System.out.println(
                    rs.getString("product_name") + " " +
                    rs.getInt("quantity") + " " +
                    rs.getDouble("total_amount"));
            }

            String query3 =
                "SELECT c.customer_name, o.order_id " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id";

            PreparedStatement ps3 = con.prepareStatement(query3);
            rs = ps3.executeQuery();

            System.out.println("\nAll Customers Including Those Without Orders");

            while (rs.next()) {
                System.out.println(
                    rs.getString("customer_name") + " " +
                    rs.getInt("order_id"));
            }

            String query4 =
                "SELECT c.customer_name, COUNT(o.order_id) AS total_orders " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "GROUP BY c.customer_id, c.customer_name";

            PreparedStatement ps4 = con.prepareStatement(query4);
            rs = ps4.executeQuery();

            System.out.println("\nTotal Orders for Each Customer");

            while (rs.next()) {
                System.out.println(
                    rs.getString("customer_name") + " : " +
                    rs.getInt("total_orders"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}