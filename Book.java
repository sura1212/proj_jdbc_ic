import java.sql.*;
import java.util.*;

public class Book {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_data";
        String userName = "root";
        String password = "admin@123456";

        try {

            Connection con = DriverManager.getConnection(url, userName, password);
            System.out.println("Database Connected");

            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
                System.out.println("1. Add New Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book By ID");
                System.out.println("4. Search Book By Author");
                System.out.println("5. Display Books By Category");
                System.out.println("6. Update Available Copies");
                System.out.println("7. Display Books With Zero Copies");
                System.out.println("8. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Book ID: ");
                        int bookId = sc.nextInt();

                        System.out.print("Enter Book Name: ");
                        String bookName = sc.next();

                        System.out.print("Enter Author Name: ");
                        String author = sc.next();

                        System.out.print("Enter Category: ");
                        String category = sc.next();

                        System.out.print("Enter Available Copies: ");
                        int copies = sc.nextInt();

                        String insertQuery =
                                "INSERT INTO books VALUES(?,?,?,?,?)";

                        PreparedStatement ps1 =
                                con.prepareStatement(insertQuery);

                        ps1.setInt(1, bookId);
                        ps1.setString(2, bookName);
                        ps1.setString(3, author);
                        ps1.setString(4, category);
                        ps1.setInt(5, copies);

                        ps1.executeUpdate();

                        System.out.println("Book Added Successfully");
                        break;

                    case 2:

                        String displayQuery =
                                "SELECT * FROM books";

                        PreparedStatement ps2 =
                                con.prepareStatement(displayQuery);

                        ResultSet rs1 = ps2.executeQuery();

                        while (rs1.next()) {

                            System.out.println(
                                    rs1.getInt("book_id") + " | " +
                                    rs1.getString("book_name") + " | " +
                                    rs1.getString("author") + " | " +
                                    rs1.getString("category") + " | " +
                                    rs1.getInt("available_copies"));
                        }

                        break;

                    case 3:

                        System.out.print("Enter Book ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery =
                                "SELECT * FROM books WHERE book_id=?";

                        PreparedStatement ps3 =
                                con.prepareStatement(searchQuery);

                        ps3.setInt(1, searchId);

                        ResultSet rs2 = ps3.executeQuery();

                        if (rs2.next()) {

                            System.out.println(
                                    rs2.getInt("book_id") + " | " +
                                    rs2.getString("book_name") + " | " +
                                    rs2.getString("author") + " | " +
                                    rs2.getString("category") + " | " +
                                    rs2.getInt("available_copies"));

                        } else {

                            System.out.println("Book Not Found");
                        }

                        break;

                    case 4:

                        System.out.print("Enter Author Name: ");
                        String authorName = sc.next();

                        String authorQuery =
                                "SELECT * FROM books WHERE author=?";

                        PreparedStatement ps4 =
                                con.prepareStatement(authorQuery);

                        ps4.setString(1, authorName);

                        ResultSet rs3 = ps4.executeQuery();

                        boolean foundAuthor = false;

                        while (rs3.next()) {

                            foundAuthor = true;

                            System.out.println(
                                    rs3.getInt("book_id") + " | " +
                                    rs3.getString("book_name") + " | " +
                                    rs3.getString("author"));
                        }

                        if (!foundAuthor) {
                            System.out.println("No Books Found");
                        }

                        break;

                    case 5:

                        System.out.print("Enter Category: ");
                        String categoryName = sc.next();

                        String categoryQuery =
                                "SELECT * FROM books WHERE category=?";

                        PreparedStatement ps5 =
                                con.prepareStatement(categoryQuery);

                        ps5.setString(1, categoryName);

                        ResultSet rs4 = ps5.executeQuery();

                        boolean foundCategory = false;

                        while (rs4.next()) {

                            foundCategory = true;

                            System.out.println(
                                    rs4.getInt("book_id") + " | " +
                                    rs4.getString("book_name") + " | " +
                                    rs4.getString("author"));
                        }

                        if (!foundCategory) {
                            System.out.println("No Books Found");
                        }

                        break;

                    case 6:

                        System.out.print("Enter Book ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Available Copies: ");
                        int newCopies = sc.nextInt();

                        String updateQuery =
                                "UPDATE books SET available_copies=? WHERE book_id=?";

                        PreparedStatement ps6 =
                                con.prepareStatement(updateQuery);

                        ps6.setInt(1, newCopies);
                        ps6.setInt(2, updateId);

                        int rows = ps6.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Copies Updated Successfully");
                        } else {
                            System.out.println("Book Not Found");
                        }

                        break;

                    case 7:

                        String zeroQuery =
                                "SELECT * FROM books WHERE available_copies=0";

                        PreparedStatement ps7 =
                                con.prepareStatement(zeroQuery);

                        ResultSet rs5 = ps7.executeQuery();

                        boolean foundZero = false;

                        while (rs5.next()) {

                            foundZero = true;

                            System.out.println(
                                    rs5.getInt("book_id") + " | " +
                                    rs5.getString("book_name") + " | " +
                                    rs5.getString("author"));
                        }

                        if (!foundZero) {
                            System.out.println("No Books With Zero Copies");
                        }

                        break;

                    case 8:

                        System.out.println("Application Closed");
                        con.close();
                        sc.close();
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");
                }
            }

        } catch (Exception e) {

            System.out.println("Error: " + e);
        }
    }
}