package com.onlinebilling.servlet;

import com.onlinebilling.business.User.model.User;
import com.onlinebilling.business.customer.model.Customer;
import com.onlinebilling.business.inventory.model.Book;
import com.onlinebilling.business.sales.model.Cart;
import com.onlinebilling.business.sales.model.CartItem;
import com.onlinebilling.business.sales.model.SalesOrder;
import com.onlinebilling.business.sales.model.SalesOrderItem;
import com.onlinebilling.persistance.dao.BookDAO;
import com.onlinebilling.persistance.dao.CustomerDAO;
import com.onlinebilling.persistance.dao.SalesOrderDAO;
import com.onlinebilling.persistance.dao.SalesOrderItemDAO;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Timestamp;

@WebServlet("/Sales")
public class SalesServlet extends HttpServlet {

    private BookDAO bookDAO;
    private CustomerDAO customerDAO;
    private SalesOrderDAO salesOrderDAO;
    private SalesOrderItemDAO salesOrderItemDAO;

    @Override
    public void init() throws ServletException {
        this.bookDAO = BookDAO.getInstance();
        this.customerDAO = CustomerDAO.getInstance();
        this.salesOrderDAO = SalesOrderDAO.getInstance();
        this.salesOrderItemDAO = SalesOrderItemDAO.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        forwardSales(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "";
        try {
            switch (action) {
                case "searchCustomer":
                    onSearchCustomer(req);
                    break;
                case "addItem":
                    onAddItem(req);
                    break;
                case "updateQty":
                    onUpdateQty(req);
                    break;
                case "removeItem":
                    onRemoveItem(req);
                    break;
                case "checkout":
                    onCheckout(req, resp);
                    return; // checkout forwards to bill
                default:
                    break;
            }
        } catch (Exception e) {
            req.setAttribute("toastType", "danger");
            req.setAttribute("toastMessage", e.getMessage());
        }
        forwardSales(req, resp);
    }

    private void forwardSales(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Cart cart = getOrInitCart(session);
        req.setAttribute("cart", cart);
        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/sales.jsp");
        rd.forward(req, resp);
    }

    private Cart getOrInitCart(HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    private void onSearchCustomer(HttpServletRequest req) {
        String q = req.getParameter("query");
        if (q == null || q.trim().isEmpty()) {
            req.setAttribute("toastType", "warning");
            req.setAttribute("toastMessage", "Enter phone or email to search.");
            return;
        }
        Customer c = customerDAO.findByPhoneOrEmail(q.trim());
        if (c == null) {
            req.setAttribute("toastType", "warning");
            req.setAttribute("toastMessage", "No customer found. Please register the customer from the Customer menu.");
        } else {
            req.getSession().setAttribute("saleCustomer", c);
            req.setAttribute("toastType", "success");
            req.setAttribute("toastMessage", "Customer loaded: " + c.getName());
        }
    }

    // Quick register removed: enforce full customer registration via Customer pages

    private void onAddItem(HttpServletRequest req) {
        String bookIdStr = req.getParameter("bookId");
        String qtyStr = req.getParameter("quantity");
        int bookId = Integer.parseInt(bookIdStr);
        int qty = Integer.parseInt(qtyStr);
        if (qty <= 0) {
            req.setAttribute("toastType", "danger");
            req.setAttribute("toastMessage", "Quantity must be greater than 0.");
            return;
        }
        Book b = bookDAO.findById(bookId);
        if (b == null) {
            req.setAttribute("toastType", "danger");
            req.setAttribute("toastMessage", "Book not found.");
            return;
        }
        if (b.getQuantity() < qty) {
            req.setAttribute("toastType", "warning");
            req.setAttribute("toastMessage", "Insufficient stock. Available: " + b.getQuantity());
            return;
        }
        Cart cart = getOrInitCart(req.getSession());
        double price = b.getSellingPrice();
        double cost = b.getUnitCost();
        cart.addOrUpdate(b.getId(), b.getTitle(), price, cost, qty);
        req.setAttribute("toastType", "success");
        req.setAttribute("toastMessage", "Added to cart.");
    }

    private void onUpdateQty(HttpServletRequest req) {
        int bookId = Integer.parseInt(req.getParameter("bookId"));
        int qty = Integer.parseInt(req.getParameter("quantity"));
        if (qty < 0) qty = 0;
        Cart cart = getOrInitCart(req.getSession());
        cart.updateQty(bookId, qty);
        req.setAttribute("toastType", "info");
        req.setAttribute("toastMessage", "Quantity updated.");
    }

    private void onRemoveItem(HttpServletRequest req) {
        int bookId = Integer.parseInt(req.getParameter("bookId"));
        Cart cart = getOrInitCart(req.getSession());
        cart.remove(bookId);
        req.setAttribute("toastType", "info");
        req.setAttribute("toastMessage", "Item removed.");
    }

    private void onCheckout(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Cart cart = getOrInitCart(session);
        Customer customer = (Customer) session.getAttribute("saleCustomer");
        if (customer == null) {
            req.setAttribute("toastType", "danger");
            req.setAttribute("toastMessage", "Select or register a customer before checkout.");
            forwardSales(req, resp);
            return;
        }
        if (cart.isEmpty()) {
            req.setAttribute("toastType", "warning");
            req.setAttribute("toastMessage", "Cart is empty.");
            forwardSales(req, resp);
            return;
        }
        // Persist order
        SalesOrder order = new SalesOrder();
        order.setCustomerAccountNumber(customer.getAccountNumber() != null ? customer.getAccountNumber() : customer.getTelephone());
        order.setTotalAmount(cart.getTotal());
        order.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        String createdBy = "system";
        Object u = session.getAttribute("user");
        if (u instanceof User && ((User) u).getUsername() != null) {
            createdBy = ((User) u).getUsername();
        }
        order.setCreatedBy(createdBy);
        int orderId = salesOrderDAO.insert(order);

        // Persist items and reduce stock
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
            Book bNow = bookDAO.findById(it.getBookId());
            int newQty = Math.max(0, bNow.getQuantity() - it.getQuantity());
            bookDAO.updateQuantity(it.getBookId(), newQty);
        }

        // Prepare bill view: use a snapshot so clearing the session cart won't affect the bill
        Cart billSnapshot = new Cart();
        for (CartItem it : cart.getItems()) {
            billSnapshot.addOrUpdate(it.getBookId(), it.getTitle(), it.getUnitPrice(), it.getUnitCost(), it.getQuantity());
        }
        req.setAttribute("orderId", orderId);
        req.setAttribute("orderTotal", cart.getTotal());
        req.setAttribute("billCart", billSnapshot);
        req.setAttribute("billCustomer", customer);

        // Clear session state after creating the snapshot
        cart.clear();
        session.removeAttribute("saleCustomer");

        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/bill.jsp");
        rd.forward(req, resp);
    }
}
