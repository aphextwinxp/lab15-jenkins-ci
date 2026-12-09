package kz.lab15;

public record OrderItem(String name, double price, int quantity) {

    public OrderItem {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price must be >= 0");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    public double lineTotal() {
        return price * quantity;
    }
}