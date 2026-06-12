package org.example.dummydatagenerator.view;

import org.example.dummydatagenerator.model.Order;

import java.io.PrintStream;
import java.util.List;

public class ConsoleGeneratorView implements GeneratorView {

    private final PrintStream out;

    public ConsoleGeneratorView(PrintStream out) {
        if (out == null) throw new IllegalArgumentException("out은 null일 수 없습니다.");
        this.out = out;
    }

    @Override
    public void showResult(List<Order> generated) {
        out.println("=".repeat(60));
        out.printf("  생성된 더미 데이터: %d건%n", generated.size());
        out.println("=".repeat(60));
        if (generated.isEmpty()) {
            out.println("  (생성된 데이터 없음)");
        } else {
            out.printf("  %-12s %-10s %-12s %6s%n", "주문ID", "샘플ID", "상태", "수량");
            out.println("  " + "-".repeat(44));
            for (Order o : generated) {
                out.printf("  %-12s %-10s %-12s %6d%n",
                        o.getOrderId(), o.getSampleId(), o.getStatus().name(), o.getQuantity());
            }
        }
        out.println("=".repeat(60));
    }

    @Override
    public void showMessage(String message) {
        out.println("[정보] " + message);
    }

    @Override
    public void showError(String message) {
        out.println("[오류] " + message);
    }
}
