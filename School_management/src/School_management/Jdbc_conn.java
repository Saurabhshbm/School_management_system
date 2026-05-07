package School_management;

import java.sql.*;

public class Jdbc_conn {

    public static void main(String[] args)
            throws ClassNotFoundException, SQLException {

        // Database URL
        String url = "jdbc:mysql://localhost:3306/school_db";

        // MySQL Username & Password
        String user = "root";
        String password = "root";

        // Load JDBC Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Establish Connection
        Connection con = DriverManager.getConnection(url, user, password);

        System.out.println("Database Connected Successfully");

        // Create Statement
        Statement stmt = con.createStatement();

        // Execute Query
        ResultSet rs = stmt.executeQuery("SELECT * FROM student");

        // Display Data
        System.out.println("------------------------------------------------------------------");
        System.out.println("ID\tName\t\tClass\tMarks\tFees\tFee Status");
        System.out.println("------------------------------------------------------------------");

        while (rs.next()) {

            int id = rs.getInt("id");
            String name = rs.getString("name");
            String studentClass = rs.getString("class");
            int marks = rs.getInt("marks");
            int fees = rs.getInt("fees");
            String feeStatus = rs.getString("fee_status");

            System.out.println(
                    id + "\t" +
                    name + "\t\t" +
                    studentClass + "\t" +
                    marks + "\t" +
                    fees + "\t" +
                    feeStatus);
        }

        // Close Resources
        rs.close();
        stmt.close();
        con.close();

        System.out.println("Connection Closed");
    }
}