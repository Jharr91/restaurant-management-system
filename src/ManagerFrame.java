import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ManagerFrame extends JFrame {

    private Employee manager;
    private DefaultListModel<String> employeeListModel;
    private JList<String> employeeList;

    public ManagerFrame(Employee employee) {
        this.manager = employee;

        setTitle("Manager Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());

        // --- TOP BAR ---
        JPanel topPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel(
                "Manager: " + manager.getName(),
                SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JButton logoutButton = new JButton("Logout");

        logoutButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        topPanel.add(title, BorderLayout.CENTER);
        topPanel.add(logoutButton, BorderLayout.EAST);

        panel.add(topPanel, BorderLayout.NORTH);

        // Employee list
        employeeListModel = new DefaultListModel<>();
        employeeList = new JList<>(employeeListModel);
        loadEmployees();

        panel.add(new JScrollPane(employeeList), BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();

        JButton addButton = new JButton("Add Employee");
        JButton editButton = new JButton("Edit Employee");
        JButton assignButton = new JButton("Assign Tables");
        JButton logButton = new JButton("View Activity Log");
        JButton refreshButton = new JButton("Refresh");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(assignButton);
        buttonPanel.add(logButton);
        buttonPanel.add(refreshButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        add(panel);

        // Button actions
        addButton.addActionListener(e -> addEmployee());
        editButton.addActionListener(e -> editEmployee());
        assignButton.addActionListener(e -> assignTables());
        logButton.addActionListener(e -> viewLog());
        refreshButton.addActionListener(e -> loadEmployees());

        setSize(700, 500);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadEmployees() {
        employeeListModel.clear();

        List<Employee> employees = FileManager.loadEmployees();

        for (Employee e : employees) {
            employeeListModel.addElement(
                    e.getEmployeeId() + " - " + e.getName() + " (" + e.getRole() + ")"
            );
        }
    }

    private void editEmployee() {
        int index = employeeList.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select an employee first.");
            return;
        }

        List<Employee> employees = FileManager.loadEmployees();
        Employee selected = employees.get(index);

        String newName = JOptionPane.showInputDialog("New name:", selected.getName());
        String newPassword = JOptionPane.showInputDialog("New password:", selected.getPassword());

        if (newName == null || newPassword == null) return;

        selected.setName(newName);
        selected.setPassword(newPassword);

        FileManager.saveAllEmployees(employees);

        ActivityLogger.log(manager.getEmployeeId(), "Edited employee: " + selected.getEmployeeId());

        loadEmployees();
    }

    private void addEmployee() {
        String id = JOptionPane.showInputDialog("Enter Employee ID:");
        String name = JOptionPane.showInputDialog("Enter Name:");
        String password = JOptionPane.showInputDialog("Enter Password:");

        String[] roles = {"Manager", "Waiter", "Cook"};
        String role = (String) JOptionPane.showInputDialog(
                this,
                "Select Role:",
                "Role",
                JOptionPane.PLAIN_MESSAGE,
                null,
                roles,
                roles[0]
        );

        if (id == null || name == null || password == null || role == null) return;

        String newLine = id + "," + name + "," + password + "," + role;

        FileManager.appendEmployee(newLine);

        ActivityLogger.log(manager.getEmployeeId(), "Added employee: " + id);

        loadEmployees();
    }

    private void assignTables() {
        int index = employeeList.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Select a waiter first.");
            return;
        }

        List<Employee> employees = FileManager.loadEmployees();
        Employee selected = employees.get(index);

        if (!(selected instanceof Waiter)) {
            JOptionPane.showMessageDialog(this, "Selected employee is not a waiter.");
            return;
        }

        Waiter waiter = (Waiter) selected;

        String input = JOptionPane.showInputDialog(
                "Enter tables (example: A1,A2,B1):"
        );

        if (input == null || input.isEmpty()) return;

        String[] tableArray = input.split(",");

        List<String> assigned = new java.util.ArrayList<>();
        for (String t : tableArray) {
            assigned.add(t.trim());
        }

        waiter.setAssignedTables(assigned);

        FileManager.saveAllEmployees(employees);
        loadEmployees();

        JOptionPane.showMessageDialog(this, "Tables assigned.");

        ActivityLogger.log(manager.getEmployeeId(), "Assigned tables to waiter: " + waiter.getEmployeeId());
    }

    private void viewLog() {
        StringBuilder logContent = new StringBuilder();

        try (java.io.BufferedReader br = new java.io.BufferedReader(
                new java.io.FileReader("data/activity_log.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                logContent.append(line).append("\n");
            }

        } catch (Exception e) {
            logContent.append("Error reading log file.");
        }

        JTextArea textArea = new JTextArea(logContent.toString());
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));

        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Activity Log",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}