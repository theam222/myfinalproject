package app;

import java.sql.*;

public class TransactionService {

    public static void deposit(int userId, double amount) throws Exception {
        Connection conn = Database.connect();

        String sql = "INSERT INTO transactions(user_id, type, amount, date) VALUES (?, 'deposit', ?, datetime('now'))";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, userId);
        ps.setDouble(2, amount);

        ps.executeUpdate();
    }
}