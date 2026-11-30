import java.sql.*;
import java.util.*;

public class D6T17 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "example-password");

            System.out.print("Enter Customer ID: ");
            int customerId = sc.nextInt();
            sc.nextLine();

            String searchQuery = "SELECT * FROM customer WHERE customer_id=?";

            PreparedStatement ps1 = con.prepareStatement(searchQuery);
            ps1.setInt(1, customerId);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                System.out.println("Customer Name : " + rs.getString("customer_name"));
                System.out.println("Current Email : " + rs.getString("email"));
                System.out.println("Current Phone : " + rs.getString("phone"));

                System.out.print("Enter New Email : ");
                String newEmail = sc.nextLine();

                System.out.print("Enter New Phone : ");
                String newPhone = sc.nextLine();

                String updateQuery =
                        "UPDATE customer SET email=?, phone=? WHERE customer_id=?";

                PreparedStatement ps2 = con.prepareStatement(updateQuery);
                ps2.setString(1, newEmail);
                ps2.setString(2, newPhone);
                ps2.setInt(3, customerId);

                int rows = ps2.executeUpdate();

                if (rows > 0) {
                    System.out.println("Customer Details Updated Successfully");
                }

                PreparedStatement ps3 = con.prepareStatement(searchQuery);
                ps3.setInt(1, customerId);

                ResultSet rs2 = ps3.executeQuery();

                if (rs2.next()) {
                    System.out.println("\nUpdated Customer Details");
                    System.out.println("Customer ID : " + rs2.getInt("customer_id"));
                    System.out.println("Customer Name : " + rs2.getString("customer_name"));
                    System.out.println("Email : " + rs2.getString("email"));
                    System.out.println("Phone : " + rs2.getString("phone"));
                    System.out.println("City : " + rs2.getString("city"));
                }

            } else {
                System.out.println("Customer Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}