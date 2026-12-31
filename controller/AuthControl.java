package controller;

import model.User;
import view.login;
import view.register;
import view.Mainframe;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.util.HashMap;
import java.util.Map;

import controller.PasswordManager;

public class AuthControl {
    private final Map<String, User> accounts = new HashMap<>();
    private static final String LOGIN = "login";
    private static final String REGISTER = "register";
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final JFrame window = new JFrame();
    private final login loginView = new login();
    private final register registerView = new register();

    public AuthControl() {
        loginView.addLoginListener(event -> signIn());
        loginView.addRegisterListener(event -> showCard(REGISTER, registerView));
        registerView.addRegisterListener(event -> createAccount());
        registerView.addLoginListener(event -> showCard(LOGIN, loginView));

        content.add(loginView.getContentPane(), LOGIN);
        content.add(registerView.getContentPane(), REGISTER);
        window.setContentPane(content);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(960, 580);
        window.setLocationRelativeTo(null);

        for (User user : PasswordManager.loadUsers()) {
            accounts.put(user.getFullName().toLowerCase(), user);
        }
    }

    public String register(String firstName, String lastName, String password) {
        String cleanFirst = firstName.trim();
        String cleanLast = lastName.trim();
        if (cleanFirst.isEmpty() || cleanLast.isEmpty() || password.isEmpty()) {
            return "Please complete every field.";
        }

        User user = new User(cleanFirst, cleanLast, password);
        String key = user.getFullName().toLowerCase();
        if (accounts.containsKey(key)) {
            return "That name is already registered.";
        }
        if ((cleanFirst + cleanLast + password).contains(",")) {
             return "Commas are not allowed.";
            }
            if (!PasswordManager.saveUser(user)) {
                                return "Could not save the account.";
                            }
        accounts.put(key, user);
        return null;
    }


    public String authenticate(String name, String password) {
        String cleanName = name.trim();
        for (User user : accounts.values()) {
            boolean sameName = cleanName.equalsIgnoreCase(user.getFirstName())
                    || cleanName.equalsIgnoreCase(user.getFullName());
            if (sameName && user.getPassword().equals(password)) {
                return user.getFullName();
            }
        }
        return null;
    }

    public void showLogin() {
        showCard(LOGIN, loginView);
        window.setVisible(true);
    }

    private void signIn() {
        String fullName = authenticate(loginView.getUserName(), loginView.getPassword());
        if (fullName == null){
            loginView.showMessage(false, "Wrong name or password");
            return ;
        }

        window.dispose();
        new Mainframe().setVisible(true);
    }

    private void createAccount() {
        if (!registerView.getPassword().equals(registerView.getConfirmPassword())) {
            registerView.showMessage(false, "Passwords do not match.");
            return;
        }
        String error = register(registerView.getFirstName(), registerView.getLastName(),
                registerView.getPassword());
        registerView.showMessage(error == null,
                error == null ? "Registered. You can log in now." : error);
    }

    private void showCard(String name, JFrame view) {
        cards.show(content, name);
        window.setTitle(view.getTitle());
        window.getRootPane().setDefaultButton(view.getRootPane().getDefaultButton());
    }
}
