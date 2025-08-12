package com.onlinebilling.business.sales.model;

public class CartItem {
    private int bookId;
    private String title;
    private int quantity;
    private double unitPrice; // selling price at sale time
    private double unitCost;  // cost at sale time

    public CartItem() {}

    public CartItem(int bookId, String title, int quantity, double unitPrice, double unitCost) {
        this.bookId = bookId;
        this.title = title;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.unitCost = unitCost;
    }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public double getUnitCost() { return unitCost; }
    public void setUnitCost(double unitCost) { this.unitCost = unitCost; }

    public double getLineTotal() { return unitPrice * quantity; }
}
