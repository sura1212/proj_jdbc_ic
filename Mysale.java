import java.sql.*;
import java.util.Scanner;

public class Mysale {

    static final String URL = "jdbc:mysql://localhost:3306/ecommerce_db";
    static final String USER = "root";
    static final String PASSWORD = "admin@123456";

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            Scanner sc = new Scanner(System.in);

            System.out.println("----- ALL SALES RECORDS -----");

            String query1 = "SELECT * FROM sales";
            Statement st1 = con.createStatement();
            ResultSet rs1 = st1.executeQuery(query1);

            while (rs1.next()) {
                System.out.println(
                        rs1.getInt("sale_id") + " " +
                        rs1.getString("product_name") + " " +
                        rs1.getInt("quantity") + " " +
                        rs1.getDouble("sales_amount") + " " +
                        rs1.getDate("sale_date"));
            }

            System.out.println("\n----- TOTAL REVENUE -----");

            String query2 = "SELECT SUM(sales_amount) AS revenue FROM sales";
            Statement st2 = con.createStatement();
            ResultSet rs2 = st2.executeQuery(query2);

            if (rs2.next()) {
                System.out.println("Total Revenue = " +
                        rs2.getDouble("revenue"));
            }

            System.out.println("\n----- AVERAGE SALES AMOUNT -----");

            String query3 = "SELECT AVG(sales_amount) AS avg_sales FROM sales";
            Statement st3 = con.createStatement();
            ResultSet rs3 = st3.executeQuery(query3);

            if (rs3.next()) {
                System.out.println("Average Sales = " +
                        rs3.getDouble("avg_sales"));
            }

            System.out.println("\n----- HIGHEST SALES AMOUNT -----");

            String query4 = "SELECT MAX(sales_amount) AS highest_sale FROM sales";
            Statement st4 = con.createStatement();
            ResultSet rs4 = st4.executeQuery(query4);

            if (rs4.next()) {
                System.out.println("Highest Sale = " +
                        rs4.getDouble("highest_sale"));
            }

            System.out.println("\n----- LOWEST SALES AMOUNT -----");

            String query5 = "SELECT MIN(sales_amount) AS lowest_sale FROM sales";
            Statement st5 = con.createStatement();
            ResultSet rs5 = st5.executeQuery(query5);

            if (rs5.next()) {
                System.out.println("Lowest Sale = " +
                        rs5.getDouble("lowest_sale"));
            }

            System.out.println("\n----- TOTAL TRANSACTIONS -----");

            String query6 = "SELECT COUNT(*) AS total_transactions FROM sales";
            Statement st6 = con.createStatement();
            ResultSet rs6 = st6.executeQuery(query6);

            if (rs6.next()) {
                System.out.println("Total Transactions = " +
                        rs6.getInt("total_transactions"));
            }

            System.out.print("\nEnter Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            String query7 = "SELECT * FROM sales WHERE sale_date = ?";

            PreparedStatement ps = con.prepareStatement(query7);
            ps.setString(1, date);

            ResultSet rs7 = ps.executeQuery();

            System.out.println("\n----- SALES ON " + date + " -----");

            boolean found = false;

            while (rs7.next()) {
                found = true;

                System.out.println(
                        rs7.getInt("sale_id") + " " +
                        rs7.getString("product_name") + " " +
                        rs7.getDouble("sales_amount"));
            }

            if (!found) {
                System.out.println("No sales records found on this date.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}