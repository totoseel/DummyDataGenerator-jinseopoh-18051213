package org.example.dummydatagenerator.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderStatusTest {

    @Test
    void fromString_대문자_파싱() {
        assertEquals(OrderStatus.PENDING, OrderStatus.fromString("PENDING"));
        assertEquals(OrderStatus.IN_PROGRESS, OrderStatus.fromString("IN_PROGRESS"));
        assertEquals(OrderStatus.COMPLETED, OrderStatus.fromString("COMPLETED"));
        assertEquals(OrderStatus.CANCELLED, OrderStatus.fromString("CANCELLED"));
    }

    @Test
    void fromString_소문자_파싱() {
        assertEquals(OrderStatus.PENDING, OrderStatus.fromString("pending"));
    }

    @Test
    void fromString_공백_trim() {
        assertEquals(OrderStatus.COMPLETED, OrderStatus.fromString("  COMPLETED  "));
    }

    @Test
    void fromString_null이면_예외() {
        assertThrows(IllegalArgumentException.class, () -> OrderStatus.fromString(null));
    }

    @Test
    void fromString_공백이면_예외() {
        assertThrows(IllegalArgumentException.class, () -> OrderStatus.fromString("  "));
    }

    @Test
    void fromString_알수없는_값이면_예외() {
        assertThrows(IllegalArgumentException.class, () -> OrderStatus.fromString("UNKNOWN"));
    }
}
