import java.sql.*;
import java.util.Scanner;

public class UserLoginSystem {

    static final String URL = "jdbc:mysql://localhost:3306/ecommerce_db";
    static final String USER = "root";
    static final String PASSWORD = "admin@123456";

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {

                System.out.println("\n----- User Login System -----");
                System.out.println("1. Register User");
                System.out.println("2. Login");
                System.out.println("3. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        registerUser();
                        break;

                    case 2:
                        loginUser();
                        break;

                    case 3:
                        con.close();
                        System.out.println("Thank You!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void registerUser() throws SQLException {

        System.out.print("Enter User ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        String query =
                "INSERT INTO users(user_id, username, password, email) VALUES(?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);
        ps.setString(2, username);
        ps.setString(3, password);
        ps.setString(4, email);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("User Registered Successfully");
        }
    }

    static void loginUser() throws SQLException {

        sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        String query =
                "SELECT * FROM users WHERE username=? AND password=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Login Successful!");
            System.out.println("Welcome " + rs.getString("username"));
        } else {
            System.out.println("Invalid Username or Password");
        }
    }
}