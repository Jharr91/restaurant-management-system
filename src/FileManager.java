import java.io.*;
import java.util.*;

public class FileManager {

    private static final String EMPLOYEE_FILE = "data/employees.txt";

    public static List<Employee> loadEmployees() {
        List<Employee> employees = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(EMPLOYEE_FILE))) {
            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");

                // Skip bad lines (important)
                if (parts.length < 4) {
                    System.out.println("Skipping invalid employee line: " + line);
                    continue;
                }

                String id = parts[0];
                String name = parts[1];
                String password = parts[2];
                String role = parts[3];

                Employee emp;

                // --- HANDLE WAITER ---
                if (role.equalsIgnoreCase("Waiter")) {
                    Waiter w = new Waiter(id, name, password);

                    // Load assigned tables if present
                    if (parts.length == 5) {
                        String[] tableArray = parts[4].split("\\|");

                        List<String> assignedTables = new ArrayList<>();
                        for (String t : tableArray) {
                            if (!t.trim().isEmpty()) {
                                assignedTables.add(t.trim());
                            }
                        }

                        w.setAssignedTables(assignedTables);
                    }

                    emp = w;

                    // --- HANDLE COOK ---
                } else if (role.equalsIgnoreCase("Cook")) {
                    emp = new Cook(id, name, password);

                    // --- HANDLE MANAGER ---
                } else {
                    emp = new Manager(id, name, password);
                }

                employees.add(emp);
            }

        } catch (IOException e) {
            System.out.println("Error reading employee file.");
            e.printStackTrace();
        }

        return employees;
    }
    
    public static List<MenuItem> loadMenuItems() {
    List<MenuItem> menuItems = new ArrayList<>();

    try (BufferedReader br = new BufferedReader(new FileReader("data/menu.txt"))) {
        String line;

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");

            String name = parts[0];
            String category = parts[1];
            double price = Double.parseDouble(parts[2]);

            MenuItem item = new MenuItem(name, category, price);
            menuItems.add(item);
        }

    } catch (IOException e) {
        System.out.println("Error reading menu file.");
        e.printStackTrace();
    }

    return menuItems;
}
public static List<Table> loadTables() {
    List<Table> tables = new ArrayList<>();

    try (BufferedReader br = new BufferedReader(new FileReader("data/tables.txt"))) {
        String line;

        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;

            String[] parts = line.split(",");

            String tableId = parts[0].trim();
            String status = parts[1].trim();
            int seats = Integer.parseInt(parts[2].trim());

            Table table = new Table(tableId, status, seats);
            tables.add(table);
        }

    } catch (IOException e) {
        System.out.println("Error reading table file.");
        e.printStackTrace();
    }

    return tables;
}
public static void saveTables(List<Table> tables) {
    try (PrintWriter pw = new PrintWriter(new FileWriter("data/tables.txt"))) {

        for (Table t : tables) {
            pw.println(
                    t.getTableId() + "," +
                    t.getStatus() + "," +
                    t.getseats()
            );
        }

    } catch (IOException e) {
        System.out.println("Error saving table file.");
        e.printStackTrace();
    }
}

    public static void appendEmployee(String line) {
        try {
            File file = new File(EMPLOYEE_FILE);

            boolean needsNewLine = file.length() > 0;

            try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
                if (raf.length() > 0) {
                    raf.seek(raf.length() - 1);
                    char lastChar = (char) raf.read();

                    if (lastChar == '\n' || lastChar == '\r') {
                        needsNewLine = false;
                    }
                }
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
                if (needsNewLine) {
                    bw.newLine();
                }

                bw.write(line);
                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveAllEmployees(List<Employee> employees) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(EMPLOYEE_FILE))) {

            for (Employee e : employees) {

                String line;

                // --- HANDLE WAITER ---
                if (e instanceof Waiter) {
                    Waiter w = (Waiter) e;

                    String tables = "";

                    if (w.getAssignedTables() != null && !w.getAssignedTables().isEmpty()) {
                        tables = String.join("|", w.getAssignedTables());
                    }

                    line = e.getEmployeeId() + "," +
                            e.getName() + "," +
                            e.getPassword() + "," +
                            e.getRole();

                    if (!tables.isEmpty()) {
                        line += "," + tables;
                    }

                    // --- OTHER ROLES ---
                } else {
                    line = e.getEmployeeId() + "," +
                            e.getName() + "," +
                            e.getPassword() + "," +
                            e.getRole();
                }

                bw.write(line);
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving employee file.");
            e.printStackTrace();
        }
    }
}