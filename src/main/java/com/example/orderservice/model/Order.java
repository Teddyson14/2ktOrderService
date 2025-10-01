package com.example.orderservice.model;

public class Order {
    private int id;
    private int userId;
    private String product;

    public Order() {}
    public Order(int id, int userId, String product) {
        this.id = id;
        this.userId = userId;
        this.product = product;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getProduct() { return product; }
    public void setProduct(String product) { this.product = product; }
}
