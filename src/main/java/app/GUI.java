package app;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class GUI {

    private static DefaultTableModel tableModel;

    public static void start() {
        JFrame frame = new JFrame("ATM System");
        frame.setSize(700, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Таблица
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Type", "Amount", "Date"}, 0
        );
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Кнопки
        JPanel panel = new JPanel();

        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton balanceBtn = new JButton("Check Balance");
        JButton deleteBtn = new JButton("Delete");
        JButton refreshBtn = new JButton("Refresh");

        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(balanceBtn);
        panel.add(deleteBtn);
        panel.add(refreshBtn);

        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(panel, BorderLayout.SOUTH);

        refreshTable();

        // 💰 Deposit
        depositBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter amount:");
            double amount = Double.parseDouble(input);

            Service.addTransaction("DEPOSIT", amount);
            refreshTable();
        });

        // 💸 Withdraw
        withdrawBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter amount:");
            double amount = Double.parseDouble(input);

            double balance = Service.getBalance();

            if (amount > balance) {
                JOptionPane.showMessageDialog(frame, "Not enough money!");
                return;
            }

           Service.addTransaction("WITHDRAW", amount);
            refreshTable();
        });

        // 📊 Balance
        balanceBtn.addActionListener(e -> {
            double balance = Service.getBalance();
            JOptionPane.showMessageDialog(frame, "Balance: " + balance);
        });

        // 🗑 Delete
        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(frame, "Select a row!");
                return;
            }

            int id = (int) tableModel.getValueAt(row, 0);
            Service.deleteTransaction(id);

            refreshTable();
        });

        // 🔄 Refresh
        refreshBtn.addActionListener(e -> refreshTable());

        frame.setVisible(true);
    }

    private static void refreshTable() {
        tableModel.setRowCount(0);

        String sql = "SELECT * FROM transactions";

        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("type"),
                        rs.getDouble("amount"),
                        rs.getString("date")
                });
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}