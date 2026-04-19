package app;

import java.sql.*;
import java.time.LocalDateTime;

public class Service {

    public static void addTransaction(String type, double amount) {
        String sql = "INSERT INTO transactions(type, amount, date) VALUES(?, ?, ?)";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, type);
            stmt.setDouble(2, amount);
            stmt.setString(3, LocalDateTime.now().toString());

            stmt.executeUpdate();
            System.out.println("Transaction added!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void deleteTransaction(int id) {
        String sql = "DELETE FROM transactions WHERE id=?";

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // ✅ ВОТ ТУТ ДОЛЖЕН БЫТЬ метод
    public static double getBalance() {
        String sql = "SELECT type, amount FROM transactions";
        double balance = 0;

        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String type = rs.getString("type");
                double amount = rs.getDouble("amount");

                if (type.equals("DEPOSIT")) {
                    balance += amount;
                } else if (type.equals("WITHDRAW")) {
                    balance -= amount;
                }
            }

        } catch (Exception e) {
            System.out.println("Balance error: " + e.getMessage());
        }

        return balance;
    }
}