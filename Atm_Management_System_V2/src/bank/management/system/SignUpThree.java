package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Random;

public class SignUpThree extends JFrame implements ActionListener {

    JComboBox<String> accountType;
    JButton submit;
    String formNo;

    SignUpThree(String formNo) {

        this.formNo = formNo;
        setLayout(null);

        accountType = new JComboBox<>(new String[]{
                "Saving Account",
                "Current Account"
        });
        accountType.setBounds(300, 200, 200, 30);
        add(accountType);

        submit = new JButton("Create Account");
        submit.setBounds(320, 260, 150, 30);
        submit.addActionListener(this);
        add(submit);

        setSize(800, 500);
        setLocation(300, 100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        Random random = new Random();

        String cardNumber = String.valueOf(
                1000000000000000L + Math.abs(random.nextLong() % 9000000000000000L));

        String pin = String.valueOf(1000 + random.nextInt(9000));
        String hashedPin = PasswordUtil.hashPin(pin);

        try (Connection con = DBConnection.getConnection()) {

            String query = "INSERT INTO accounts (card_number, form_no, account_type, pin_hash, balance) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, cardNumber);
            ps.setString(2, formNo);
            ps.setString(3, accountType.getSelectedItem().toString());
            ps.setString(4, hashedPin);
            ps.setLong(5, 0);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Account Created Successfully\nCard Number: "
                            + cardNumber + "\nPIN: " + pin);

            setVisible(false);
            new Login().setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}