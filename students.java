import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class students {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/student_data";
        String username="root";
        String password="admin@123456";
        try {
            Connection con=DriverManager.getConnection(url, username,password);
            System.out.println("database is connection");
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the id:");
            int id=sc.nextInt();
            System.out.println("enter the name");
            String name=sc.next();
            System.out.println("enter the age");
            int age=sc.nextInt();
            System.out.println("enter the dep");
            String dep=sc.next();
            System.out.println("enter the email");
            String email=sc.next();
            String que=" insert into students values (?,?,?,?,?)";
           
            

            PreparedStatement per = con.prepareStatement(que);

            per.setInt(1, id);
            per.setString(2, name);
            per.setInt(3, age);
            per.setString(4, dep);
            per.setString(5, email);

             per.executeUpdate();
        } catch (Exception e) {
            System.out.println("error !!!!"+e);
        }
    }
    
}
