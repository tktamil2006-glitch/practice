package practice.dbconect;

import java.sql.Connection;
import java.sql.DriverManager;

public class Db_connect {
    public static void DBC() throws Exception{
        Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/students","root","example-password");
        System.out.println("connction...........!");
    }
}
