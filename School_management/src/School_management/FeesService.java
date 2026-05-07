package School_management;

import java.sql.*;
import java.util.Scanner;

public class FeesService {

	public static void manageFee(Scanner sc) {

	    try (Connection con = DBConnection.getConnection()) {

	        System.out.print("Enter Student ID: ");
	        int id = Integer.parseInt(sc.nextLine());

	        // Fetch existing fee details
	        String fetchSql = "SELECT total_fee, paid_fee, remaining_fee FROM students WHERE student_id=?";

	        PreparedStatement fetchPs = con.prepareStatement(fetchSql);
	        fetchPs.setInt(1, id);

	        ResultSet rs = fetchPs.executeQuery();

	        double totalFee = 0;
	        double paidFee = 0;
	        double remainingFee = 0;

	        if (rs.next()) {

	            totalFee = rs.getDouble("total_fee");
	            paidFee = rs.getDouble("paid_fee");
	            remainingFee = rs.getDouble("remaining_fee");

	            // If fee not generated before
	            if (totalFee == 0) {

	                System.out.print("Enter Total Fee: ");
	                totalFee = Double.parseDouble(sc.nextLine());

	                System.out.print("Enter Initial Paid Fee: ");
	                paidFee = Double.parseDouble(sc.nextLine());

	                remainingFee = totalFee - paidFee;
	            }

	            // If remaining fee exists
	            else {

	                System.out.println("\n===== EXISTING FEE DETAILS =====");

	                System.out.println("Total Fee: " + totalFee);
	                System.out.println("Paid Fee: " + paidFee);
	                System.out.println("Remaining Fee: " + remainingFee);

	                if (remainingFee > 0) {

	                    System.out.print("Enter Amount to Pay: ");
	                    double extraPay = Double.parseDouble(sc.nextLine());

	                    paidFee += extraPay;

	                    remainingFee = totalFee - paidFee;
	                }
	            }

	            String status;

	            if (paidFee == 0) {
	                status = "Unpaid";
	            }
	            else if (paidFee < totalFee) {
	                status = "Partially Paid";
	            }
	            else {
	                paidFee = totalFee;
	                remainingFee = 0;
	                status = "Paid";
	            }

	            String updateSql = "UPDATE students SET total_fee=?, paid_fee=?, remaining_fee=?, fee_status=? WHERE student_id=?";

	            PreparedStatement ps = con.prepareStatement(updateSql);

	            ps.setDouble(1, totalFee);
	            ps.setDouble(2, paidFee);
	            ps.setDouble(3, remainingFee);
	            ps.setString(4, status);
	            ps.setInt(5, id);

	            ps.executeUpdate();

	            System.out.println("\n===== UPDATED FEE DETAILS =====");

	            System.out.println("Total Fee: " + totalFee);
	            System.out.println("Paid Fee: " + paidFee);
	            System.out.println("Remaining Fee: " + remainingFee);
	            System.out.println("Status: " + status);

	            System.out.println("✅ Fee Updated Successfully");

	        } else {
	            System.out.println("❌ Student Not Found");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}