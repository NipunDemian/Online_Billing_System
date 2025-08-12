package com.onlinebilling.business.inventory.service;

import com.onlinebilling.business.inventory.dto.BookDTO;
import com.onlinebilling.business.inventory.mapper.BookMapper;
import com.onlinebilling.business.inventory.model.Book;
import com.onlinebilling.business.inventory.dto.BookCategoryDTO;
import com.onlinebilling.business.inventory.mapper.BookCategoryMapper;
import com.onlinebilling.business.inventory.model.BookCategory;
import com.onlinebilling.persistance.dao.BookDAO;
import com.onlinebilling.persistance.dao.BookCategoryDAO;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookService {
    private static BookService instance;
    private final BookDAO bookDAO;
    private final BookCategoryDAO categoryDAO;

    private BookService() {
        this.bookDAO = BookDAO.getInstance();
        this.categoryDAO = BookCategoryDAO.getInstance();
    }

    public static synchronized BookService getInstance() {
        if (instance == null) instance = new BookService();
        return instance;
    }

    public List<BookDTO> getAllBooks() {
        List<Book> entities = bookDAO.getAllBooks();
        // Build categoryId -> name map to avoid N+1
        Map<Integer, String> catMap = new HashMap<>();
        for (BookCategory c : categoryDAO.getAllCategories()) {
            catMap.put(c.getId(), c.getName());
        }
        List<BookDTO> dtos = new ArrayList<>();
        for (Book e : entities) {
            String catName = catMap.getOrDefault(e.getCategoryId(), "");
            dtos.add(BookMapper.toDto(e, catName));
        }
        return dtos;
    }

    public List<BookCategoryDTO> getAllCategories() {
        List<BookCategory> entities = categoryDAO.getAllCategories();
        List<BookCategoryDTO> dtos = new ArrayList<>();
        for (BookCategory e : entities) {
            dtos.add(BookCategoryMapper.toDto(e));
        }
        return dtos;
    }

    public void addBook(String title, String author, int categoryId, int quantity, String createdBy) {
        bookDAO.addBook(title, author, categoryId, quantity, createdBy);
    }

    public void addBook(String title, String author, int categoryId, int quantity, double unitCost, double sellingPrice, String createdBy) {
        bookDAO.addBook(title, author, categoryId, quantity, unitCost, sellingPrice, createdBy);
    }

    public void updateQuantity(int id, int quantity) {
        bookDAO.updateQuantity(id, quantity);
    }

    public void updateQuantityAndSellingPrice(int id, int quantity, double sellingPrice) {
        bookDAO.updateQuantityAndSellingPrice(id, quantity, sellingPrice);
    }

    public void deleteBook(int id) {
        bookDAO.deleteBook(id);
    }
}
