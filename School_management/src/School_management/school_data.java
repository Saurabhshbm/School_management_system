package School_management;

import java.sql.*;

public class school_data {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/school_db";
        String user = "root";
        String password = "root";

        try (Connection con =
                     DriverManager.getConnection(url, user, password)) {

            System.out.println("Connected to School Database...");

            // 1. Students whose fees are not paid
            CallableStatement cs1 =
                    con.prepareCall("{CALL unpaid_students()}");

            ResultSet rs1 = cs1.executeQuery();

            System.out.println("\nStudents With Unpaid Fees:");

            while (rs1.next()) {

                System.out.println(
                        rs1.getInt("student_id") + " - " +
                        rs1.getString("name") +
                        " (Class: " +
                        rs1.getString("class") + ")");
            }

            // 2. Students ordered by marks
            CallableStatement cs2 =
                    con.prepareCall("{CALL students_by_marks()}");

            ResultSet rs2 = cs2.executeQuery();

            System.out.println("\nStudents Ordered By Marks:");

            while (rs2.next()) {

                System.out.println(
                        rs2.getInt("student_id") + " - " +
                        rs2.getString("name") +
                        " (Marks: " +
                        rs2.getInt("marks") + ")");
            }

            // 3. Students whose fees are paid
            CallableStatement cs3 =
                    con.prepareCall("{CALL paid_students()}");

            ResultSet rs3 = cs3.executeQuery();

            System.out.println("\nStudents With Paid Fees:");

            while (rs3.next()) {

                System.out.println(
                        rs3.getInt("student_id") + " - " +
                        rs3.getString("name") +
                        " (Fee Status: " +
                        rs3.getString("fee_status") + ")");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}