package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ResetPin extends JFrame implements ActionListener {

    JPasswordField newPin, confirmPin;
    JButton submit;
    String cardNumber;

    ResetPin(String cardNumber) {

        this.cardNumber = cardNumber;

        setLayout(null);

        JLabel heading = new JLabel("Reset PIN");
        heading.setBounds(300, 80, 200, 30);
        add(heading);

        JLabel newLabel = new JLabel("New PIN:");
        newLabel.setBounds(200, 150, 100, 25);
        add(newLabel);

        newPin = new JPasswordField();
        newPin.setBounds(300, 150, 200, 25);
        add(newPin);

        JLabel confirmLabel = new JLabel("Confirm PIN:");
        confirmLabel.setBounds(200, 190, 100, 25);
        add(confirmLabel);

        confirmPin = new JPasswordField();
        confirmPin.setBounds(300, 190, 200, 25);
        add(confirmPin);

        submit = new JButton("Update PIN");
        submit.setBounds(300, 240, 150, 30);
        submit.addActionListener(this);
        add(submit);

        setSize(800, 400);
        setLocation(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        String pin1 = new String(newPin.getPassword()).trim();
        String pin2 = new String(confirmPin.getPassword()).trim();

        if (!pin1.matches("\\d{4}")) {
            JOptionPane.showMessageDialog(null, "PIN must be 4 digit number");
            return;
        }

        if (!pin1.equals(pin2)) {
            JOptionPane.showMessageDialog(null, "PIN mismatch");
            return;
        }

        String hashedPin = PasswordUtil.hashPin(pin1);

        try (Connection con = DBConnection.getConnection()) {

            String query = "UPDATE accounts SET pin_hash = ? WHERE card_number = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, hashedPin);
            ps.setString(2, cardNumber);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "PIN Updated Successfully");

            setVisible(false);
            new Login().setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}