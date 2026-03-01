package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class SignUpTwo extends JFrame implements ActionListener {

    JTextField religion, category, income, qualification,
            occupation, pan, aadhar;

    JComboBox<String> senior, exist;
    JButton next;
    String formNo;

    SignUpTwo(String formNo) {

        this.formNo = formNo;
        setLayout(null);

        religion = createField("Religion:", 100);
        category = createField("Category:", 140);
        income = createField("Income:", 180);
        qualification = createField("Qualification:", 220);
        occupation = createField("Occupation:", 260);
        pan = createField("PAN No:", 300);
        aadhar = createField("Aadhar No:", 340);

        senior = new JComboBox<>(new String[]{"Yes", "No"});
        senior.setBounds(350, 380, 200, 25);
        add(new JLabel("Senior Citizen:")).setBounds(200, 380, 150, 25);
        add(senior);

        exist = new JComboBox<>(new String[]{"Yes", "No"});
        exist.setBounds(350, 420, 200, 25);
        add(new JLabel("Existing Account:")).setBounds(200, 420, 150, 25);
        add(exist);

        next = new JButton("Next");
        next.setBounds(300, 480, 120, 30);
        next.addActionListener(this);
        add(next);

        setSize(800, 600);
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

            String query = "INSERT INTO additional_details VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, formNo);
            ps.setString(2, religion.getText());
            ps.setString(3, category.getText());
            ps.setLong(4, Long.parseLong(income.getText()));
            ps.setString(5, qualification.getText());
            ps.setString(6, occupation.getText());
            ps.setBoolean(7, senior.getSelectedItem().equals("Yes"));
            ps.setBoolean(8, exist.getSelectedItem().equals("Yes"));
            ps.setString(9, pan.getText());
            ps.setString(10, aadhar.getText());

            ps.executeUpdate();

            setVisible(false);
            new SignUpThree(formNo).setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}