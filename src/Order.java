import java.util.ArrayList;
import java.util.List;

public class Order {
    private String tableId;
    private String waiterId;
    private List<MenuItem> items;

    // Constructor to create a new order
    public Order(String tableId, String waiterId) {
        this.tableId = tableId;
        this.waiterId = waiterId;
        this.items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    } // Adds a menu item to the order

    public String getTableId() {
        return tableId;
    } // Returns the table ID

    public String getWaiterId() {
        return waiterId;
    } // Returns the waiter ID

    public List<MenuItem> getItems() {
        return items;
    } // Returns all items in the order

    public double getTotal() { // Calculates total price of all items in the order
        double total = 0;

        for (MenuItem item : items) {
            total += item.getPrice();
        }

        return total;
    }
}