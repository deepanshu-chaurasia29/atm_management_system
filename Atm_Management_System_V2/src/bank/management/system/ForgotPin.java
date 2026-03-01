package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ForgotPin extends JFrame implements ActionListener {

    JTextField cardField, phoneField;
    JButton verify, back;

    ForgotPin() {

        setLayout(null);

        JLabel heading = new JLabel("Forgot PIN - Verification");
        heading.setBounds(250, 50, 300, 30);
        add(heading);

        JLabel cardLabel = new JLabel("Card Number:");
        cardLabel.setBounds(200, 120, 150, 25);
        add(cardLabel);

        cardField = new JTextField();
        cardField.setBounds(350, 120, 200, 25);
        add(cardField);

        JLabel phoneLabel = new JLabel("Registered Phone:");
        phoneLabel.setBounds(200, 160, 150, 25);
        add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(350, 160, 200, 25);
        add(phoneField);

        verify = new JButton("Verify");
        verify.setBounds(250, 220, 120, 30);
        verify.addActionListener(this);
        add(verify);

        back = new JButton("Back");
        back.setBounds(400, 220, 120, 30);
        back.addActionListener(this);
        add(back);

        setSize(800, 400);
        setLocation(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == back) {
            setVisible(false);
            new Login().setVisible(true);
        }

        if (ae.getSource() == verify) {

            String cardNo = cardField.getText().trim();
            String phone = phoneField.getText().trim();

            try (Connection con = DBConnection.getConnection()) {

                String query = "SELECT u.phone FROM users u " +
                        "JOIN accounts a ON u.form_no = a.form_no " +
                        "WHERE a.card_number = ?";

                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, cardNo);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    String storedPhone = rs.getString("phone");

                    if (storedPhone.equals(phone)) {
                        setVisible(false);
                        new ResetPin(cardNo).setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "Phone number mismatch");
                    }

                } else {
                    JOptionPane.showMessageDialog(null, "Card not found");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}