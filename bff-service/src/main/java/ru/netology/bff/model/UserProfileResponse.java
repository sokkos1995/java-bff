package ru.netology.bff.model;

import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Общая модель BFF: пользователь + его заказы.
 */
@NoArgsConstructor
public class UserProfileResponse {
    private UserInfo user;
    private List<OrderInfo> orders;

    public UserProfileResponse(UserInfo user, List<OrderInfo> orders) {
        this.user = user;
        this.orders = orders != null ? orders : List.of();
    }

    public UserInfo getUser() { return user; }
    public List<OrderInfo> getOrders() { return orders; }

    @NoArgsConstructor
    public static class UserInfo {
        private Long id;
        private String fullName;
        private String deliveryAddress;
        private String phone;
        private String email;

        public Long getId() { return id; }
        public String getFullName() { return fullName; }
        public String getDeliveryAddress() { return deliveryAddress; }
        public String getPhone() { return phone; }
        public String getEmail() { return email; }
        public void setId(Long id) { this.id = id; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
        public void setPhone(String phone) { this.phone = phone; }
        public void setEmail(String email) { this.email = email; }
    }

    @NoArgsConstructor
    public static class OrderInfo {
        private Long id;
        private Long userId;
        private String amount;
        private String currency;
        private List<OrderItemInfo> items;

        public Long getId() { return id; }
        public Long getUserId() { return userId; }
        public String getAmount() { return amount; }
        public String getCurrency() { return currency; }
        public List<OrderItemInfo> getItems() { return items; }
        public void setId(Long id) { this.id = id; }
        public void setUserId(Long userId) { this.userId = userId; }
        public void setAmount(String amount) { this.amount = amount; }
        public void setCurrency(String currency) { this.currency = currency; }
        public void setItems(List<OrderItemInfo> items) { this.items = items; }
    }

    @NoArgsConstructor
    public static class OrderItemInfo {
        private String productName;
        private int quantity;
        private String price;

        public String getProductName() { return productName; }
        public int getQuantity() { return quantity; }
        public String getPrice() { return price; }
        public void setProductName(String productName) { this.productName = productName; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public void setPrice(String price) { this.price = price; }
    }
}
