package view;

import javax.swing.*;

public class register extends JFrame {

    public register() {
        JPanel card = login.createScreen(this, "Register");
        login.addField(card, new JTextField(), "First Name", "user.png", 16);
        login.addField(card, new JTextField(), "Last Name", "user.png", 10);
        login.addField(card, new JPasswordField(), "Password", "lock.png", 10);
        login.addField(card, new JPasswordField(), "Confirm Password", "lock.png", 10);

        JButton registerButton = login.createButton("Register");
        JButton loginLink = login.createLink("<html>Already have an account? <b>Login</b></html>");
        loginLink.addActionListener(e -> {
            new login().setVisible(true);
            dispose();
        });

        login.addRow(card, registerButton, 18);
        login.addRow(card, loginLink, 12);
        getRootPane().setDefaultButton(registerButton);
    }
}