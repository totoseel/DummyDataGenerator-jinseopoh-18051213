package org.example.dummydatagenerator.view;

import org.example.dummydatagenerator.model.Order;
import org.example.dummydatagenerator.model.OrderStatus;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;

class ConsoleGeneratorViewTest {

    private final LocalDateTime NOW = LocalDateTime.of(2026, 6, 12, 9, 0, 0);

    private Order order(String id) {
        return new Order(id, "SMP-A1", OrderStatus.PENDING, 10, NOW);
    }

    private String capture(Consumer<ConsoleGeneratorView> action) {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        ConsoleGeneratorView view = new ConsoleGeneratorView(new PrintStream(buf));
        action.accept(view);
        return buf.toString(StandardCharsets.UTF_8);
    }

    @Test
    void 생성자에_null이면_예외() {
        assertThrows(IllegalArgumentException.class, () -> new ConsoleGeneratorView(null));
    }

    @Test
    void showMessage가_출력된다() {
        assertTrue(capture(v -> v.showMessage("test")).contains("[정보]"));
    }

    @Test
    void showError가_출력된다() {
        assertTrue(capture(v -> v.showError("err")).contains("[오류]"));
    }

    @Test
    void showResult_항목있을때_테이블_출력된다() {
        List<Order> orders = List.of(order("ORD-001"), order("ORD-002"));
        String out = capture(v -> v.showResult(orders));
        assertTrue(out.contains("ORD-001"));
        assertTrue(out.contains("ORD-002"));
        assertTrue(out.contains("생성된 더미 데이터"));
    }

    @Test
    void showResult_빈_리스트이면_없음_출력된다() {
        String out = capture(v -> v.showResult(Collections.emptyList()));
        assertTrue(out.contains("생성된 데이터 없음"));
    }
}
