package School_management;

import java.sql.*;

public class LoginService {

    public static boolean login(String username, String password) {

        try (Connection con = DBConnection.getConnection()) {

            // Correct table name
            String query =
                    "SELECT * FROM stafff WHERE username=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}