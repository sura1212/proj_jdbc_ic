import java.sql.*;
import java.util.Scanner;

public class AttendanceManagement {

    static final String URL = "jdbc:mysql://localhost:3306/ecommerce_db";
    static final String USER = "root";
    static final String PASSWORD = "admin@123456";

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {

                System.out.println("\n----- Attendance Management System -----");
                System.out.println("1. Insert Attendance");
                System.out.println("2. Display All Records");
                System.out.println("3. Search Attendance By Student ID");
                System.out.println("4. Calculate Attendance Percentage");
                System.out.println("5. Update Attendance After New Class");
                System.out.println("6. Display Students Below 75%");
                System.out.println("7. Display Students Above 90%");
                System.out.println("8. Exit");

                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        insertAttendance();
                        break;
                    case 2:
                        displayAllRecords();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        calculateAttendancePercentage();
                        break;
                    case 5:
                        updateAttendance();
                        break;
                    case 6:
                        displayBelow75();
                        break;
                    case 7:
                        displayAbove90();
                        break;
                    case 8:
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

    static void insertAttendance() throws SQLException {

        System.out.print("Attendance ID: ");
        int aid = sc.nextInt();

        System.out.print("Student ID: ");
        int sid = sc.nextInt();
        sc.nextLine();

        System.out.print("Student Name: ");
        String name = sc.nextLine();

        System.out.print("Total Classes: ");
        int total = sc.nextInt();

        System.out.print("Attended Classes: ");
        int attended = sc.nextInt();

        double percentage = ((double) attended / total) * 100;

        String query =
                "INSERT INTO attendance VALUES(?,?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, aid);
        ps.setInt(2, sid);
        ps.setString(3, name);
        ps.setInt(4, total);
        ps.setInt(5, attended);
        ps.setDouble(6, percentage);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Attendance Added Successfully");
    }

    static void displayAllRecords() throws SQLException {

        String query = "SELECT * FROM attendance";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println(
                rs.getInt("attendance_id") + " " +
                rs.getInt("student_id") + " " +
                rs.getString("student_name") + " " +
                rs.getInt("total_classes") + " " +
                rs.getInt("attended_classes") + " " +
                rs.getDouble("attendance_percentage")
            );
        }
    }

    static void searchStudent() throws SQLException {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        String query =
                "SELECT * FROM attendance WHERE student_id=?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("Student ID : " +
                    rs.getInt("student_id"));

            System.out.println("Student Name : " +
                    rs.getString("student_name"));

            System.out.println("Attendance % : " +
                    rs.getDouble("attendance_percentage"));
        } else {
            System.out.println("Student Record Not Found");
        }
    }

    static void calculateAttendancePercentage() throws SQLException {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        String query =
                "SELECT attended_classes,total_classes FROM attendance WHERE student_id=?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            int attended = rs.getInt("attended_classes");
            int total = rs.getInt("total_classes");

            double percentage =
                    ((double) attended / total) * 100;

            System.out.println("Attendance Percentage = "
                    + percentage + "%");
        }
    }

    static void updateAttendance() throws SQLException {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        System.out.print("Was Student Present? (1-Yes, 0-No): ");
        int present = sc.nextInt();

        String query =
                "UPDATE attendance SET " +
                "total_classes = total_classes + 1, " +
                "attended_classes = attended_classes + ?, " +
                "attendance_percentage = ((attended_classes + ?) * 100.0)/(total_classes + 1) " +
                "WHERE student_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, present);
        ps.setInt(2, present);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Attendance Updated Successfully");
    }

    static void displayBelow75() throws SQLException {

        String query =
                "SELECT * FROM attendance WHERE attendance_percentage < 75";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("Students Below 75% Attendance");

        while (rs.next()) {
            System.out.println(
                rs.getString("student_name") +
                " - " +
                rs.getDouble("attendance_percentage") +
                "%"
            );
        }
    }

    static void displayAbove90() throws SQLException {

        String query =
                "SELECT * FROM attendance WHERE attendance_percentage > 90";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("Students Above 90% Attendance");

        while (rs.next()) {
            System.out.println(
                rs.getString("student_name") +
                " - " +
                rs.getDouble("attendance_percentage") +
                "%"
            );
        }
    }
}