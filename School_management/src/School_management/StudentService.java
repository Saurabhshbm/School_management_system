package School_management;

import java.sql.*;
import java.util.Scanner;

public class StudentService {

    // Register Student
    public static void registerStudent(Scanner sc) {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Gender: ");
            String gender = sc.nextLine();

            System.out.print("Enter Phone Number: ");
            String phone = sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            String sql = "INSERT INTO students(name, age, gender, phone, address) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);
            ps.setString(5, address);

            ps.executeUpdate();

            System.out.println("✅ Student Registered Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Students
    public static void viewStudents() {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM students";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n===== STUDENT LIST =====");

            while (rs.next()) {

            	System.out.println(
            		    "ID: " + rs.getInt("student_id") +
            		    " | Name: " + rs.getString("name") +
            		    " | Age: " + rs.getInt("age") +
            		    " | Gender: " + rs.getString("gender") +
            		    " | Phone: " + rs.getString("phone") +
            		    " | Address: " + rs.getString("address") +
            		    " | Total Fee: " + rs.getDouble("total_fee") +
            		    " | Paid Fee: " + rs.getDouble("paid_fee") +
            		    " | Remaining Fee: " + rs.getDouble("remaining_fee") +
            		    " | Status: " + rs.getString("fee_status")
            		);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}