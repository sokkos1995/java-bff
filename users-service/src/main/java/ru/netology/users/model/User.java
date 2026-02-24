package ru.netology.users.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class User {
    private int id;
    private String fullName;      // ФИО
    private String deliveryAddress;
    private String phone;
    private String email;

    public User(int id, String fullName, String deliveryAddress, String phone, String email) {
        this.id = id;
        this.fullName = fullName;
        this.deliveryAddress = deliveryAddress;
        this.phone = phone;
        this.email = email;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
}
