package com.onlinebilling.business.inventory.mapper;

import com.onlinebilling.business.inventory.dto.BookCategoryDTO;
import com.onlinebilling.business.inventory.model.BookCategory;

public class BookCategoryMapper {

    private BookCategoryMapper() {}

    public static BookCategoryDTO toDto(BookCategory entity) {
        if (entity == null) return null;
        return new BookCategoryDTO(entity.getId(), entity.getName());
    }

    public static BookCategory toEntity(BookCategoryDTO dto) {
        if (dto == null) return null;
        BookCategory e = new BookCategory();
        e.setId(dto.getId());
        e.setName(dto.getName());
        return e;
    }
}
