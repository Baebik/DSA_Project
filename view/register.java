package view;

import javax.swing.*;
import java.awt.event.ActionListener;

/** The registration window. */
public class register extends JFrame {

    private final JTextField firstNameField = new JTextField();
    private final JTextField lastNameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JPasswordField confirmField = new JPasswordField();
    private final JLabel message = login.createLabel(" ");
    private final JButton registerButton = login.createButton("Register");
    private final JButton loginLink =
            login.createLink("<html>Already have an account? <b>Login</b></html>");

    public register() {
        JPanel card = login.createScreen(this, "Register");
        login.addField(card, firstNameField, "First Name", "user.png", 16);
        login.addField(card, lastNameField, "Last Name", "user.png", 10);
        login.addField(card, passwordField, "Password", "lock.png", 10);
        login.addField(card, confirmField, "Confirm Password", "lock.png", 10);

        login.addRow(card, message, 8);
        login.addRow(card, registerButton, 8);
        login.addRow(card, loginLink, 12);
        getRootPane().setDefaultButton(registerButton);
    }

    // ----- Used by the controller -----

    public String getFirstName() {
        return firstNameField.getText();
    }

    public String getLastName() {
        return lastNameField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public String getConfirmPassword() {
        return new String(confirmField.getPassword());
    }

    public void addRegisterListener(ActionListener listener) {
        registerButton.addActionListener(listener);
    }

    public void addLoginListener(ActionListener listener) {
        loginLink.addActionListener(listener);
    }

    public void showMessage(boolean success, String text) {
        login.setMessage(message, success, text);
    }
}