package model;

public class Item {
    private final int quantity;
    private final String name;
    private final double price;
    private final boolean imported;
    private final Category category;

    public Item(int quantity, String name, double price, boolean imported, Category category) {
        this.quantity = quantity;
        this.name = name;
        this.price = price;
        this.imported = imported;
        this.category = category;
    }

    public int getQuantity() { return quantity; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isImported() { return imported; }
    public Category getCategory() { return category; }

    public boolean isExempt() {
        return category == Category.BOOKS ||
                category == Category.FOOD ||
                category == Category.MEDICAL;
    }
}
