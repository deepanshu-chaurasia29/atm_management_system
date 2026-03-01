package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    JButton login, clear, signup;
    JTextField cardTextField;
    JPasswordField pinTextField;
    JButton forgotPin;

    Login() {

        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null);

        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons/bankbg.jpg"));
        Image i5 = i4.getImage().getScaledInstance(800, 480, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel background = new JLabel(i6);
        background.setBounds(0, 0, 800, 480);
        add(background);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/bankicon.png"));
        Image i2 = i1.getImage().getScaledInstance(50, 60, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(400, 40, 50, 60);

        background.add(label);

        JLabel cardno = new JLabel("CARD NO: ");
        cardno.setFont(new Font("Raleway", Font.BOLD, 22));
        cardno.setBounds(150, 140, 150, 30);
        background.add(cardno);

        cardTextField = new JTextField();
        cardTextField.setBounds(300, 140, 250, 30);
        background.add(cardTextField);

        JLabel pin = new JLabel("PIN: ");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setBounds(150, 180, 150, 30);
        background.add(pin);

        pinTextField = new JPasswordField();
        pinTextField.setBounds(300, 180, 250, 30);
        background.add(pinTextField);

        login = new JButton("SIGN IN");
        login.setBounds(320, 230, 100, 30);
        login.addActionListener(this);
        background.add(login);

        clear = new JButton("CLEAR");
        clear.setBounds(430, 230, 100, 30);
        clear.addActionListener(this);
        background.add(clear);

        signup = new JButton("SIGN UP");
        signup.setBounds(320, 270, 210, 30);
        signup.addActionListener(this);
        background.add(signup);

        forgotPin = new JButton("Forgot PIN");
        forgotPin.setBounds(320, 310, 210, 30);
        forgotPin.addActionListener(this);
        background.add(forgotPin);

        setSize(800, 480);
        setLocation(350, 200);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == clear) {
            cardTextField.setText("");
            pinTextField.setText("");
        } else if (ae.getSource() == login) {

            String cardNo = cardTextField.getText().trim();
            String pinNo = new String(pinTextField.getPassword()).trim();

            if (cardNo.isEmpty() || pinNo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Fields cannot be empty");
                return;
            }

            if (!pinNo.matches("\\d{4}")) {
                JOptionPane.showMessageDialog(null, "PIN must be 4 digit number");
                return;
            }

            String hashedInputPin = PasswordUtil.hashPin(pinNo);

            try (Connection con = DBConnection.getConnection()) {

                String query = "SELECT pin_hash FROM accounts WHERE card_number = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, cardNo);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    String storedHash = rs.getString("pin_hash");

                    if (storedHash.equals(hashedInputPin)) {
                        setVisible(false);
                        new Transactions(cardNo).setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "Incorrect PIN");
                    }

                } else {
                    JOptionPane.showMessageDialog(null, "Card number not found");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == signup) {
            setVisible(false);
            new SignUpOne().setVisible(true);
        } else if (ae.getSource() == forgotPin) {
            setVisible(false);
            new ForgotPin().setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
