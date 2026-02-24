package ru.netology.orders.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderItem {
    private String productName;
    private int quantity;
    private String price;

    public OrderItem(String productName, int quantity, String price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public String getPrice() { return price; }
}
