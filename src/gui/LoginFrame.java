package gui;

import models.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * LoginFrame provides authentication interface for students and administrators.
 * Students can log in with their credentials to access the StudentFrame.
 * Administrators can use "admin"/"admin" to access the AdminFrame.
 */
public class LoginFrame extends JFrame {
    private Library library;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    // Define fonts for consistent sizing
    private static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 28);
    private static final Font LABEL_FONT = new Font("Arial", Font.PLAIN, 18);
    private static final Font FIELD_FONT = new Font("Arial", Font.PLAIN, 18);
    private static final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 18);
    private static final Font INFO_FONT = new Font("Arial", Font.PLAIN, 14);

    public LoginFrame(Library library) {
        this.library = library;
        initializeGUI();
    }

    private void initializeGUI() {
        setTitle("University Library - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        setMinimumSize(new Dimension(500, 400));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel titleLabel = new JLabel("University Multimedia Library");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.weightx = 1.0;
        add(titleLabel, gbc);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Please login to continue");
        subtitleLabel.setFont(INFO_FONT);
        subtitleLabel.setForeground(Color.GRAY);
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 1;
        gbc.insets = new Insets(5, 20, 20, 20);
        add(subtitleLabel, gbc);

        // Username label
        gbc.gridwidth = 1;
        gbc.weightx = 0.3;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 20, 10, 10);
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(LABEL_FONT);
        add(usernameLabel, gbc);

        // Username field
        usernameField = new JTextField(25);
        usernameField.setFont(FIELD_FONT);
        usernameField.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(10, 10, 10, 20);
        add(usernameField, gbc);

        // Password label
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.3;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(10, 20, 10, 10);
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(LABEL_FONT);
        add(passwordLabel, gbc);

        // Password field
        passwordField = new JPasswordField(25);
        passwordField.setFont(FIELD_FONT);
        passwordField.setPreferredSize(new Dimension(300, 40));
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(10, 10, 10, 20);
        add(passwordField, gbc);

        // Login button
        loginButton = new JButton("Login");
        loginButton.setFont(BUTTON_FONT);
        loginButton.setPreferredSize(new Dimension(200, 50));
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new Insets(25, 20, 15, 20);
        add(loginButton, gbc);

        // Add action listeners
        loginButton.addActionListener(new LoginActionListener());
        passwordField.addActionListener(new LoginActionListener());

        // Info label
        JLabel infoLabel = new JLabel("<html><center>Use your student credentials<br>or admin/admin for administration</center></html>");
        infoLabel.setFont(INFO_FONT);
        infoLabel.setForeground(Color.GRAY);
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 5;
        gbc.insets = new Insets(10, 20, 20, 20);
        add(infoLabel, gbc);

        // Set size and center
        setSize(550, 450);
        setLocationRelativeTo(null);

        // Focus on username field
        usernameField.requestFocusInWindow();
    }

    private class LoginActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty()) {
                showError("Please enter a username");
                usernameField.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                showError("Please enter a password");
                passwordField.requestFocus();
                return;
            }

            // Check for admin credentials
            if ("admin".equals(username) && "admin".equals(password)) {
                openAdminFrame();
                return;
            }

            // Check for student credentials
            Student student = validateStudentCredentials(username, password);
            if (student != null) {
                openStudentFrame(student);
                return;
            }

            // Invalid credentials
            showError("Invalid username or password");
            passwordField.setText("");
            passwordField.requestFocus();
        }
    }

    private Student validateStudentCredentials(String username, String password) {
        // Use findStudentByUsername to get the ACTUAL student object
        // (not a copy) so that Observer pattern notifications are accessible
        Student student = library.findStudentByUsername(username);

        if (student != null && student.getPassword().equals(password)) {
            return student;
        }
        return null;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Login Error", JOptionPane.ERROR_MESSAGE);
    }

    private void openStudentFrame(Student student) {
        SwingUtilities.invokeLater(() -> {
            new StudentFrame(library, student).setVisible(true);
            dispose();
        });
    }

    private void openAdminFrame() {
        SwingUtilities.invokeLater(() -> {
            new AdminFrame(library).setVisible(true);
            dispose();
        });
    }
}
