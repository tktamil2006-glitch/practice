
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.HashSet;

public class D7T8 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root");

            Statement st = con.createStatement();

            st.executeUpdate("create table if not exists products(product_id int primary key, product_name varchar(100), category varchar(50), price double)");

            st.executeUpdate("insert ignore into products values(101,'Laptop','Electronics',55000)");
            st.executeUpdate("insert ignore into products values(102,'Mobile','Electronics',25000)");
            st.executeUpdate("insert ignore into products values(103,'Shirt','Fashion',1200)");
            st.executeUpdate("insert ignore into products values(104,'Jeans','Fashion',1800)");
            st.executeUpdate("insert ignore into products values(105,'Rice Bag','Groceries',900)");
            st.executeUpdate("insert ignore into products values(106,'Oil Bottle','Groceries',250)");

            ResultSet rs = st.executeQuery("select * from products");

            HashSet<String> categories = new HashSet<>();

            while(rs.next()) {
                categories.add(rs.getString("category"));
            }

            System.out.println("Unique Categories:");
            for(String category : categories) {
                System.out.println(category);
            }

            String searchCategory = "Electronics";
            System.out.println("\nCategory Exists: " + categories.contains(searchCategory));

            categories.add("Books");
            System.out.println("\nAfter Adding Books:");
            System.out.println(categories);

            categories.remove("Fashion");
            System.out.println("\nAfter Removing Fashion:");
            System.out.println(categories);

            System.out.println("\nTotal Unique Categories: " + categories.size());

            con.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}