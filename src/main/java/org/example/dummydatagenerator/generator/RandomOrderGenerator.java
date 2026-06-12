package org.example.dummydatagenerator.generator;

import org.example.dummydatagenerator.model.Order;
import org.example.dummydatagenerator.model.OrderStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class RandomOrderGenerator implements DummyDataGenerator {

    private static final OrderStatus[] STATUSES = OrderStatus.values();
    private static final char[] LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    private final Random random;

    public RandomOrderGenerator(long seed) {
        this.random = new Random(seed);
    }

    public RandomOrderGenerator() {
        this.random = new Random();
    }

    @Override
    public List<Order> generate(int count, Set<String> existingIds) {
        if (count <= 0) throw new IllegalArgumentException("count는 1 이상이어야 합니다.");
        if (existingIds == null) throw new IllegalArgumentException("existingIds는 null일 수 없습니다.");

        Set<String> usedIds = new HashSet<>(existingIds);
        List<Order> result  = new ArrayList<>(count);

        while (result.size() < count) {
            String orderId = generateOrderId();
            if (usedIds.contains(orderId)) continue;
            usedIds.add(orderId);
            result.add(new Order(
                    orderId,
                    generateSampleId(),
                    randomStatus(),
                    random.nextInt(1000) + 1,
                    LocalDateTime.now()
            ));
        }
        return result;
    }

    private String generateOrderId() {
        long hi = (random.nextLong() & 0xFFFFFFFFL);
        return String.format("ORD-%08X", hi);
    }

    private String generateSampleId() {
        char letter = LETTERS[random.nextInt(LETTERS.length)];
        int  number = random.nextInt(99) + 1;
        return "SMP-" + letter + number;
    }

    private OrderStatus randomStatus() {
        return STATUSES[random.nextInt(STATUSES.length)];
    }
}
