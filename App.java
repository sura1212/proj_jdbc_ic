import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        //url
        String url="jdbc:mysql://localhost:3306/stude_ds";
        //username
        String username="root";
        // password
        String password="admin@123456";
         //establish connection
        try {
             Connection con=DriverManager.getConnection(url, username, password);
             System.out.println("database connected !!!!");
             Scanner str=new Scanner(System.in);
             System.out.println("ether the id:");
             int id=str.nextInt();
             System.out.println("enter the name");

             String name=str.next();
             System.out.println("enter the dep");
             String dep=str.next();
             System.out.println("enter the age");
             int age=str.nextInt();

             String query="insert into stusents values (?,?,?,?)";


           PreparedStatement ps=con.prepareStatement(query);
           ps.setInt(1, id);
           ps.setString(2, name);
           ps.setString(3, dep);
           ps.setInt(4,age);
           ps.executeUpdate();
         
            
        } catch (Exception e) {
            System.out.println("error !!!!" + e);
        }
       
        

        
    }
    
}
