package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class login extends JFrame {

    private final JTextField nameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JLabel message = createLabel(" ");
    private final JButton loginButton = createButton("Login");
    private final JButton registerLink = createLink("<html>Don't have an account? <b>Register</b></html>");

    public login() {
        JPanel card = createScreen(this, "Login");
        addField(card, nameField, "Name", "user.png", 24);
        addField(card, passwordField, "Password", "lock.png", 14);

        JCheckBox remember = new JCheckBox("Remember me");
        remember.setOpaque(false);
        remember.setForeground(Color.WHITE);
        remember.setFont(font(Font.PLAIN, 13));

        addRow(card, remember, 14);
        addRow(card, message, 8);
        addRow(card, loginButton, 8);
        addRow(card, registerLink, 14);
        getRootPane().setDefaultButton(loginButton);
    }

    // ----- Used by the controller -----

    public String getUserName() {
        return nameField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public void addLoginListener(ActionListener listener) {
        loginButton.addActionListener(listener);
    }

    public void addRegisterListener(ActionListener listener) {
        registerLink.addActionListener(listener);
    }

    public void showMessage(boolean success, String text) {
        setMessage(message, success, text);
    }

    // ----- Drawing helpers, also used by register -----

    static void setMessage(JLabel message, boolean success, String text) {
        message.setForeground(success ? new Color(140, 255, 180) : new Color(255, 140, 150));
        message.setText(text);
    }

    static JPanel createScreen(JFrame window, String title) {
        window.setTitle(title);
        window.setSize(960, 580);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Image picture = loadImage("background.jpg");

        Image blurred = new ImageIcon(picture.getScaledInstance(64, 36, Image.SCALE_SMOOTH)).getImage();

        JPanel background = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                g.drawImage(picture, 0, 0, getWidth(), getHeight(), this);
            }
        };

        JPanel card = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = smooth(g.create());
                g2.clip(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 30, 30));
                g2.drawImage(blurred, -getX(), -getY(),
                        getParent().getWidth(), getParent().getHeight(), null);
                g2.setColor(new Color(0, 0, 0, 90)); 
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(Color.LIGHT_GRAY);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(30, 36, 30, 36));

        JLabel heading = createLabel(title);
        heading.setFont(font(Font.BOLD, 28));
        addRow(card, heading, 0);

        background.add(card);
        window.setContentPane(background);
        return card;
    }

    static void addRow(JPanel card, JComponent component, int gapAbove) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(gapAbove, 0, 0, 0);
        card.add(component, c);
    }

    static void addField(JPanel card, JTextField field, String text, String iconName, int gapAbove) {
        Image icon = loadImage(iconName);

        JPanel box = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                smooth(g);
                boolean up = field.isFocusOwner() || field.getDocument().getLength() > 0;
                g.setColor(Color.WHITE);
                g.setFont(font(Font.PLAIN, up ? 11 : 14));
                g.drawString(text, 0, up ? 13 : 36);
                g.drawImage(icon, getWidth() - 20, 22, null);
                g.fillRect(0, getHeight() - 1, getWidth(), 1);
            }
        };
        box.setOpaque(false);
        box.setBorder(BorderFactory.createEmptyBorder(18, 0, 4, 30));
        box.setPreferredSize(new Dimension(280, 48));
        box.add(field);

        field.setOpaque(false);
        field.setBorder(null);
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.addFocusListener(new FocusListener() {
            public void focusGained(FocusEvent e) { box.repaint(); }
            public void focusLost(FocusEvent e) { box.repaint(); }
        });

        addRow(card, box, gapAbove);
    }

    static JLabel createLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(font(Font.PLAIN, 13));
        return label;
    }


    static JButton createButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                smooth(g);
                g.setColor(getModel().isRollover() ? new Color(225, 225, 240) : Color.WHITE);
                g.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
                super.paintComponent(g); 
            }
        };
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setFont(font(Font.BOLD, 14));
        button.setPreferredSize(new Dimension(280, 38));
        return button;
    }

    static JButton createLink(String text) {
        JButton link = new JButton(text);
        link.setContentAreaFilled(false);
        link.setBorderPainted(false);
        link.setFocusPainted(false);
        link.setForeground(Color.WHITE);
        link.setFont(font(Font.PLAIN, 13));
        return link;
    }

    private static Image loadImage(String name) {
        return new ImageIcon(login.class.getResource(name)).getImage();
    }

    private static Font font(int style, int size) {
        return new Font("Segoe UI", style, size);
    }

    private static Graphics2D smooth(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        return g2;
    }
}