package practice;

import dbconect.Db_connect;
import practice.dbconect.Db_connect;
public class Main {
    public static void main(String[] args) {
        try{
            Db_connect.DBC();
        }
        catch(Exception e){
            System.out.println(e);
        }
       
    }
}
