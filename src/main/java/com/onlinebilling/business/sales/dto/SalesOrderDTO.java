package com.onlinebilling.business.sales.dto;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class SalesOrderDTO {
    private int id;
    private String customerAccountNumber;
    private double totalAmount;
    private Timestamp createdAt;
    private String createdBy;
    private List<SalesOrderItemDTO> items = new ArrayList<>();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCustomerAccountNumber() { return customerAccountNumber; }
    public void setCustomerAccountNumber(String customerAccountNumber) { this.customerAccountNumber = customerAccountNumber; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public List<SalesOrderItemDTO> getItems() { return items; }
    public void setItems(List<SalesOrderItemDTO> items) { this.items = items; }
}
