package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Withdraw extends JFrame implements ActionListener {

    JTextField amount;
    JButton withdraw, back;
    String cardNumber;

    Withdraw(String cardNumber) {
        this.cardNumber = cardNumber;

        setLayout(null);

        JLabel text = new JLabel("Enter the amount you want to withdraw");
        text.setBounds(200, 100, 400, 30);
        add(text);

        amount = new JTextField();
        amount.setBounds(200, 150, 300, 30);
        add(amount);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(200, 200, 120, 30);
        withdraw.addActionListener(this);
        add(withdraw);

        back = new JButton("Back");
        back.setBounds(380, 200, 120, 30);
        back.addActionListener(this);
        add(back);

        setSize(700, 400);
        setLocation(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == withdraw) {

            String input = amount.getText().trim();

            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Amount cannot be empty");
                return;
            }

            try {
                long withdrawAmount = Long.parseLong(input);

                if (withdrawAmount <= 0) {
                    JOptionPane.showMessageDialog(null, "Amount must be positive");
                    return;
                }

                try (Connection con = DBConnection.getConnection()) {

                    con.setAutoCommit(false);

                    // 1️⃣ Check current balance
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

                    // 2️⃣ Insert into transactions table
                    String insertQuery = "INSERT INTO transactions (card_number, transaction_type, amount) VALUES (?, ?, ?)";
                    PreparedStatement ps2 = con.prepareStatement(insertQuery);
                    ps2.setString(1, cardNumber);
                    ps2.setString(2, "WITHDRAW");
                    ps2.setLong(3, withdrawAmount);
                    ps2.executeUpdate();

                    // 3️⃣ Update account balance
                    String updateQuery = "UPDATE accounts SET balance = balance - ? WHERE card_number = ?";
                    PreparedStatement ps3 = con.prepareStatement(updateQuery);
                    ps3.setLong(1, withdrawAmount);
                    ps3.setString(2, cardNumber);
                    ps3.executeUpdate();

                    con.commit();

                    JOptionPane.showMessageDialog(null,
                            "Rs " + withdrawAmount + " Withdrawn Successfully");

                    setVisible(false);
                    new Transactions(cardNumber).setVisible(true);

                } catch (Exception ex) {
                    ex.printStackTrace();
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Enter numeric amount only");
            }
        }

        else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(cardNumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Withdraw("");
    }
}