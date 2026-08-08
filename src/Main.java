import java.util.List;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

/*
// Test case: Basic object function Assign table
        Waiter waiter = new Waiter("W10001", "Alice", "pass123");
        waiter.assignTable("A1");
        waiter.assignTable("A2");

        System.out.println(waiter.getName());
        System.out.println(waiter.getRole());
        System.out.println(waiter.getAssignedTables());


// Test case: FileManager

        List<Employee> employees = FileManager.loadEmployees();

        for (Employee e : employees) {
            System.out.println(
                    e.getEmployeeId() + " | " +
                            e.getName() + " | " +
                            e.getRole()
            );
        }
        //Test case: Login

        Employee loggedIn = Login.login("W10001", "pass123");

        if (loggedIn != null) {
           System.out.println("\nLogin success:");
            System.out.println("Name: " + loggedIn.getName());
            System.out.println("Role: " + loggedIn.getRole());
        } 
        else {
        System.out.println("Login failed.");
        }   
        
        
        //Test case: Load Menu
        List<MenuItem> menuItems = FileManager.loadMenuItems();

        for (MenuItem item : menuItems) {
            System.out.println(
                item.getName() + " | " +
                item.getCategory() + " | $" +
                item.getPrice()
            );
        }
        
        Order order = new Order("A1", "W10001");

        order.addItem(menuItems.get(0));
        order.addItem(menuItems.get(2));

        System.out.println("\nOrder for Table: " + order.getTableId());
        System.out.println("Waiter ID: " + order.getWaiterId());

        for (MenuItem item : order.getItems()) {
            System.out.println("- " + item.getName() + " $" + item.getPrice());
        }   

        System.out.println("Total: $" + order.getTotal() + "\n");


        //Test Case: Tables
        List<Table> tables = FileManager.loadTables();

        for (Table t : tables) {
            System.out.println(
                    t.getTableId() + " | " +
                    t.getStatus() + " | Seats: " +
                    t.getseats()
            );
        }


        // Test Case: Waiter Assigned Table Status
        System.out.println("\nWAITER ASSIGNED TABLE STATUS ");

        for (Table t : tables) {
            if (waiter.getAssignedTables().contains(t.getTableId())) {
                System.out.println(
                        t.getTableId() + " | " +
                        t.getStatus() + " | Seats: " +
                        t.getseats()
                );
            }
        }
            // Test Case: Update Table Status
        System.out.println("\nUPDATE TABLE STATUS");

        Table firstTable = tables.get(0);

        System.out.println("Before: " + firstTable.getTableId() + " | " + firstTable.getStatus());

        firstTable.setStatus("OCCUPIED");

        System.out.println("After: " + firstTable.getTableId() + " | " + firstTable.getStatus());

        FileManager.saveTables(tables);
        System.out.println("Updated table status saved to file.");

       
       
        System.out.println("\nMANAGER ADD SEATS");

        Table tableToUpdate = tables.get(0);

        System.out.println("Before seats: " + tableToUpdate.getTableId() + " | " + tableToUpdate.getseats());

        tableToUpdate.setSeats(6);

        System.out.println("After seats: " + tableToUpdate.getTableId() + " | " + tableToUpdate.getseats());

        FileManager.saveTables(tables);



        System.out.println("\nJOIN TABLES");

        Table table1 = tables.get(0); // A1
        Table table2 = tables.get(1); // A2

        int combinedSeats = table1.getseats() + table2.getseats();

        table1.setSeats(combinedSeats);
        table1.setStatus("OCCUPIED");

        table2.setStatus("JOINED");

        System.out.println(table1.getTableId() + " now has " + table1.getseats() + " seats and status " + table1.getStatus());
        System.out.println(table2.getTableId() + " status is now " + table2.getStatus());

        FileManager.saveTables(tables);
*/

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });


    }
}
