public class MenuItem {
    private String name;
    private String category;
    private double price;


    // Constructor to create a menu item
    public MenuItem(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() {
        return name;
    }  // Returns the name of the item

    public String getCategory() {
        return category;
    } // Returns the category of the item

    public double getPrice() {
        return price;
    }  // Returns the price of the item
}
