package com.onlinebilling.servlet;

import com.onlinebilling.business.bookcategory.dto.BookCategoryDTO;
import com.onlinebilling.business.bookcategory.service.BookCategoryService;
import com.onlinebilling.business.User.model.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/BookCategory")
public class BookCategoryServlet extends HttpServlet {

    private BookCategoryService categoryService;

    @Override
    public void init() throws ServletException {
        categoryService = BookCategoryService.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<BookCategoryDTO> categories = categoryService.getAllCategories();
        req.setAttribute("categories", categories);
        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/book_category.jsp");
        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("add".equalsIgnoreCase(action)) {
            String name = req.getParameter("name");

            try {
                if (name == null || name.trim().isEmpty()) {
                    throw new IllegalArgumentException("Category name is required");
                }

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
                categoryService.addCategory(name.trim(), createdBy);
                HttpSession s = req.getSession(true);
                s.setAttribute("toastType", "success");
                s.setAttribute("toastMessage", "Category added successfully.");
                resp.sendRedirect(req.getContextPath() + "/BookCategory");
                return;
            } catch (Exception e) {
                req.setAttribute("error", e.getMessage());
                // Re-populate list for rendering
                List<BookCategoryDTO> categories = categoryService.getAllCategories();
                req.setAttribute("categories", categories);
                RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/book_category.jsp");
                rd.forward(req, resp);
                return;
            }
        } else if ("update".equalsIgnoreCase(action)) {
            String idStr = req.getParameter("id");
            String name = req.getParameter("name");
            try {
                int id = Integer.parseInt(idStr);
                categoryService.updateCategory(id, name);
                HttpSession s = req.getSession(true);
                s.setAttribute("toastType", "info");
                s.setAttribute("toastMessage", "Category updated.");
                resp.sendRedirect(req.getContextPath() + "/BookCategory");
                return;
            } catch (Exception e) {
                req.setAttribute("error", e.getMessage());
                List<BookCategoryDTO> categories = categoryService.getAllCategories();
                req.setAttribute("categories", categories);
                RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/book_category.jsp");
                rd.forward(req, resp);
                return;
            }
        } else if ("delete".equalsIgnoreCase(action)) {
            String idStr = req.getParameter("id");
            try {
                int id = Integer.parseInt(idStr);
                categoryService.deleteCategory(id);
                HttpSession s = req.getSession(true);
                s.setAttribute("toastType", "warning");
                s.setAttribute("toastMessage", "Category deleted.");
                resp.sendRedirect(req.getContextPath() + "/BookCategory");
                return;
            } catch (Exception e) {
                req.setAttribute("error", e.getMessage());
                List<BookCategoryDTO> categories = categoryService.getAllCategories();
                req.setAttribute("categories", categories);
                RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/book_category.jsp");
                rd.forward(req, resp);
                return;
            }
        }
        resp.sendRedirect(req.getContextPath() + "/BookCategory");
    }
}
