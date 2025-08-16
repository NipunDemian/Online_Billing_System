package com.onlinebilling.business.sales.service;

import com.onlinebilling.business.customer.model.Customer;
import com.onlinebilling.business.sales.model.Cart;
import com.onlinebilling.business.sales.model.CartItem;
import com.onlinebilling.business.sales.model.SalesOrder;
import com.onlinebilling.business.sales.model.SalesOrderItem;
import com.onlinebilling.persistance.dao.BookDAO;
import com.onlinebilling.persistance.dao.SalesOrderDAO;
import com.onlinebilling.persistance.dao.SalesOrderItemDAO;

import java.sql.Timestamp;

public class SalesService {
    private static SalesService instance;

    private final SalesOrderDAO salesOrderDAO;
    private final SalesOrderItemDAO salesOrderItemDAO;
    private final BookDAO bookDAO;

    private SalesService() {
        this.salesOrderDAO = SalesOrderDAO.getInstance();
        this.salesOrderItemDAO = SalesOrderItemDAO.getInstance();
        this.bookDAO = BookDAO.getInstance();
    }

    public static synchronized SalesService getInstance() {
        if (instance == null) instance = new SalesService();
        return instance;
    }

    // Creates order and items, reduces stock, returns generated orderId.
    // Note: For full transactional safety, we can later refactor DAOs to accept a shared Connection.
    public int createOrderFromCart(Customer customer, Cart cart, String createdBy) {
        if (customer == null) throw new IllegalArgumentException("Customer is required");
        if (cart == null || cart.isEmpty()) throw new IllegalArgumentException("Cart is empty");
        if (createdBy == null || createdBy.isEmpty()) createdBy = "system";

        SalesOrder order = new SalesOrder();
        order.setCustomerAccountNumber(customer.getAccountNumber() != null ? customer.getAccountNumber() : customer.getTelephone());
        order.setTotalAmount(cart.getTotal());
        order.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        order.setCreatedBy(createdBy);

        int orderId = salesOrderDAO.insert(order);

        for (CartItem it : cart.getItems()) {
            SalesOrderItem soi = new SalesOrderItem();
            soi.setSalesOrderId(orderId);
            soi.setBookId(it.getBookId());
            soi.setQuantity(it.getQuantity());
            soi.setUnitPrice(it.getUnitPrice());
            soi.setUnitCost(it.getUnitCost());
            soi.setLineTotal(it.getLineTotal());
            salesOrderItemDAO.insert(soi);

            // reduce stock
            int currentQty = bookDAO.findById(it.getBookId()).getQuantity();
            int newQty = Math.max(0, currentQty - it.getQuantity());
            bookDAO.updateQuantity(it.getBookId(), newQty);
        }
        return orderId;
    }
}
