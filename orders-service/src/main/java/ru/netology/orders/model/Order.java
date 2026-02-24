package ru.netology.orders.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class Order {
    private Long id;
    private Long userId;
    private String amount;
    private String currency;
    private List<OrderItem> items;

    public Order(Long id, Long userId, String amount, String currency, List<OrderItem> items) {
        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.currency = currency;
        this.items = items;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public List<OrderItem> getItems() { return items; }
}
