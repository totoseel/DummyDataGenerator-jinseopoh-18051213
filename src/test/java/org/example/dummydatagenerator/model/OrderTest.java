package org.example.dummydatagenerator.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    private final LocalDateTime NOW = LocalDateTime.of(2026, 6, 12, 9, 0, 0);

    private Order valid() {
        return new Order("ORD-001", "SMP-A1", OrderStatus.PENDING, 10, NOW);
    }

    @Test
    void 정상_생성() {
        Order o = valid();
        assertEquals("ORD-001", o.getOrderId());
        assertEquals("SMP-A1",  o.getSampleId());
        assertEquals(OrderStatus.PENDING, o.getStatus());
        assertEquals(10,  o.getQuantity());
        assertEquals(NOW, o.getCreatedAt());
    }

    @Test
    void toString_포함_확인() {
        assertTrue(valid().toString().contains("ORD-001"));
    }

    @Test
    void orderId_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order(null, "SMP-A1", OrderStatus.PENDING, 10, NOW));
    }

    @Test
    void orderId_공백이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("  ", "SMP-A1", OrderStatus.PENDING, 10, NOW));
    }

    @Test
    void sampleId_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("ORD-001", null, OrderStatus.PENDING, 10, NOW));
    }

    @Test
    void sampleId_공백이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("ORD-001", "  ", OrderStatus.PENDING, 10, NOW));
    }

    @Test
    void status_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("ORD-001", "SMP-A1", null, 10, NOW));
    }

    @Test
    void quantity_0이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("ORD-001", "SMP-A1", OrderStatus.PENDING, 0, NOW));
    }

    @Test
    void quantity_음수이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("ORD-001", "SMP-A1", OrderStatus.PENDING, -1, NOW));
    }

    @Test
    void createdAt_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("ORD-001", "SMP-A1", OrderStatus.PENDING, 10, null));
    }
}
