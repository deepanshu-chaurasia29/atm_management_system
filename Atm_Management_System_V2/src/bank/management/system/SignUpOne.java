package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Random;

public class SignUpOne extends JFrame implements ActionListener {

    JTextField name, father, email, phone, address, city, state, pincode;
    JComboBox<String> gender, marital;
    JButton next;

    String formNo;

    SignUpOne() {

        formNo = String.valueOf(Math.abs(new Random().nextInt(999999)));

        setLayout(null);

        JLabel heading = new JLabel("SIGNUP - PAGE 1");
        heading.setBounds(250, 30, 300, 30);
        add(heading);

        name = createField("Name:", 100);
        father = createField("Father Name:", 140);
        email = createField("Email:", 180);
        phone = createField("Phone:", 220);
        address = createField("Address:", 260);
        city = createField("City:", 300);
        state = createField("State:", 340);
        pincode = createField("Pincode:", 380);

        gender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        gender.setBounds(350, 420, 200, 25);
        add(new JLabel("Gender:")).setBounds(200, 420, 150, 25);
        add(gender);

        marital = new JComboBox<>(new String[]{"Single", "Married"});
        marital.setBounds(350, 460, 200, 25);
        add(new JLabel("Marital Status:")).setBounds(200, 460, 150, 25);
        add(marital);

        next = new JButton("Next");
        next.setBounds(300, 520, 120, 30);
        next.addActionListener(this);
        add(next);

        setSize(800, 650);
        setLocation(300, 50);
        setVisible(true);
    }

    private JTextField createField(String label, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(200, y, 150, 25);
        add(l);

        JTextField tf = new JTextField();
        tf.setBounds(350, y, 200, 25);
        add(tf);

        return tf;
    }

    public void actionPerformed(ActionEvent ae) {

        try (Connection con = DBConnection.getConnection()) {

            String query = "INSERT INTO users VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, formNo);
            ps.setString(2, name.getText());
            ps.setString(3, father.getText());
            ps.setDate(4, new java.sql.Date(System.currentTimeMillis()));
            ps.setString(5, gender.getSelectedItem().toString());
            ps.setString(6, email.getText());
            ps.setString(7, phone.getText());
            ps.setString(8, marital.getSelectedItem().toString());
            ps.setString(9, address.getText());
            ps.setString(10, city.getText());
            ps.setString(11, state.getText());
            ps.setString(12, pincode.getText());

            ps.executeUpdate();

            setVisible(false);
            new SignUpTwo(formNo).setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}