package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class PinChange extends JFrame implements ActionListener {

    JPasswordField pin, rePin;
    JButton change, back;
    String cardNumber;

    PinChange(String cardNumber) {
        this.cardNumber = cardNumber;

        setLayout(null);

        JLabel text = new JLabel("CHANGE YOUR PIN");
        text.setBounds(250, 100, 300, 30);
        add(text);

        JLabel pinText = new JLabel("New PIN:");
        pinText.setBounds(200, 150, 100, 30);
        add(pinText);

        pin = new JPasswordField();
        pin.setBounds(300, 150, 200, 30);
        add(pin);

        JLabel rePinText = new JLabel("Re-Enter PIN:");
        rePinText.setBounds(200, 200, 120, 30);
        add(rePinText);

        rePin = new JPasswordField();
        rePin.setBounds(300, 200, 200, 30);
        add(rePin);

        change = new JButton("Change");
        change.setBounds(250, 260, 120, 30);
        change.addActionListener(this);
        add(change);

        back = new JButton("Back");
        back.setBounds(380, 260, 120, 30);
        back.addActionListener(this);
        add(back);

        setSize(700, 400);
        setLocation(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == change) {

            String newPin = new String(pin.getPassword()).trim();
            String confirmPin = new String(rePin.getPassword()).trim();

            if (newPin.isEmpty() || confirmPin.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Fields cannot be empty");
                return;
            }

            if (!newPin.matches("\\d{4}")) {
                JOptionPane.showMessageDialog(null, "PIN must be 4 digit number");
                return;
            }

            if (!newPin.equals(confirmPin)) {
                JOptionPane.showMessageDialog(null, "PIN mismatch");
                return;
            }

            String hashedPin = PasswordUtil.hashPin(newPin);

            try (Connection con = DBConnection.getConnection()) {

                String query = "UPDATE accounts SET pin_hash = ? WHERE card_number = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, hashedPin);
                ps.setString(2, cardNumber);

                int updated = ps.executeUpdate();

                if (updated > 0) {
                    JOptionPane.showMessageDialog(null, "PIN Changed Successfully");
                    setVisible(false);
                    new Transactions(cardNumber).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Account not found");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        else if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(cardNumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new PinChange("");
    }
}