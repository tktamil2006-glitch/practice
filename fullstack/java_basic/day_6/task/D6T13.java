
import java.sql.*;
import java.util.Scanner;

public class D6T13 {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    
    String url="jdbc:mysql://localhost:3306/day6";
    String name="root";
    String password="example-password";

    try{

      Connection con =DriverManager.getConnection(url,name,password);

      System.out.println("Enter the Maximum Prize :");
      int maxprice=sc.nextInt();

      System.out.println("Enter The Minimum Prize :");
      int minprice=sc.nextInt();

      String query="select product_name,price from products where price between ? and ?";
      PreparedStatement ps=con.prepareStatement(query);

      ps.setInt(1,minprice);
      ps.setInt(2, maxprice);

      ResultSet rs=ps.executeQuery();
      boolean found=false;
      
      while(rs.next()){
        found=true;

        System.out.println(
          rs.getString("product_name")+" "+
          rs.getDouble("price")
        );
      }
      if(!found){
         System.out.println("No products available in this price range");
      }

      rs.close();
ps.close();
con.close();
sc.close();




    }catch(Exception e){
      System.out.println(e);
    }
  }
}