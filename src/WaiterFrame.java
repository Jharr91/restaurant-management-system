import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class WaiterFrame extends JFrame {

    private java.util.Map<String, java.util.List<MenuItem>> tableOrders = new java.util.HashMap<>();
    private Employee waiter;
    private List<Table> tables;

    public WaiterFrame(Employee employee) {
        this.waiter = employee;
        this.tables = new ArrayList<>();

        setTitle("Waiter Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadTables();

        JPanel panel = new JPanel(new BorderLayout());

// --- TOP BAR (TITLE + LOGOUT BUTTON) ---
        JPanel topPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel(
                "Welcome " + waiter.getName() + " - Select a Table",
                SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JButton logoutButton = new JButton("Logout");

        logoutButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

// Add title and logout button to top panel
        topPanel.add(title, BorderLayout.CENTER);
        topPanel.add(logoutButton, BorderLayout.EAST);

// Add top panel to main panel
        panel.add(topPanel, BorderLayout.NORTH);

        JPanel tablePanel = new JPanel(new GridLayout(0, 3, 20, 20));
        tablePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        for (Table table : tables) {
            JButton tableButton = new JButton(table.getTableId());
            tableButton.setFont(new Font("Arial", Font.BOLD, 18));

            // COLOR LOGIC
            switch (table.getStatus()) {
                case "OPEN":
                    tableButton.setBackground(Color.GREEN);
                    break;
                case "OCCUPIED":
                    tableButton.setBackground(Color.YELLOW);
                    break;
                case "DIRTY":
                    tableButton.setBackground(Color.RED);
                    break;
                case "JOINED":
                    tableButton.setBackground(Color.GRAY);
                    tableButton.setEnabled(false);
                    break;
            }

            tableButton.setOpaque(true);
            tableButton.setBorderPainted(false);

            tableButton.addActionListener(e -> openTable(table));

            tablePanel.add(tableButton);
        }

        panel.add(tablePanel, BorderLayout.CENTER);

        add(panel);
        setVisible(true);



    }

    private void loadTables() {
        tables.clear();

        List<Table> allTables = FileManager.loadTables();

        if (waiter instanceof Waiter) {
            Waiter w = (Waiter) waiter;

            for (Table t : allTables) {
                if (w.getAssignedTables().contains(t.getTableId())) {
                    tables.add(t);
                }
            }
        }
    }

    private void openTable(Table table) {
        String[] options = {"Add Item", "View Order", "Mark Dirty", "Clear Table", "Back"};

        int choice = JOptionPane.showOptionDialog(
                this,
                "Table " + table.getTableId(),
                "Table Options",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) {
            addItemToTable(table);
        } else if (choice == 1) {
            viewOrder(table);
        } if (choice == 2) {
            table.setStatus("DIRTY");
            refreshTableButtons();
        }

        if (choice == 3) {
            table.setStatus("OPEN");
            tableOrders.remove(table.getTableId());
            refreshTableButtons();
        }
    }

    private java.util.List<MenuItem> getMenuItems() {
        java.util.List<MenuItem> menu = new java.util.ArrayList<>();

        menu.add(new MenuItem("Chicken Nachos", "Appetizer", 8.50));
        menu.add(new MenuItem("Caesar Salad", "Salad", 7.50));
        menu.add(new MenuItem("Shrimp & Grits", "Entree", 13.50));
        menu.add(new MenuItem("Bacon Cheeseburger", "Burger", 11.00));

        return menu;
    }

    private void addItemToTable(Table table) {
        String[] categories = {
                "Appetizers",
                "Salads",
                "Entrees",
                "Sides",
                "Sandwiches",
                "Burgers",
                "Beverages"
        };

        String selectedCategory = (String) JOptionPane.showInputDialog(
                this,
                "Select category:",
                "Menu Categories",
                JOptionPane.PLAIN_MESSAGE,
                null,
                categories,
                categories[0]
        );

        if (selectedCategory == null) return;

        java.util.List<MenuItem> menu = getMenuItemsByCategory(selectedCategory);

        String[] itemNames = new String[menu.size()];
        for (int i = 0; i < menu.size(); i++) {
            itemNames[i] = menu.get(i).getName() + " - $" + menu.get(i).getPrice();
        }

        String selectedItem = (String) JOptionPane.showInputDialog(
                this,
                "Select item:",
                selectedCategory,
                JOptionPane.PLAIN_MESSAGE,
                null,
                itemNames,
                itemNames[0]
        );

        if (selectedItem == null) return;

        MenuItem chosenItem = menu.get(0);

        for (int i = 0; i < itemNames.length; i++) {
            if (itemNames[i].equals(selectedItem)) {
                chosenItem = menu.get(i);
                break;
            }
        }

        tableOrders.putIfAbsent(table.getTableId(), new java.util.ArrayList<>());
        tableOrders.get(table.getTableId()).add(chosenItem);

        table.setStatus("OCCUPIED");

        System.out.println("NEW ORDER -> Table " + table.getTableId()
                + ": " + chosenItem.getName()
                + " ($" + chosenItem.getPrice() + ")");

        JOptionPane.showMessageDialog(
                this,
                chosenItem.getName() + " added to Table " + table.getTableId()

        );

        ActivityLogger.log(waiter.getEmployeeId(),
                "Added " + chosenItem.getName() + " to table " + table.getTableId());

        refreshTableButtons();
    }

    private void viewOrder(Table table) {
        java.util.List<MenuItem> order = tableOrders.get(table.getTableId());

        if (order == null || order.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No items ordered yet.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (MenuItem item : order) {
            sb.append(item.getName()).append(" - $").append(item.getPrice()).append("\n");
        }

        JOptionPane.showMessageDialog(this,
                sb.toString(),
                "Order for Table " + table.getTableId(),
                JOptionPane.INFORMATION_MESSAGE);
    }

    private java.util.List<MenuItem> getMenuItemsByCategory(String category) {
        java.util.List<MenuItem> menu = new java.util.ArrayList<>();

        if (category.equals("Appetizers")) {
            menu.add(new MenuItem("Chicken Nachos", "Appetizers", 8.50));
            menu.add(new MenuItem("Pork Nachos", "Appetizers", 8.50));
            menu.add(new MenuItem("Pork or Chicken Sliders", "Appetizers", 5.00));
            menu.add(new MenuItem("Catfish Bites", "Appetizers", 6.50));
            menu.add(new MenuItem("Fried Veggies", "Appetizers", 6.50));
        } else if (category.equals("Salads")) {
            menu.add(new MenuItem("House Salad", "Salads", 7.50));
            menu.add(new MenuItem("Wedge Salad", "Salads", 7.50));
            menu.add(new MenuItem("Caesar Salad", "Salads", 7.50));
            menu.add(new MenuItem("Sweet Potato Chicken Salad", "Salads", 11.50));
        } else if (category.equals("Entrees")) {
            menu.add(new MenuItem("Shrimp & Grits", "Entrees", 13.50));
            menu.add(new MenuItem("Sweet Tea Fried Chicken", "Entrees", 11.50));
            menu.add(new MenuItem("Caribbean Chicken", "Entrees", 11.50));
            menu.add(new MenuItem("Grilled Pork Chops", "Entrees", 11.00));
            menu.add(new MenuItem("New York Strip Steak", "Entrees", 17.00));
        } else if (category.equals("Sides")) {
            menu.add(new MenuItem("Curly Fries", "Sides", 2.50));
            menu.add(new MenuItem("Wing Chips", "Sides", 2.50));
            menu.add(new MenuItem("Sweet Potato Fries", "Sides", 2.50));
            menu.add(new MenuItem("Mac & Cheese", "Sides", 2.50));
        } else if (category.equals("Sandwiches")) {
            menu.add(new MenuItem("Grilled Cheese", "Sandwiches", 5.50));
            menu.add(new MenuItem("Chicken BLT&A", "Sandwiches", 10.00));
            menu.add(new MenuItem("Philly", "Sandwiches", 13.50));
            menu.add(new MenuItem("Club", "Sandwiches", 10.00));
        } else if (category.equals("Burgers")) {
            menu.add(new MenuItem("Bacon Cheeseburger", "Burgers", 11.00));
            menu.add(new MenuItem("Carolina Burger", "Burgers", 11.00));
            menu.add(new MenuItem("Portobello Burger", "Burgers", 8.50));
            menu.add(new MenuItem("Vegan Boca Burger", "Burgers", 10.50));
        } else if (category.equals("Beverages")) {
            menu.add(new MenuItem("Sweet / Unsweetened Tea", "Beverages", 2.00));
            menu.add(new MenuItem("Coke / Diet Coke", "Beverages", 2.00));
            menu.add(new MenuItem("Sprite", "Beverages", 2.00));
            menu.add(new MenuItem("Bottled Water", "Beverages", 2.00));
            menu.add(new MenuItem("Lemonade", "Beverages", 2.00));
        }

        return menu;
    }

    private void refreshTableButtons() {
        getContentPane().removeAll();

        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel(
                "Welcome " + waiter.getName() + " - Select a Table",
                SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 20));

        panel.add(title, BorderLayout.NORTH);

        JPanel tablePanel = new JPanel(new GridLayout(2, 2, 20, 20));
        tablePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        for (Table table : tables) {
            JButton tableButton = new JButton(table.getTableId());
            tableButton.setFont(new Font("Arial", Font.BOLD, 18));

            switch (table.getStatus()) {
                case "OPEN":
                    tableButton.setBackground(Color.GREEN);
                    break;
                case "OCCUPIED":
                    tableButton.setBackground(Color.YELLOW);
                    break;
                case "DIRTY":
                    tableButton.setBackground(Color.RED);
                    break;
            }

            tableButton.setOpaque(true);
            tableButton.setBorderPainted(false);
            tableButton.addActionListener(e -> openTable(table));

            tablePanel.add(tableButton);
        }

        panel.add(tablePanel, BorderLayout.CENTER);

        add(panel);
        revalidate();
        repaint();
    }



}