package com.example.module7.model;

import java.time.LocalDate;

public class Sale {
    private int saleId;
    private int quantity;
    private double totalPrice;
    private LocalDate saleDate;
    private String bookTitle;
    private String customerEmail;

    public Sale() {}

    public Sale(int saleId, int quantity, double totalPrice, LocalDate saleDate, String bookTitle, String customerEmail) {
        this.saleId = saleId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.saleDate = saleDate;
        this.bookTitle = bookTitle;
        this.customerEmail = customerEmail;
    }

    public int getSaleId() { return saleId; }
    public void setSaleId(int saleId) { this.saleId = saleId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public LocalDate getSaleDate() { return saleDate; }
    public void setSaleDate(LocalDate saleDate) { this.saleDate = saleDate; }
    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
}
