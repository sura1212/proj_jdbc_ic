import java.sql.*;
import java.util.Scanner;

public class ElectricityBillManagement {

    static final String URL = "jdbc:mysql://localhost:3306/electricity_board";
    static final String USER = "root";
    static final String PASSWORD = "admin@123456";

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {
                System.out.println("\n----- Electricity Bill Management -----");
                System.out.println("1. Insert Bill");
                System.out.println("2. Display All Bills");
                System.out.println("3. Search Bill by ID");
                System.out.println("4. Display Unpaid Bills");
                System.out.println("5. Customers Consumed More Than 200 Units");
                System.out.println("6. Update Payment Status");
                System.out.println("7. Total Amount of Unpaid Bills");
                System.out.println("8. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        insertBill();
                        break;
                    case 2:
                        displayBills();
                        break;
                    case 3:
                        searchBill();
                        break;
                    case 4:
                        displayUnpaidBills();
                        break;
                    case 5:
                        displayHighConsumption();
                        break;
                    case 6:
                        updatePaymentStatus();
                        break;
                    case 7:
                        totalUnpaidAmount();
                        break;
                    case 8:
                        System.out.println("Thank You!");
                        con.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void insertBill() throws SQLException {
        System.out.print("Enter Bill ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Payment Status (PAID/UNPAID): ");
        String status = sc.nextLine();

        String query = "INSERT INTO electricity_bills VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, units);
        ps.setDouble(4, amount);
        ps.setString(5, status);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Bill Inserted Successfully!");
    }

    static void displayBills() throws SQLException {
        String query = "SELECT * FROM electricity_bills";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println(
                    rs.getInt("bill_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getInt("units_consumed") + " " +
                    rs.getDouble("amount") + " " +
                    rs.getString("payment_status"));
        }
    }

    static void searchBill() throws SQLException {
        System.out.print("Enter Bill ID: ");
        int id = sc.nextInt();

        String query = "SELECT * FROM electricity_bills WHERE bill_id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Bill ID: " + rs.getInt("bill_id"));
            System.out.println("Customer Name: " + rs.getString("customer_name"));
            System.out.println("Units: " + rs.getInt("units_consumed"));
            System.out.println("Amount: " + rs.getDouble("amount"));
            System.out.println("Status: " + rs.getString("payment_status"));
        } else {
            System.out.println("Bill Not Found!");
        }
    }

    static void displayUnpaidBills() throws SQLException {
        String query = "SELECT * FROM electricity_bills WHERE payment_status='UNPAID'";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println(
                    rs.getInt("bill_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getDouble("amount"));
        }
    }

    static void displayHighConsumption() throws SQLException {
        String query = "SELECT * FROM electricity_bills WHERE units_consumed > 200";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println(
                    rs.getString("customer_name") +
                    " - Units: " +
                    rs.getInt("units_consumed"));
        }
    }

    static void updatePaymentStatus() throws SQLException {
        System.out.print("Enter Bill ID: ");
        int id = sc.nextInt();

        String query = "UPDATE electricity_bills SET payment_status='PAID' WHERE bill_id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Payment Status Updated Successfully!");
        else
            System.out.println("Bill Not Found!");
    }

    static void totalUnpaidAmount() throws SQLException {
        String query = "SELECT SUM(amount) AS total FROM electricity_bills WHERE payment_status='UNPAID'";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        if (rs.next()) {
            System.out.println("Total Unpaid Amount: " + rs.getDouble("total"));
        }
    }
}