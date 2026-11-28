import java.sql.*;
import java.util.Scanner;

public class ProductPriceRange {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/ecommerce_db";
        String user = "root";
        String password = "admin@123456";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Minimum Price: ");
            double minPrice = sc.nextDouble();

            System.out.print("Enter Maximum Price: ");
            double maxPrice = sc.nextDouble();

            String query = "SELECT product_name, price FROM product WHERE price BETWEEN ? AND ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, minPrice);
            ps.setDouble(2, maxPrice);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\nProducts Available:");

            while (rs.next()) {
                found = true;

                System.out.println(
                        "Product Name: " + rs.getString("product_name")
                        + " | Price: " + rs.getDouble("price"));
            }

            if (!found) {
                System.out.println("No products available in this price range.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}