package ru.netology.orders.service;

import org.springframework.stereotype.Service;
import ru.netology.orders.model.Order;
import ru.netology.orders.model.OrderItem;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();

    public OrderService() {
        orders.add(new Order(1L, 1L, "15000.00", "RUB",
                List.of(
                        new OrderItem("Ноутбук", 1, "120000.00"),
                        new OrderItem("Мышь", 2, "1500.00")
                )));
        orders.add(new Order(2L, 1L, "3500.00", "RUB",
                List.of(new OrderItem("Клавиатура", 1, "3500.00"))));
        orders.add(new Order(3L, 2L, "250.00", "USD",
                List.of(new OrderItem("Книга", 2, "125.00"))));
    }

    public List<Order> findByUserId(Long userId) {
        return orders.stream()
                .filter(o -> userId.equals(o.getUserId()))
                .collect(Collectors.toList());
    }
}
