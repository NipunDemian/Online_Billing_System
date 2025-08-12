package com.onlinebilling.business.inventory.model;

public class Book {
    private int id;
    private String title;
    private String author;
    private int categoryId;
    private int quantity;
    private double unitCost;
    private double sellingPrice;

    public Book() {}

    public Book(int id, String title, String author, int categoryId, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.categoryId = categoryId;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getUnitCost() { return unitCost; }
    public void setUnitCost(double unitCost) { this.unitCost = unitCost; }

    public double getSellingPrice() { return sellingPrice; }
    public void setSellingPrice(double sellingPrice) { this.sellingPrice = sellingPrice; }
}
