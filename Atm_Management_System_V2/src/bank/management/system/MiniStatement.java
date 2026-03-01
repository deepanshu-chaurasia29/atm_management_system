package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame {

    String cardNumber;

    MiniStatement(String cardNumber) {
        this.cardNumber = cardNumber;

        setTitle("Mini Statement");
        setLayout(null);

        JLabel bank = new JLabel("ATM Management System");
        bank.setBounds(120, 20, 200, 20);
        add(bank);

        JLabel cardLabel = new JLabel();
        cardLabel.setBounds(20, 60, 350, 20);
        add(cardLabel);

        JLabel statement = new JLabel();
        statement.setBounds(20, 100, 350, 300);
        add(statement);

        JLabel balanceLabel = new JLabel();
        balanceLabel.setBounds(20, 420, 350, 20);
        add(balanceLabel);

        try (Connection con = DBConnection.getConnection()) {

            // 1️⃣ Mask card number
            String masked = "XXXX XXXX XXXX " + cardNumber.substring(cardNumber.length() - 4);
            cardLabel.setText("Card Number: " + masked);

            // 2️⃣ Get latest transactions (limit 10)
            String query = "SELECT transaction_time, transaction_type, amount "
                         + "FROM transactions WHERE card_number = ? "
                         + "ORDER BY transaction_time DESC LIMIT 10";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, cardNumber);

            ResultSet rs = ps.executeQuery();

            StringBuilder html = new StringBuilder("<html>");

            while (rs.next()) {
                html.append(rs.getTimestamp("transaction_time"))
                    .append("&nbsp;&nbsp;")
                    .append(rs.getString("transaction_type"))
                    .append("&nbsp;&nbsp;Rs ")
                    .append(rs.getLong("amount"))
                    .append("<br><br>");
            }

            html.append("</html>");
            statement.setText(html.toString());

            // 3️⃣ Get current balance
            String balanceQuery = "SELECT balance FROM accounts WHERE card_number = ?";
            PreparedStatement ps2 = con.prepareStatement(balanceQuery);
            ps2.setString(1, cardNumber);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                long balance = rs2.getLong("balance");
                balanceLabel.setText("Current Balance: Rs " + balance);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        setSize(400, 550);
        setLocation(50, 50);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement("");
    }
}