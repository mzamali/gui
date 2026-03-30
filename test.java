package src;
import java.sql.*;
public class test {
    public static void main (String[]args) {
        String url = "jdbc:mysql://localhost:3306/gui_db";
        String user = "root";
        String password= "Frankie@3153";

        try(Connection conn = DriverManager.getConnection(url,user,password)) {

            System.out.println("Connected succefully");
            System.out.println("connected to " + conn.getCatalog());
        }catch(SQLException e) {
            System.out.println("connection failed");
             System.out.println("error found" + e.getMessage());
              System.out.println("error code" + e.getErrorCode());
        }


    }
}
