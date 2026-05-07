package School_management;

import java.sql.*;
import java.util.Scanner;

public class FeeService {

    public static void generateFee(Scanner sc) {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Total Fee Amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Payment Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            System.out.print("Enter Remark: ");
            String remark = sc.nextLine();

            String sql = "INSERT INTO fees(student_id,total_amount,payment_date,remark) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setDouble(2, amount);
            ps.setDate(3, Date.valueOf(date));
            ps.setString(4, remark);

            ps.executeUpdate();

            System.out.println("✅ Fee Submitted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}