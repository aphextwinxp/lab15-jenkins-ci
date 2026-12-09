package kz.lab15;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
class OrderServiceTest {

    private OrderService service;

    @BeforeEach
    void setUp() {
        service = new OrderService();
    }

    @Test
    void emptyOrderHasZeroTotals() {
        assertEquals(0, service.itemsCount());
        assertEquals(0.0, service.subtotal(), 1e-9);
        assertEquals(0.0, service.total(), 1e-9);
    }

    @Test
    @Tag("smoke")
    void subtotalMultipliesPriceByQuantity() {
        service.addItem(new OrderItem("Pen", 10.0, 2));
        assertEquals(20.0, service.subtotal(), 1e-9);
        assertEquals(2, service.itemsCount());
    }

    @Test
    void noDiscountBelowOneHundred() {
        service.addItem(new OrderItem("Book", 99.0, 1));
        assertEquals(0.0, service.discount(), 1e-9);
    }

    @Test
    @Tag("smoke")
    void tenPercentDiscountAtOneHundred() {
        service.addItem(new OrderItem("Bag", 100.0, 1));
        assertEquals(10.0, service.discount(), 1e-9);
        assertEquals(90.0, service.total(), 1e-9);
    }

    @Test
    @Tag("smoke")
    void fifteenPercentDiscountAtFiveHundred() {
        service.addItem(new OrderItem("Chair", 250.0, 2));
        assertEquals(75.0, service.discount(), 1e-9);
        assertEquals(425.0, service.total(), 1e-9);
    }

    @Test
    void couponSave5ReducesTotal() {
        service.addItem(new OrderItem("Bag", 100.0, 1));
        assertEquals(85.0, service.totalWithCoupon("SAVE5"), 1e-9);
    }

    @Test
    void unknownOrNullCouponDoesNotChangeTotal() {
        service.addItem(new OrderItem("Bag", 100.0, 1));
        assertEquals(90.0, service.totalWithCoupon("OTHER"), 1e-9);
        assertEquals(90.0, service.totalWithCoupon(null), 1e-9);
    }

    @Test
    void couponNeverMakesTotalNegative() {
        service.addItem(new OrderItem("Gum", 3.0, 1));
        assertEquals(0.0, service.totalWithCoupon("SAVE5"), 1e-9);
    }

    @Test
    void addingNullItemThrows() {
        assertThrows(NullPointerException.class, () -> service.addItem(null));
    }

    @Test
    void orderItemRejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem(" ", 1.0, 1));
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("A", -1.0, 1));
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("A", 1.0, 0));
    }
}