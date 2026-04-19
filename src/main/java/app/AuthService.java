package app;

import java.sql.*;

public class AuthService {

    public static boolean login(String user, String pass) throws Exception {
        Connection conn = Database.connect();

        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, user);
        ps.setString(2, pass);

        ResultSet rs = ps.executeQuery();
        return rs.next();
    }
}