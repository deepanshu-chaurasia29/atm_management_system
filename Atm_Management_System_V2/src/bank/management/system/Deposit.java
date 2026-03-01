package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Deposit extends JFrame implements ActionListener {

    JTextField amount;
    JButton deposit, back;
    String cardNumber;

    Deposit(String cardNumber) {
        this.cardNumber = cardNumber;

        setLayout(null);

        JLabel text = new JLabel("Enter the amount you want to deposit");
        text.setBounds(200, 100, 400, 30);
        add(text);

        amount = new JTextField();
        amount.setBounds(200, 150, 300, 30);
        add(amount);

        deposit = new JButton("Deposit");
        deposit.setBounds(200, 200, 120, 30);
        deposit.addActionListener(this);
        add(deposit);

        back = new JButton("Back");
        back.setBounds(380, 200, 120, 30);
        back.addActionListener(this);
        add(back);

        setSize(700, 400);
        setLocation(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == deposit) {

            String input = amount.getText().trim();

            if (input.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Amount cannot be empty");
                return;
            }

            try {
                long depositAmount = Long.parseLong(input);

                if (depositAmount <= 0) {
                    JOptionPane.showMessageDialog(null, "Amount must be positive");
                    return;
                }

                try (Connection con = DBConnection.getConnection()) {

                    con.setAutoCommit(false);

                    // 1️⃣ Insert into transactions table
                    String insertQuery = "INSERT INTO transactions (card_number, transaction_type, amount) VALUES (?, ?, ?)";
                    PreparedStatement ps1 = con.prepareStatement(insertQuery);
                    ps1.setString(1, cardNumber);
                    ps1.setString(2, "DEPOSIT");
                    ps1.setLong(3, depositAmount);
                    ps1.executeUpdate();

                    // 2️⃣ Update account balance
                    String updateQuery = "UPDATE accounts SET balance = balance + ? WHERE card_number = ?";
                    PreparedStatement ps2 = con.prepareStatement(updateQuery);
                    ps2.setLong(1, depositAmount);
                    ps2.setString(2, cardNumber);
                    ps2.executeUpdate();

                    con.commit();

                    JOptionPane.showMessageDialog(null,
                            "Rs " + depositAmount + " Deposited Successfully");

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
        new Deposit("");
    }
}