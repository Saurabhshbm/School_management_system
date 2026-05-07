package School_management;

import java.sql.*;
import java.util.Scanner;

public class AttendanceServicve {

    public static void markAttendance(Scanner sc) {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();

            System.out.print("Enter Teacher ID: ");
            int teacherId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Attendance Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            System.out.print("Enter Status (Present/Absent): ");
            String status = sc.nextLine();

            String sql = "INSERT INTO attendance(student_id, teacher_id, attendance_date, status) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, teacherId);
            ps.setDate(3, Date.valueOf(date));
            ps.setString(4, status);

            ps.executeUpdate();

            System.out.println("✅ Attendance Marked Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}