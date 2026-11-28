import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class customers {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/student_data";
        String userName="root";
        String password="admin@123456";
        try {
            Connection con= DriverManager.getConnection(url,userName, password );
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the id");
            int id=sc.nextInt();
            System.out.println("enter the name");
            String name=sc.next();
            System.out.println("enter email");
            String email=sc.next();
            System.out.println("enter the  phone");
            String  phone=sc.next();
            System.out.println("enter the city ");
            String city=sc.next();
            String query = "INSERT INTO customers VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);
        

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, email);
        ps.setString(4, phone);
        ps.setString(5, city);
       
       
         ps.executeUpdate();
        String que1 = "SELECT  FROM customer_id";
        PreparedStatement pre1 = con.prepareStatement(que1);
        String que2 = "SELECT customer_name, phone FROM customer";
        PreparedStatement pre2 = con.prepareStatement(que2);
         String que3 = "SELECT customer_name, city FROM customer";
        PreparedStatement pre3 = con.prepareStatement(que3);
        
        

    }
    catch (Exception e) {
            System.out.println("error!!!"+e);
            
        }
    
}
}
