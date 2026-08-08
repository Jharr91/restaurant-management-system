import java.util.ArrayList;
import java.util.List;

public class Waiter extends Employee {
    private List<String> assignedTables;

    // Constructor to create a waiter
    public Waiter(String employeeId, String name, String password) {
        super(employeeId, name, password, "Waiter");
        assignedTables = new ArrayList<>();
    }

    public List<String> getAssignedTables() {
        return assignedTables;
    } // Returns the list of assigned tables

    public void assignTable(String tableId) {
        assignedTables.add(tableId);
    } // Assigns a new table to the waiter

    public void setAssignedTables(List<String> tables) { // Sets the entire list of assigned tables
        this.assignedTables = tables;
    }

}