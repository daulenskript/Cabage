package com.example.carbage.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Кто заказал
    @Column(nullable = false)
    private Long clientId;

    // Кто выполняет
    private Long courierId;

    // Адрес и координаты
    @Column(nullable = false)
    private String pickupAddress;



    public Long getId() {
        return id;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Long getCourierId() {
        return courierId;
    }

    public void setCourierId(Long courierId) {
        this.courierId = courierId;
    }

    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }
    public Order() {

    }
    public Order(Long id, Long clientId, Long courierId, String pickupAddress) {
        this.id = id;
        this.clientId = clientId;
        this.courierId = courierId;
        this.pickupAddress = pickupAddress;
    }
}
