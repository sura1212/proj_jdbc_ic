import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class products {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/student_data";
        String userName="root";
        String password="admin@123456";
        try {
            Connection con= DriverManager.getConnection(url,userName, password );
            System.out.println("connection");
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the id");
            int id=sc.nextInt();
            System.out.println("enter the name");
            String name=sc.next();
            System.out.println("enter the category");
            String category=sc.next();
            System.out.println("enter the price");
            double price=sc.nextDouble();
            System.out.println("enter stock_quantity");
            int stock_quantity=sc.nextInt();
            String que="insert into products values(?,?,?,?,?)";
            PreparedStatement pre=con.prepareStatement(que);
            pre.setInt(1,id);
            pre.setString(2,name);
            pre.setString(3,category);
            pre.setDouble(4, price);
            pre.setInt(5, stock_quantity);
           pre.executeUpdate();
            String que1 = "SELECT product_id FROM products";
            PreparedStatement pre1 = con.prepareStatement(que1);
            String que2="SELECT * FROM products WHERE category = ?";
             PreparedStatement pre2 = con.prepareStatement(que2);


        } catch (Exception e) {
            System.out.println("error!!!"+e);
            
        }
        
    }
    
}
