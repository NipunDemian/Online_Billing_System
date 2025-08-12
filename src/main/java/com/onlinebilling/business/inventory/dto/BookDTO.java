package com.onlinebilling.business.inventory.dto;

public class BookDTO {
    private int id;
    private String title;
    private String author;
    private int categoryId;
    private String categoryName;
    private int quantity;
    private double unitCost;
    private double sellingPrice;

    public BookDTO() {}

    public BookDTO(int id, String title, String author, int categoryId, String categoryName, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.quantity = quantity;
    }

    public BookDTO(int id, String title, String author, int categoryId, String categoryName, int quantity, double unitCost, double sellingPrice) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.quantity = quantity;
        this.unitCost = unitCost;
        this.sellingPrice = sellingPrice;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

     public double getUnitCost() { return unitCost; }
     public void setUnitCost(double unitCost) { this.unitCost = unitCost; }

     public double getSellingPrice() { return sellingPrice; }
     public void setSellingPrice(double sellingPrice) { this.sellingPrice = sellingPrice; }
}
