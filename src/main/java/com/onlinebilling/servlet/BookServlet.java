package com.onlinebilling.servlet;

import com.onlinebilling.business.User.model.User;
import com.onlinebilling.business.bookcategory.dto.BookCategoryDTO;
import com.onlinebilling.business.book.dto.BookDTO;
import com.onlinebilling.business.book.service.BookService;
import com.onlinebilling.business.bookcategory.service.BookCategoryService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/Books")
public class BookServlet extends HttpServlet {

    private BookService bookService;
    private BookCategoryService categoryService;

    @Override
    public void init() throws ServletException {
        this.bookService = BookService.getInstance();
        this.categoryService = BookCategoryService.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<BookDTO> books = bookService.getAllBooks();
        List<BookCategoryDTO> categories = categoryService.getAllCategories();
        req.setAttribute("books", books);
        req.setAttribute("categories", categories);
        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/books.jsp");
        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("add".equalsIgnoreCase(action)) {
            String title = req.getParameter("title");
            String author = req.getParameter("author");
            String categoryIdStr = req.getParameter("categoryId");
            String quantityStr = req.getParameter("quantity");
            String unitCostStr = req.getParameter("unitCost");
            String sellingPriceStr = req.getParameter("sellingPrice");
            try {
                int categoryId = Integer.parseInt(categoryIdStr);
                int quantity = Integer.parseInt(quantityStr);
                double unitCost = unitCostStr != null && !unitCostStr.isEmpty() ? Double.parseDouble(unitCostStr) : 0.0;
                double sellingPrice = sellingPriceStr != null && !sellingPriceStr.isEmpty() ? Double.parseDouble(sellingPriceStr) : 0.0;

                HttpSession session = req.getSession(false);
                String createdBy = "system";
                if (session != null) {
                    Object u = session.getAttribute("user");
                    if (u instanceof User) {
                        User user = (User) u;
                        if (user.getUsername() != null && !user.getUsername().trim().isEmpty()) {
                            createdBy = user.getUsername().trim();
                        }
                    }
                }

                // Use pricing-aware add method
                bookService.addBook(title, author, categoryId, quantity, unitCost, sellingPrice, createdBy);
                // success toast across redirect
                if (session == null) session = req.getSession(true);
                session.setAttribute("toastType", "success");
                session.setAttribute("toastMessage", "Book Stock added successfully.");
                resp.sendRedirect(req.getContextPath() + "/Books");
                return;
            } catch (Exception e) {
                req.setAttribute("error", e.getMessage());
            }
        } else if ("updateQtyPrice".equalsIgnoreCase(action)) {
            String idStr = req.getParameter("id");
            String quantityStr = req.getParameter("quantity");
            String sellingPriceStr = req.getParameter("sellingPrice");
            try {
                int id = Integer.parseInt(idStr);
                int quantity = Integer.parseInt(quantityStr);
                double sellingPrice = sellingPriceStr != null && !sellingPriceStr.isEmpty() ? Double.parseDouble(sellingPriceStr) : 0.0;
                bookService.updateQuantityAndSellingPrice(id, quantity, sellingPrice);
                HttpSession session = req.getSession(true);
                session.setAttribute("toastType", "info");
                session.setAttribute("toastMessage", "Book updated.");
                resp.sendRedirect(req.getContextPath() + "/Books");
                return;
            } catch (Exception e) {
                req.setAttribute("error", e.getMessage());
            }
        } else if ("delete".equalsIgnoreCase(action)) {
            String idStr = req.getParameter("id");
            try {
                int id = Integer.parseInt(idStr);
                bookService.deleteBook(id);
                HttpSession session = req.getSession(true);
                session.setAttribute("toastType", "warning");
                session.setAttribute("toastMessage", "Book deleted.");
                resp.sendRedirect(req.getContextPath() + "/Books");
                return;
            } catch (Exception e) {
                req.setAttribute("error", e.getMessage());
            }
        }
        // On error, re-render list
        List<BookDTO> books = bookService.getAllBooks();
        List<BookCategoryDTO> categories = categoryService.getAllCategories();
        req.setAttribute("books", books);
        req.setAttribute("categories", categories);
        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/books.jsp");
        rd.forward(req, resp);
    }
}
