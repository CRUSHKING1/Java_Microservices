package com.tcs.dto;

public class OrderResponseDto {
    private int id;
    private String item;
    private double price;
    private int userId;
    private String userName;
    private String email;

    // Default constructor
    public OrderResponseDto() {
    }

    // Parameterized constructor
    public OrderResponseDto(int id, String item, double price, int userId, String userName, String email) {
        this.id = id;
        this.item = item;
        this.price = price;
        this.userId = userId;
        this.userName = userName;
        this.email = email;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Optional: Override toString for easy debugging
    @Override
    public String toString() {
        return "OrderResponseDto{" +
                "id=" + id +
                ", item='" + item + '\'' +
                ", price=" + price +
                ", userId=" + userId +
                ", userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
