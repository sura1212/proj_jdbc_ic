import java.sql.*;
import java.util.Scanner;

public class StudentMarks {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/student_data";
        String userName = "root";
        String password = "admin@123456";

        try {
            Connection con = DriverManager.getConnection(url, userName, password);
            System.out.println("Database Connected");

            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.println("\n1. Insert Marks");
                System.out.println("2. Display All Marks");
                System.out.println("3. Search By Student ID");
                System.out.println("4. Display Marks > 80");
                System.out.println("5. Display Failed Students");
                System.out.println("6. Update Marks");
                System.out.println("7. Highest Marks");
                System.out.println("8. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Mark ID: ");
                        int markId = sc.nextInt();

                        System.out.print("Enter Student ID: ");
                        int studentId = sc.nextInt();

                        System.out.print("Enter Subject: ");
                        String subject = sc.next();

                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();

                        String result = (marks >= 35) ? "PASS" : "FAIL";

                        String insert =
                                "INSERT INTO student_marks VALUES(?,?,?,?,?)";

                        PreparedStatement ps1 =
                                con.prepareStatement(insert);

                        ps1.setInt(1, markId);
                        ps1.setInt(2, studentId);
                        ps1.setString(3, subject);
                        ps1.setInt(4, marks);
                        ps1.setString(5, result);

                        ps1.executeUpdate();

                        System.out.println("Record Inserted");
                        break;

                    case 2:

                        String display =
                                "SELECT * FROM student_marks";

                        PreparedStatement ps2 =
                                con.prepareStatement(display);

                        ResultSet rs1 = ps2.executeQuery();

                        while (rs1.next()) {

                            System.out.println(
                                    rs1.getInt("mark_id") + " " +
                                    rs1.getInt("student_id") + " " +
                                    rs1.getString("subject") + " " +
                                    rs1.getInt("marks") + " " +
                                    rs1.getString("result"));
                        }
                        break;

                    case 3:

                        System.out.print("Enter Student ID: ");
                        int sid = sc.nextInt();

                        String search =
                                "SELECT * FROM student_marks WHERE student_id=?";

                        PreparedStatement ps3 =
                                con.prepareStatement(search);

                        ps3.setInt(1, sid);

                        ResultSet rs2 = ps3.executeQuery();

                        if (rs2.next()) {

                            System.out.println(
                                    rs2.getInt("mark_id") + " " +
                                    rs2.getInt("student_id") + " " +
                                    rs2.getString("subject") + " " +
                                    rs2.getInt("marks") + " " +
                                    rs2.getString("result"));
                        } else {
                            System.out.println("Student Not Found");
                        }

                        break;

                    case 4:

                        String top =
                                "SELECT * FROM student_marks WHERE marks > 80";

                        PreparedStatement ps4 =
                                con.prepareStatement(top);

                        ResultSet rs3 = ps4.executeQuery();

                        while (rs3.next()) {

                            System.out.println(
                                    rs3.getInt("student_id") + " " +
                                    rs3.getString("subject") + " " +
                                    rs3.getInt("marks"));
                        }

                        break;

                    case 5:

                        String fail =
                                "SELECT * FROM student_marks WHERE marks < 35";

                        PreparedStatement ps5 =
                                con.prepareStatement(fail);

                        ResultSet rs4 = ps5.executeQuery();

                        while (rs4.next()) {

                            System.out.println(
                                    rs4.getInt("student_id") + " " +
                                    rs4.getString("subject") + " " +
                                    rs4.getInt("marks"));
                        }

                        break;

                    case 6:

                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();

                        String newResult =
                                (newMarks >= 35) ? "PASS" : "FAIL";

                        String update =
                                "UPDATE student_marks SET marks=?, result=? WHERE student_id=?";

                        PreparedStatement ps6 =
                                con.prepareStatement(update);

                        ps6.setInt(1, newMarks);
                        ps6.setString(2, newResult);
                        ps6.setInt(3, updateId);

                        int rows = ps6.executeUpdate();

                        if (rows > 0) {
                            System.out.println("Updated Successfully");
                        } else {
                            System.out.println("Student Not Found");
                        }

                        break;

                    case 7:

                        String highest =
                                "SELECT MAX(marks) AS highest_marks FROM student_marks";

                        PreparedStatement ps7 =
                                con.prepareStatement(highest);

                        ResultSet rs5 = ps7.executeQuery();

                        if (rs5.next()) {
                            System.out.println(
                                    "Highest Marks : " +
                                            rs5.getInt("highest_marks"));
                        }

                        break;

                    case 8:
                        System.out.println("Program Ended");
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