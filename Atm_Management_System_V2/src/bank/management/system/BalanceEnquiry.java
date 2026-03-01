package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {

    String cardNumber;
    JPasswordField pinField;
    JButton checkBalance, back, exit;

    BalanceEnquiry(String cardNumber) {
        this.cardNumber = cardNumber;

        setLayout(null);

        JLabel text = new JLabel("Enter PIN to check your balance");
        text.setBounds(250, 100, 300, 30);
        add(text);

        pinField = new JPasswordField();
        pinField.setBounds(250, 140, 200, 30);
        add(pinField);

        checkBalance = new JButton("Check Balance");
        checkBalance.setBounds(250, 190, 150, 30);
        checkBalance.addActionListener(this);
        add(checkBalance);

        back = new JButton("Back");
        back.setBounds(410, 190, 100, 30);
        back.addActionListener(this);
        add(back);

        exit = new JButton("Exit");
        exit.setBounds(300, 240, 150, 30);
        exit.addActionListener(this);
        add(exit);

        setSize(700, 400);
        setLocation(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == checkBalance) {

            String inputPin = new String(pinField.getPassword()).trim();

            if (!inputPin.matches("\\d{4}")) {
                JOptionPane.showMessageDialog(null, "PIN must be 4 digit number");
                return;
            }

            String hashedInput = PasswordUtil.hashPin(inputPin);

            try (Connection con = DBConnection.getConnection()) {

                // 1️⃣ Get stored hash + balance
                String query = "SELECT pin_hash, balance FROM accounts WHERE card_number = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, cardNumber);

                ResultSet rs = ps.executeQuery();

                if (!rs.next()) {
                    JOptionPane.showMessageDialog(null, "Account not found");
                    return;
                }

                String storedHash = rs.getString("pin_hash");
                long balance = rs.getLong("balance");

                if (!storedHash.equals(hashedInput)) {
                    JOptionPane.showMessageDialog(null, "Wrong PIN");
                    return;
                }

                JOptionPane.showMessageDialog(null,
                        "Your current account balance is Rs " + balance);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(cardNumber).setVisible(true);
        }

        else if (ae.getSource() == exit) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
}