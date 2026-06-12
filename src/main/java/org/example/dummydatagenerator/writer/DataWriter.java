package org.example.dummydatagenerator.writer;

import org.example.dummydatagenerator.model.Order;

import java.util.List;

public interface DataWriter {
    void write(List<Order> orders);
}
