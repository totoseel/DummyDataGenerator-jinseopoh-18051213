package org.example.dummydatagenerator.view;

import org.example.dummydatagenerator.model.Order;

import java.util.List;

public interface GeneratorView {
    void showResult(List<Order> generated);
    void showMessage(String message);
    void showError(String message);
}
