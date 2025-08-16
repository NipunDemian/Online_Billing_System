package com.onlinebilling.business.bookcategory.service;

import com.onlinebilling.business.bookcategory.dto.BookCategoryDTO;
import com.onlinebilling.business.bookcategory.mapper.BookCategoryMapper;
import com.onlinebilling.business.bookcategory.model.BookCategory;
import com.onlinebilling.persistance.dao.BookCategoryDAO;

import java.util.ArrayList;
import java.util.List;

public class BookCategoryService {

    private static BookCategoryService instance;
    private final BookCategoryDAO dao;

    private BookCategoryService() {
        this.dao = BookCategoryDAO.getInstance();
    }

    public static synchronized BookCategoryService getInstance() {
        if (instance == null) instance = new BookCategoryService();
        return instance;
    }

    public List<BookCategoryDTO> getAllCategories() {
        List<BookCategory> entities = dao.getAllCategories();
        List<BookCategoryDTO> bookcategory = new ArrayList<>();
        for (BookCategory e : entities) {
            bookcategory.add(BookCategoryMapper.toDto(e));
        }
        return bookcategory;
    }

    public void addCategory(String name, String createdBy) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name is required");
        }
        if (createdBy == null || createdBy.trim().isEmpty()) {
            throw new IllegalArgumentException("CreatedBy is required");
        }
        dao.addCategory(name.trim(), createdBy.trim());
    }

    public void updateCategory(int id, String name) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid category id");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name is required");
        }
        dao.updateCategory(id, name.trim());
    }

    public void deleteCategory(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid category id");
        }
        dao.deleteCategory(id);
    }
}
