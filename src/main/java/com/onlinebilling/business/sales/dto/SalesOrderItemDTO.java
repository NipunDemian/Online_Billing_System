package com.onlinebilling.business.sales.dto;

public class SalesOrderItemDTO {
    private int id;
    private int salesOrderId;
    private int bookId;
    private String title;
    private int quantity;
    private double unitPrice;
    private double unitCost;
    private double lineTotal;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getSalesOrderId() { return salesOrderId; }
    public void setSalesOrderId(int salesOrderId) { this.salesOrderId = salesOrderId; }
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
    public double getLineTotal() { return lineTotal; }
    public void setLineTotal(double lineTotal) { this.lineTotal = lineTotal; }
}
