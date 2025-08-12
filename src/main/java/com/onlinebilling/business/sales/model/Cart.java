package com.onlinebilling.business.sales.model;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems() {
        return items;
    }

    public void addOrUpdate(int bookId, String title, double unitPrice, double unitCost, int qty) {
        if (qty <= 0) return;
        for (CartItem it : items) {
            if (it.getBookId() == bookId) {
                it.setQuantity(it.getQuantity() + qty);
                it.setUnitPrice(unitPrice);
                it.setUnitCost(unitCost);
                return;
            }
        }
        items.add(new CartItem(bookId, title, qty, unitPrice, unitCost));
    }

    public void updateQty(int bookId, int qty) {
        for (CartItem it : items) {
            if (it.getBookId() == bookId) {
                if (qty <= 0) {
                    items.remove(it);
                } else {
                    it.setQuantity(qty);
                }
                return;
            }
        }
    }

    public void remove(int bookId) {
        items.removeIf(i -> i.getBookId() == bookId);
    }

    public double getTotal() {
        return items.stream().mapToDouble(CartItem::getLineTotal).sum();
    }

    public boolean isEmpty() { return items.isEmpty(); }

    public void clear() { items.clear(); }
}
