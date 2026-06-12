package org.example.dummydatagenerator.generator;

import org.example.dummydatagenerator.model.Order;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class RandomOrderGeneratorTest {

    @Test
    void 지정한_count만큼_생성된다() {
        List<Order> result = new RandomOrderGenerator(42L).generate(10, Collections.emptySet());
        assertEquals(10, result.size());
    }

    @Test
    void 생성된_orderId는_고유하다() {
        List<Order> result = new RandomOrderGenerator(42L).generate(50, Collections.emptySet());
        Set<String> ids = result.stream().map(Order::getOrderId).collect(Collectors.toSet());
        assertEquals(50, ids.size());
    }

    @Test
    void orderId는_ORD_접두사를_가진다() {
        List<Order> result = new RandomOrderGenerator(1L).generate(5, Collections.emptySet());
        result.forEach(o -> assertTrue(o.getOrderId().startsWith("ORD-")));
    }

    @Test
    void sampleId는_SMP_접두사를_가진다() {
        List<Order> result = new RandomOrderGenerator(1L).generate(5, Collections.emptySet());
        result.forEach(o -> assertTrue(o.getSampleId().startsWith("SMP-")));
    }

    @Test
    void quantity는_1이상_1000이하() {
        List<Order> result = new RandomOrderGenerator(7L).generate(100, Collections.emptySet());
        result.forEach(o -> {
            assertTrue(o.getQuantity() >= 1);
            assertTrue(o.getQuantity() <= 1000);
        });
    }

    @Test
    void status가_null이_아니다() {
        List<Order> result = new RandomOrderGenerator(3L).generate(20, Collections.emptySet());
        result.forEach(o -> assertNotNull(o.getStatus()));
    }

    @Test
    void 동일_seed이면_동일_결과() {
        List<Order> a = new RandomOrderGenerator(99L).generate(5, Collections.emptySet());
        List<Order> b = new RandomOrderGenerator(99L).generate(5, Collections.emptySet());
        for (int i = 0; i < 5; i++) {
            assertEquals(a.get(i).getOrderId(), b.get(i).getOrderId());
            assertEquals(a.get(i).getSampleId(), b.get(i).getSampleId());
            assertEquals(a.get(i).getStatus(), b.get(i).getStatus());
            assertEquals(a.get(i).getQuantity(), b.get(i).getQuantity());
        }
    }

    @Test
    void 기존_id와_충돌하지_않는다() {
        Set<String> existing = new HashSet<>();
        List<Order> first = new RandomOrderGenerator(10L).generate(20, Collections.emptySet());
        first.forEach(o -> existing.add(o.getOrderId()));

        List<Order> second = new RandomOrderGenerator(10L).generate(20, existing);
        second.forEach(o -> assertFalse(existing.contains(o.getOrderId())));
    }

    @Test
    void count가_0이하이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new RandomOrderGenerator(1L).generate(0, Collections.emptySet()));
    }

    @Test
    void existingIds가_null이면_예외() {
        assertThrows(IllegalArgumentException.class,
                () -> new RandomOrderGenerator(1L).generate(5, null));
    }

    @Test
    void 기본_생성자로도_생성된다() {
        List<Order> result = new RandomOrderGenerator().generate(3, Collections.emptySet());
        assertEquals(3, result.size());
    }
}
