import java.sql.*;
import java.sql.DriverManager;

public class App{
    public static void main(String[] args) {
        String url= "jdbc:mysql://localhost:3306/students";
        
        String username="root";
        String password="example-password";
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("connected ................!");
            String query="INSERT INTO STUDENT values(101,'dinesh','cse',24)";
            Statement st=con.createStatement();
            st.executeUpdate(query);

        }
        catch(Exception e){
            System.out.println("ERROR>>>>>>>...........?");
        }

    }
}