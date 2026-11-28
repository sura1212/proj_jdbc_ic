import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class employees {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/student_data";
        String username="root";
        String password="admin@123456";
        try {
            Connection con=DriverManager.getConnection(url, username, password);
            System.out.println("databse connection");
            Scanner scr=new Scanner(System.in);
            System.out.println("enter in id");
            int id=scr.nextInt();
            System.out.println("enter the name");
            String name=scr.next();
            System.out.println("enter the designation");
            String designation=scr.next();
            System.out.println("enter the salary");
            double salary=scr.nextDouble();
            System.out.println("enter the dep");
            String dep=scr.next();
            String que="insert into employees values(?,?,?,?,?)";
            PreparedStatement per=con.prepareStatement(que);
            per.setInt(1, id);
            per.setString(2, name);
            per.setString(3, designation);
            per.setDouble(4,salary);
            per.setString(5, dep);
            per.executeUpdate();

        } catch (Exception e) {
            System.out.println("error !!!"+e);
        }
    }
    
}
