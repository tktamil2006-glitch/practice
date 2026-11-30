import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Task11 {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/students";
        String userName="root";
        String password="example-password";
        try{
            Connection con= DriverManager.getConnection(url,userName,password);
            String str= "select * from students";
            PreparedStatement ps= con.prepareStatement(str);
            ResultSet rs= ps.executeQuery();
            while(rs.next()){
               System.out.println(); 
            }
        }
    }
    
}
