import java.sql.*;
import java.util.Scanner;

public class orders {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_data";
        String userName = "root";
        String password = "admin@123456";

        try {

            Connection con = DriverManager.getConnection(url, userName, password);
            System.out.println("Database Connected");

            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.println("\n===== ORDER MANAGEMENT SYSTEM =====");
                System.out.println("1. Insert New Order");
                System.out.println("2. Display All Orders");
                System.out.println("3. Search Order By ID");
                System.out.println("4. Display Orders By Customer");
                System.out.println("5. Update Order Status");
                System.out.println("6. Display Pending Orders");
                System.out.println("7. Delete Cancelled Order");
                System.out.println("8. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Order ID: ");
                        int orderId = sc.nextInt();

                        System.out.print("Enter Customer Name: ");
                        String customerName = sc.next();

                        System.out.print("Enter Product Name: ");
                        String productName = sc.next();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        System.out.print("Enter Total Amount: ");
                        double totalAmount = sc.nextDouble();

                        System.out.print("Enter Order Status: ");
                        String orderStatus = sc.next();

                        String insertQuery =
                                "INSERT INTO orders VALUES(?,?,?,?,?,?)";

                        PreparedStatement ps1 =
                                con.prepareStatement(insertQuery);

                        ps1.setInt(1, orderId);
                        ps1.setString(2, customerName);
                        ps1.setString(3, productName);
                        ps1.setInt(4, quantity);
                        ps1.setDouble(5, totalAmount);
                        ps1.setString(6, orderStatus);

                        ps1.executeUpdate();

                        System.out.println("Order Inserted Successfully");
                        break;

                    case 2:

                        String displayQuery = "SELECT * FROM orders";

                        PreparedStatement ps2 =
                                con.prepareStatement(displayQuery);

                        ResultSet rs1 = ps2.executeQuery();

                        while (rs1.next()) {

                            System.out.println(
                                    rs1.getInt("order_id") + " | " +
                                    rs1.getString("customer_name") + " | " +
                                    rs1.getString("product_name") + " | " +
                                    rs1.getInt("quantity") + " | " +
                                    rs1.getDouble("total_amount") + " | " +
                                    rs1.getString("order_status"));
                        }

                        break;

                    case 3:

                        System.out.print("Enter Order ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery =
                                "SELECT * FROM orders WHERE order_id=?";

                        PreparedStatement ps3 =
                                con.prepareStatement(searchQuery);

                        ps3.setInt(1, searchId);

                        ResultSet rs2 = ps3.executeQuery();

                        if (rs2.next()) {

                            System.out.println(
                                    rs2.getInt("order_id") + " | " +
                                    rs2.getString("customer_name") + " | " +
                                    rs2.getString("product_name") + " | " +
                                    rs2.getInt("quantity") + " | " +
                                    rs2.getDouble("total_amount") + " | " +
                                    rs2.getString("order_status"));
                        } else {

                            System.out.println("Order Not Found");
                        }

                        break;

                    case 4:

                        System.out.print("Enter Customer Name: ");
                        String customer = sc.next();

                        String customerQuery =
                                "SELECT * FROM orders WHERE customer_name=?";

                        PreparedStatement ps4 =
                                con.prepareStatement(customerQuery);

                        ps4.setString(1, customer);

                        ResultSet rs3 = ps4.executeQuery();

                        boolean found = false;

                        while (rs3.next()) {

                            found = true;

                            System.out.println(
                                    rs3.getInt("order_id") + " | " +
                                    rs3.getString("customer_name") + " | " +
                                    rs3.getString("product_name") + " | " +
                                    rs3.getInt("quantity") + " | " +
                                    rs3.getDouble("total_amount") + " | " +
                                    rs3.getString("order_status"));
                        }

                        if (!found) {
                            System.out.println("No Orders Found");
                        }

                        break;

                    case 5:

                        System.out.print("Enter Order ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Status: ");
                        String newStatus = sc.next();

                        String updateQuery =
                                "UPDATE orders SET order_status=? WHERE order_id=?";

                        PreparedStatement ps5 =
                                con.prepareStatement(updateQuery);

                        ps5.setString(1, newStatus);
                        ps5.setInt(2, updateId);

                        int rows = ps5.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Order Status Updated");
                        } else {
                            System.out.println("Order Not Found");
                        }

                        break;

                    case 6:

                        String pendingQuery =
                                "SELECT * FROM orders WHERE order_status='Pending'";

                        PreparedStatement ps6 =
                                con.prepareStatement(pendingQuery);

                        ResultSet rs4 = ps6.executeQuery();

                        while (rs4.next()) {

                            System.out.println(
                                    rs4.getInt("order_id") + " | " +
                                    rs4.getString("customer_name") + " | " +
                                    rs4.getString("product_name") + " | " +
                                    rs4.getInt("quantity") + " | " +
                                    rs4.getDouble("total_amount"));
                        }

                        break;

                    case 7:

                        System.out.print("Enter Cancelled Order ID: ");
                        int deleteId = sc.nextInt();

                        String deleteQuery =
                                "DELETE FROM orders WHERE order_id=?";

                        PreparedStatement ps7 =
                                con.prepareStatement(deleteQuery);

                        ps7.setInt(1, deleteId);

                        int deletedRows = ps7.executeUpdate();

                        if (deletedRows > 0) {
                            System.out.println("Order Deleted Successfully");
                        } else {
                            System.out.println("Order Not Found");
                        }

                        break;

                    case 8:

                        System.out.println("Program Closed");
                        con.close();
                        sc.close();
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");
                }
            }

        } catch (Exception e) {

            System.out.println("Error !!!! " + e);
        }
    }
}