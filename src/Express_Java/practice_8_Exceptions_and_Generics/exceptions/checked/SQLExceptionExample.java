package Express_Java.practice_8_Exceptions_and_Generics.exceptions.checked;

import java.sql.*;
import java.sql.DriverManager;
import java.util.*;

public class SQLExceptionExample {
    public static void main(String[] args){
        Connection conn = null;
        try{
            conn = DriverManager.getConnection("jdbc:mysql://localhost/testdb","username","password");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users;");

            while(rs.next()){
                System.out.println("User: " + rs.getString("username"));
            }
        }catch (SQLException e){
            System.err.println("SQL Error: " + e.getMessage());
        }finally{
            try{
                if(conn!= null){
                    conn.close();
                }
            }catch(SQLException e){
                System.err.println("Error Closing Connection: " + e.getMessage());
            }
        }
    }
}
