package view;

import controller.AuthController;
import javax.swing.*;
import java.awt.*;

/**
 * RegisterFrame - User registration interface
 * @author Your Name
 */
public class RegisterFrame extends JFrame {
    
    private final AuthController authController;
    private final LoginFrame loginFrame;
    
    // Components
    private JTextField txtFullName;
    private JTextField txtEmail;
    private JTextField txtPhone;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;
    private JComboBox<String> cmbUserType;
    private JCheckBox chkShowPassword;
    private JButton btnRegister;
    private JButton btnClear;
    private JButton btnBackToLogin;
    
    /**
     * Constructor
     * @param loginFrame Reference to login frame
     */
    public RegisterFrame(LoginFrame loginFrame) {
        this.loginFrame = loginFrame;
        this.authController = new AuthController();
        initComponents();
        setLocationRelativeTo(null);
    }
    
    /**
     * Initializes UI components
     */
    private void initComponents() {
        setTitle("JaggaNepal - Register");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setPreferredSize(new Dimension(500, 650));
        setResizable(false);
        
        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(204, 204, 255));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(new Color(204, 204, 255));
        
        JLabel lblTitle = new JLabel("JaggaNepal");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 32));
        lblTitle.setForeground(new Color(255, 102, 102));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblSubtitle = new JLabel("Property Management System");
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        lblSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        headerPanel.add(lblTitle);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        headerPanel.add(lblSubtitle);
        
        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(new Color(204, 255, 102));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel lblFormTitle = new JLabel("Create New Account");
        lblFormTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblFormTitle.setForeground(new Color(255, 51, 51));
        lblFormTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        formPanel.add(lblFormTitle);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Full Name
        formPanel.add(createLabel("Full Name:"));
        txtFullName = new JTextField();
        txtFullName.setPreferredSize(new Dimension(350, 35));
        txtFullName.setMaximumSize(new Dimension(350, 35));
        formPanel.add(txtFullName);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Email
        formPanel.add(createLabel("Email:"));
        txtEmail = new JTextField();
        txtEmail.setPreferredSize(new Dimension(350, 35));
        txtEmail.setMaximumSize(new Dimension(350, 35));
        formPanel.add(txtEmail);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Phone
        formPanel.add(createLabel("Phone Number:"));
        txtPhone = new JTextField();
        txtPhone.setPreferredSize(new Dimension(350, 35));
        txtPhone.setMaximumSize(new Dimension(350, 35));
        formPanel.add(txtPhone);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Username
        formPanel.add(createLabel("Username:"));
        txtUsername = new JTextField();
        txtUsername.setPreferredSize(new Dimension(350, 35));
        txtUsername.setMaximumSize(new Dimension(350, 35));
        formPanel.add(txtUsername);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Password
        formPanel.add(createLabel("Password:"));
        txtPassword = new JPasswordField();
        txtPassword.setPreferredSize(new Dimension(350, 35));
        txtPassword.setMaximumSize(new Dimension(350, 35));
        formPanel.add(txtPassword);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Confirm Password
        formPanel.add(createLabel("Confirm Password:"));
        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setPreferredSize(new Dimension(350, 35));
        txtConfirmPassword.setMaximumSize(new Dimension(350, 35));
        formPanel.add(txtConfirmPassword);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // User Type
        formPanel.add(createLabel("Register as:"));
        String[] userTypes = {"Owner", "Buyer"};
        cmbUserType = new JComboBox<>(userTypes);
        cmbUserType.setPreferredSize(new Dimension(350, 35));
        cmbUserType.setMaximumSize(new Dimension(350, 35));
        formPanel.add(cmbUserType);
        formPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Show Password Checkbox
        chkShowPassword = new JCheckBox("Show Password");
        chkShowPassword.setBackground(new Color(204, 255, 102));
        chkShowPassword.addActionListener(e -> togglePasswordVisibility());
        formPanel.add(chkShowPassword);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Buttons Panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonsPanel.setBackground(new Color(204, 255, 102));
        
        btnRegister = new JButton("REGISTER");
        btnRegister.setPreferredSize(new Dimension(160, 40));
        btnRegister.setBackground(new Color(0, 255, 255));
        btnRegister.setFont(new Font("Dialog", Font.BOLD, 14));
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegister.addActionListener(e -> handleRegister());
        
        btnClear = new JButton("CLEAR");
        btnClear.setPreferredSize(new Dimension(160, 40));
        btnClear.setFont(new Font("Dialog", Font.PLAIN, 14));
        btnClear.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnClear.addActionListener(e -> clearFields());
        
        buttonsPanel.add(btnRegister);
        buttonsPanel.add(btnClear);
        
        formPanel.add(buttonsPanel);
        
        // Footer Panel
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(new Color(204, 204, 255));
        
        JLabel lblHaveAccount = new JLabel("Already have an account?");
        btnBackToLogin = new JButton("Login Here");
        btnBackToLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBackToLogin.addActionListener(e -> backToLogin());
        
        footerPanel.add(lblHaveAccount);
        footerPanel.add(btnBackToLogin);
        
        // Add all panels to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        pack();
    }
    
    /**
     * Creates a formatted label
     */
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
    
    /**
     * Toggles password visibility
     */
    private void togglePasswordVisibility() {
        if (chkShowPassword.isSelected()) {
            txtPassword.setEchoChar((char) 0);
            txtConfirmPassword.setEchoChar((char) 0);
        } else {
            txtPassword.setEchoChar('•');
            txtConfirmPassword.setEchoChar('•');
        }
    }
    
    /**
     * Handles registration process
     */
    private void handleRegister() {
        String fullName = txtFullName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());
        String userType = (String) cmbUserType.getSelectedItem();
        
        // Check if passwords match
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this,
                "Passwords do not match!\nPlease re-enter your password.",
                "Password Mismatch",
                JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtConfirmPassword.setText("");
            txtPassword.requestFocus();
            return;
        }
        
        try {
            // Attempt to register
            boolean success = authController.register(username, password, fullName, 
                                                     email, phone, userType);
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "Account created successfully!\nYou can now login with your credentials.",
                    "Registration Successful",
                    JOptionPane.INFORMATION_MESSAGE);
                backToLogin();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Username '" + username + "' already exists.\nPlease choose a different username.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE);
                txtUsername.setText("");
                txtUsername.requestFocus();
            }
            
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                ex.getMessage(),
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
        }
    }
    
    /**
     * Clears all input fields
     */
    private void clearFields() {
        txtFullName.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtConfirmPassword.setText("");
        cmbUserType.setSelectedIndex(0);
        chkShowPassword.setSelected(false);
        togglePasswordVisibility();
        txtFullName.requestFocus();
    }
    
    /**
     * Returns to login screen
     */
    private void backToLogin() {
        this.dispose();
        loginFrame.setVisible(true);
    }
}