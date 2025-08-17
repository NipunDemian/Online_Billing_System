package com.onlinebilling.business.book.mapper;

import com.onlinebilling.business.book.dto.BookDTO;
import com.onlinebilling.business.book.model.Book;

public class BookMapper {
    private BookMapper() {}

    public static BookDTO toDto(Book entity, String categoryName) {
        if (entity == null) return null;
        return new BookDTO(
                entity.getId(),
                entity.getTitle(),
                entity.getAuthor(),
                entity.getCategoryId(),
                categoryName,
                entity.getQuantity(),
                entity.getUnitCost(),
                entity.getSellingPrice()
        );
    }
//
//    public static Book toEntity(BookDTO dto) {
//        if (dto == null) return null;
//        Book e = new Book();
//        e.setId(dto.getId());
//        e.setTitle(dto.getTitle());
//        e.setAuthor(dto.getAuthor());
//        e.setCategoryId(dto.getCategoryId());
//        e.setQuantity(dto.getQuantity());
//        e.setUnitCost(dto.getUnitCost());
//        e.setSellingPrice(dto.getSellingPrice());
//        return e;
//    }
}
