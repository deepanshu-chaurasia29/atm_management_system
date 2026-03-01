package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener {

    JButton deposit, cashWithdraw, fastCash, miniStatement,
            pinChange, balanceEnquiry, exit;

    String cardNumber;

    Transactions(String cardNumber) {
        this.cardNumber = cardNumber;

        setLayout(null);

        JLabel text = new JLabel("Please select your transaction");
        text.setBounds(220, 100, 400, 30);
        add(text);

        deposit = new JButton("Deposit");
        cashWithdraw = new JButton("Cash Withdraw");
        fastCash = new JButton("Fast Cash");
        miniStatement = new JButton("Mini Statement");
        pinChange = new JButton("Pin Change");
        balanceEnquiry = new JButton("Balance Enquiry");
        exit = new JButton("Exit");

        deposit.setBounds(200, 150, 150, 30);
        cashWithdraw.setBounds(400, 150, 150, 30);
        fastCash.setBounds(200, 200, 150, 30);
        miniStatement.setBounds(400, 200, 150, 30);
        pinChange.setBounds(200, 250, 150, 30);
        balanceEnquiry.setBounds(400, 250, 150, 30);
        exit.setBounds(300, 300, 150, 30);

        deposit.addActionListener(this);
        cashWithdraw.addActionListener(this);
        fastCash.addActionListener(this);
        miniStatement.addActionListener(this);
        pinChange.addActionListener(this);
        balanceEnquiry.addActionListener(this);
        exit.addActionListener(this);

        add(deposit);
        add(cashWithdraw);
        add(fastCash);
        add(miniStatement);
        add(pinChange);
        add(balanceEnquiry);
        add(exit);

        setSize(800, 450);
        setLocation(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == exit) {
            System.exit(0);
        }

        else if (ae.getSource() == deposit) {
            setVisible(false);
            new Deposit(cardNumber).setVisible(true);
        }

        else if (ae.getSource() == cashWithdraw) {
            setVisible(false);
            new Withdraw(cardNumber).setVisible(true);
        }

        else if (ae.getSource() == fastCash) {
            setVisible(false);
            new FastCash(cardNumber).setVisible(true);
        }

        else if (ae.getSource() == pinChange) {
            setVisible(false);
            new PinChange(cardNumber).setVisible(true);
        }

        else if (ae.getSource() == balanceEnquiry) {
            setVisible(false);
            new BalanceEnquiry(cardNumber).setVisible(true);
        }

        else if (ae.getSource() == miniStatement) {
            new MiniStatement(cardNumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Transactions("");
    }
}