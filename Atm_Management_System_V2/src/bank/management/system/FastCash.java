package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FastCash extends JFrame implements ActionListener {

    JButton a1, a2, a3, a4, a5, a6, back;
    String cardNumber;

    FastCash(String cardNumber) {
        this.cardNumber = cardNumber;

        setLayout(null);

        JLabel text = new JLabel("SELECT WITHDRAWAL AMOUNT");
        text.setBounds(220, 100, 400, 30);
        add(text);

        a1 = new JButton("Rs 100");
        a2 = new JButton("Rs 500");
        a3 = new JButton("Rs 1000");
        a4 = new JButton("Rs 2000");
        a5 = new JButton("Rs 5000");
        a6 = new JButton("Rs 10000");

        a1.setBounds(200, 150, 150, 30);
        a2.setBounds(400, 150, 150, 30);
        a3.setBounds(200, 200, 150, 30);
        a4.setBounds(400, 200, 150, 30);
        a5.setBounds(200, 250, 150, 30);
        a6.setBounds(400, 250, 150, 30);

        back = new JButton("Back");
        back.setBounds(300, 320, 150, 30);

        a1.addActionListener(this);
        a2.addActionListener(this);
        a3.addActionListener(this);
        a4.addActionListener(this);
        a5.addActionListener(this);
        a6.addActionListener(this);
        back.addActionListener(this);

        add(a1); add(a2); add(a3);
        add(a4); add(a5); add(a6);
        add(back);

        setSize(800, 500);
        setLocation(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(cardNumber).setVisible(true);
            return;
        }

        String buttonText = ((JButton) ae.getSource()).getText();
        long withdrawAmount = Long.parseLong(buttonText.substring(3).trim());

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            // 1️⃣ Get current balance
            String balanceQuery = "SELECT balance FROM accounts WHERE card_number = ?";
            PreparedStatement ps1 = con.prepareStatement(balanceQuery);
            ps1.setString(1, cardNumber);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "Account not found");
                return;
            }

            long currentBalance = rs.getLong("balance");

            if (currentBalance < withdrawAmount) {
                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                return;
            }

            // 2️⃣ Insert into transactions
            String insertQuery = "INSERT INTO transactions (card_number, transaction_type, amount) VALUES (?, ?, ?)";
            PreparedStatement ps2 = con.prepareStatement(insertQuery);
            ps2.setString(1, cardNumber);
            ps2.setString(2, "WITHDRAW");
            ps2.setLong(3, withdrawAmount);
            ps2.executeUpdate();

            // 3️⃣ Update balance
            String updateQuery = "UPDATE accounts SET balance = balance - ? WHERE card_number = ?";
            PreparedStatement ps3 = con.prepareStatement(updateQuery);
            ps3.setLong(1, withdrawAmount);
            ps3.setString(2, cardNumber);
            ps3.executeUpdate();

            con.commit();

            JOptionPane.showMessageDialog(null,
                    "Rs " + withdrawAmount + " Debited Successfully");

            setVisible(false);
            new Transactions(cardNumber).setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new FastCash("");
    }
}