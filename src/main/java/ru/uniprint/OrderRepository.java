package ru.uniprint;

import java.util.List;

public interface OrderRepository {
    void save(Order order);
    List<Order> findAll();
    void clear();
}



