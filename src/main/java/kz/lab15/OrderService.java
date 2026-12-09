package kz.lab15;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class OrderService {

    private final List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(Objects.requireNonNull(item, "item"));
    }

    public int itemsCount() {
        int count = 0;
        for (OrderItem item : items) {
            count += item.quantity();
        }
        return count;
    }

    public double subtotal() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.lineTotal();
        }
        return sum;
    }

    public double discount() {
        double sub = subtotal();
        if (sub >= 500) {
            return sub * 0.15;
        }
        if (sub >= 100) {
            return sub * 0.10;
        }
        return 0;
    }

    public double total() {
        return subtotal() - discount();
    }

    public double totalWithCoupon(String coupon) {
        if ("SAVE5".equals(coupon)) {
            return Math.max(0, total() - 5);
        }
        return total();
    }
}