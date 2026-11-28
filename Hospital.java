import java.sql.*;
import java.util.Scanner;
public class Hospital{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/student_data";
        String user = "root", password = "admin@123456";
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection established successfully");
            System.out.println("Enter patient ID:");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter patient name:");
            String name = sc.nextLine();
            System.out.println("Enter age:");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter disease:");
            String disease = sc.nextLine();
            System.out.println("Enter doctor name:");
            String doctor = sc.nextLine();
            PreparedStatement ps = con.prepareStatement("INSERT INTO patients VALUES (?, ?, ?, ?, ?)");
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, disease);
            ps.setString(5, doctor);
            ps.executeUpdate();
            ResultSet rs = con.prepareStatement("SELECT * FROM patients").executeQuery();
            System.out.println("\nALL PATIENTS");
            while (rs.next())
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                    rs.getInt(3) + " " + rs.getString(4) + " " + rs.getString(5));
            System.out.println("\nEnter patient ID to search:");
            ps = con.prepareStatement("SELECT * FROM patients WHERE patient_id=?");
            ps.setInt(1, sc.nextInt());
            rs = ps.executeQuery();
            if (rs.next())
                System.out.println(rs.getString("patient_name") + " " + rs.getString("disease"));
            else System.out.println("Patient not found!");
            sc.nextLine();
            System.out.println("\nEnter disease name:");
            ps = con.prepareStatement("SELECT * FROM patients WHERE disease=?");
            ps.setString(1, sc.nextLine());
            rs = ps.executeQuery();
            while (rs.next()) System.out.println(rs.getString("patient_name"));

            System.out.println("\nEnter patient ID to update doctor:");
            int updateId = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter new doctor name:");
            String newDoctor = sc.nextLine();
            ps = con.prepareStatement("UPDATE patients SET doctor_name=? WHERE patient_id=?");
            ps.setString(1, newDoctor);
            ps.setInt(2, updateId);
            if (ps.executeUpdate() > 0) System.out.println("Doctor updated successfully!");
            else System.out.println("Patient not found!");

            System.out.println("\nEnter patient ID to delete:");
            ps = con.prepareStatement("DELETE FROM patients WHERE patient_id=?");
            ps.setInt(1, sc.nextInt());
            if (ps.executeUpdate() > 0) System.out.println("Patient deleted successfully!");
            else System.out.println("Patient not found!");

            sc.nextLine();
            System.out.println("\nEnter doctor name:");
            ps = con.prepareStatement("SELECT * FROM patients WHERE doctor_name=?");
            ps.setString(1, sc.nextLine());
            rs = ps.executeQuery();
            while (rs.next())
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(5));

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}