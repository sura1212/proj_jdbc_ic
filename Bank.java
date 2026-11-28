import java.sql.*;
import java.util.Scanner;

public class Bank {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_data";
        String userName = "root";
        String password = "admin@123456";

        try {

            Connection con =
                    DriverManager.getConnection(url, userName, password);

            System.out.println("Database Connected");

            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.println("\n1. Create Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Display Balance");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Account ID: ");
                        int accountId = sc.nextInt();

                        System.out.print("Enter Customer Name: ");
                        String customerName = sc.next();

                        System.out.print("Enter Account Type: ");
                        String accountType = sc.next();

                        System.out.print("Enter Balance: ");
                        double balance = sc.nextDouble();

                        String insert =
                                "INSERT INTO bank_accounts VALUES(?,?,?,?)";

                        PreparedStatement ps1 =
                                con.prepareStatement(insert);

                        ps1.setInt(1, accountId);
                        ps1.setString(2, customerName);
                        ps1.setString(3, accountType);
                        ps1.setDouble(4, balance);

                        ps1.executeUpdate();

                        System.out.println("Account Created Successfully");
                        break;

                    case 2:

                        String display =
                                "SELECT * FROM bank_accounts";

                        PreparedStatement ps2 =
                                con.prepareStatement(display);

                        ResultSet rs1 = ps2.executeQuery();

                        while (rs1.next()) {

                            System.out.println(
                                    rs1.getInt("account_id") + " " +
                                    rs1.getString("customer_name") + " " +
                                    rs1.getString("account_type") + " " +
                                    rs1.getDouble("balance"));
                        }

                        break;

                    case 3:

                        System.out.print("Enter Account ID: ");
                        int searchId = sc.nextInt();

                        String search =
                                "SELECT * FROM bank_accounts WHERE account_id=?";

                        PreparedStatement ps3 =
                                con.prepareStatement(search);

                        ps3.setInt(1, searchId);

                        ResultSet rs2 = ps3.executeQuery();

                        if (rs2.next()) {

                            System.out.println(
                                    rs2.getInt("account_id") + " " +
                                    rs2.getString("customer_name") + " " +
                                    rs2.getString("account_type") + " " +
                                    rs2.getDouble("balance"));
                        } else {
                            System.out.println("Account Not Found");
                        }

                        break;

                    case 4:

                        System.out.print("Enter Account ID: ");
                        int depositId = sc.nextInt();

                        System.out.print("Enter Deposit Amount: ");
                        double deposit = sc.nextDouble();

                        String select1 =
                                "SELECT balance FROM bank_accounts WHERE account_id=?";

                        PreparedStatement ps4 =
                                con.prepareStatement(select1);

                        ps4.setInt(1, depositId);

                        ResultSet rs3 = ps4.executeQuery();

                        if (rs3.next()) {

                            double bal = rs3.getDouble("balance");
                            bal += deposit;

                            String update =
                                    "UPDATE bank_accounts SET balance=? WHERE account_id=?";

                            PreparedStatement ps5 =
                                    con.prepareStatement(update);

                            ps5.setDouble(1, bal);
                            ps5.setInt(2, depositId);

                            ps5.executeUpdate();

                            System.out.println("Deposit Successful");
                            System.out.println("Updated Balance : " + bal);
                        } else {
                            System.out.println("Account Not Found");
                        }

                        break;

                    case 5:

                        System.out.print("Enter Account ID: ");
                        int withdrawId = sc.nextInt();

                        System.out.print("Enter Withdraw Amount: ");
                        double withdraw = sc.nextDouble();

                        String select2 =
                                "SELECT balance FROM bank_accounts WHERE account_id=?";

                        PreparedStatement ps6 =
                                con.prepareStatement(select2);

                        ps6.setInt(1, withdrawId);

                        ResultSet rs4 = ps6.executeQuery();

                        if (rs4.next()) {

                            double bal = rs4.getDouble("balance");

                            if (withdraw > bal) {

                                System.out.println(
                                        "Insufficient Balance");
                            } else {

                                bal -= withdraw;

                                String update =
                                        "UPDATE bank_accounts SET balance=? WHERE account_id=?";

                                PreparedStatement ps7 =
                                        con.prepareStatement(update);

                                ps7.setDouble(1, bal);
                                ps7.setInt(2, withdrawId);

                                ps7.executeUpdate();

                                System.out.println(
                                        "Withdrawal Successful");
                                System.out.println(
                                        "Updated Balance : " + bal);
                            }
                        } else {
                            System.out.println("Account Not Found");
                        }

                        break;

                    case 6:

                        System.out.print("Enter Account ID: ");
                        int id = sc.nextInt();

                        String balanceQuery =
                                "SELECT balance FROM bank_accounts WHERE account_id=?";

                        PreparedStatement ps8 =
                                con.prepareStatement(balanceQuery);

                        ps8.setInt(1, id);

                        ResultSet rs5 = ps8.executeQuery();

                        if (rs5.next()) {
                            System.out.println(
                                    "Current Balance : " +
                                    rs5.getDouble("balance"));
                        } else {
                            System.out.println("Account Not Found");
                        }

                        break;

                    case 7:

                        System.out.println("Thank You");
                        con.close();
                        sc.close();
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");
                }
            }

        } catch (Exception e) {
            System.out.println("Error !!! " + e);
        }
    }
}