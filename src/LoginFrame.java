import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField employeeIdField;
    private JPasswordField passwordField;
    private JButton loginButton;

    
        public LoginFrame() {
            setTitle("J's Restaurant Automation - Login");
            setSize(920, 660);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setResizable(false);

            JPanel background = new JPanel(new BorderLayout());
            background.setBackground(new Color(30, 60, 114)); // navy-ish
            background.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

            JLabel titleLabel = new JLabel("J's Corner Restaurant", SwingConstants.CENTER);
            titleLabel.setFont(new Font("Serif", Font.BOLD, 32));
            titleLabel.setForeground(Color.WHITE);


            JLabel subtitleLabel = new JLabel("Employee Login", SwingConstants.CENTER);
            subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 18));
            subtitleLabel.setForeground(Color.LIGHT_GRAY);

            JPanel titlePanel = new JPanel(new GridLayout(2, 1));
            titlePanel.setOpaque(false);
            titlePanel.add(titleLabel);
            titlePanel.add(subtitleLabel);

            JPanel cardPanel = new JPanel(new GridLayout(5, 1, 10, 10));
            cardPanel.setBackground(Color.WHITE);
            cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 140, 100), 2),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
            ));

            JLabel idLabel = new JLabel("Employee ID:");
            idLabel.setFont(new Font("Arial", Font.BOLD, 14));

            employeeIdField = new JTextField();
            employeeIdField.setFont(new Font("Arial", Font.PLAIN, 14));

            JLabel passwordLabel = new JLabel("Password:");
            passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));

            passwordField = new JPasswordField();
            passwordField.setFont(new Font("Arial", Font.PLAIN, 14));

            loginButton = new JButton("Login");
            loginButton.setFont(new Font("Arial", Font.BOLD, 16));
            loginButton.setBackground(new Color(120, 70, 35));
            loginButton.setForeground(Color.WHITE);
            loginButton.setFocusPainted(false);

            cardPanel.add(idLabel);
            cardPanel.add(employeeIdField);
            cardPanel.add(passwordLabel);
            cardPanel.add(passwordField);
            cardPanel.add(loginButton);

            JLabel infoLabel = new JLabel(
                    "<html><center>" +
                            "680 Arntson Dr, Marietta, GA<br>" +
                            "(470) 555-1212<br><br>" +

                            "<b>Hours:</b><br>" +
                            "Sat: 11AM–9:30PM<br>" +
                            "Sun: Closed<br>" +
                            "Mon: 11AM–9:30PM<br>" +
                            "Tue: 11AM–9:30PM<br>" +
                            "Wed: 11:30AM–9:30PM<br>" +
                            "Thu: 11AM–9:30PM<br>" +
                            "Fri: 11AM–9:30PM" +
                            "</center></html>",
                    SwingConstants.CENTER
            );
            infoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            infoLabel.setForeground(Color.LIGHT_GRAY);

            background.add(titlePanel, BorderLayout.NORTH);
            background.add(cardPanel, BorderLayout.CENTER);
            background.add(infoLabel, BorderLayout.SOUTH);

            add(background);

            loginButton.addActionListener(e -> handleLogin());
        }


    private void handleLogin() {
        String employeeId = employeeIdField.getText().trim();
        String password = new String(passwordField.getPassword());
    


        if (employeeId.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both employee ID and password.",
                    "Missing Login Information",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        Employee employee = Login.login(employeeId, password);

        if (employee == null) {
            ActivityLogger.log(employeeId, "Failed login attempt");
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid employee ID or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE

            );
            return;
        }
        ActivityLogger.log(employee.getEmployeeId(), "Logged in");

        JOptionPane.showMessageDialog(
                this,
                "Welcome, " + employee.getName() + "!"
        );

        if (employee.getRole().equalsIgnoreCase("Manager")) {
            new ManagerFrame(employee);
            dispose();
        } else if (employee.getRole().equalsIgnoreCase("Waiter")) {
            new WaiterFrame(employee);
            dispose();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "This role does not have a screen in Sprint 2 yet.",
                    "Access Limited",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
    
}