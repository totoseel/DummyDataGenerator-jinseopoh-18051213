package org.example.dummydatagenerator.generator;

import org.example.dummydatagenerator.model.Order;

import java.util.List;
import java.util.Set;

public interface DummyDataGenerator {
    List<Order> generate(int count, Set<String> existingIds);
}
