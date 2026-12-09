package kz.lab15;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
class OrderServiceIT {

    @Test
    void fullOrderWithSeveralItemsAndCoupon() {
        OrderService service = new OrderService();
        service.addItem(new OrderItem("Laptop", 400.0, 1));
        service.addItem(new OrderItem("Mouse", 50.0, 2));

        assertEquals(3, service.itemsCount());
        assertEquals(500.0, service.subtotal(), 1e-9);
        assertEquals(75.0, service.discount(), 1e-9);
        assertEquals(425.0, service.total(), 1e-9);
        assertEquals(420.0, service.totalWithCoupon("SAVE5"), 1e-9);
    }

    @Test
    void orderIsRecalculatedAfterEachAddition() {
        OrderService service = new OrderService();
        service.addItem(new OrderItem("Pen", 40.0, 2));
        assertEquals(80.0, service.total(), 1e-9);

        service.addItem(new OrderItem("Notebook", 20.0, 1));
        assertEquals(90.0, service.total(), 1e-9);
    }

    @Test
    void validatorAndOrderWorkTogether() {
        Validator validator = new Validator();
        OrderService service = new OrderService();
        String email = "buyer@example.com";
        if (validator.isValidEmail(email)) {
            service.addItem(new OrderItem("Phone", 200.0, 1));
        }
        assertEquals(180.0, service.total(), 1e-9);
    }
}