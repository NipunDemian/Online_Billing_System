package com.onlinebilling.business.sales.mapper;

import com.onlinebilling.business.sales.dto.SalesOrderItemDTO;
import com.onlinebilling.business.sales.model.SalesOrderItem;

public class SalesOrderItemMapper {
    private SalesOrderItemMapper() {}

    public static SalesOrderItem toModel(SalesOrderItemDTO dto) {
        if (dto == null) return null;
        SalesOrderItem m = new SalesOrderItem();
        m.setId(dto.getId());
        m.setSalesOrderId(dto.getSalesOrderId());
        m.setBookId(dto.getBookId());
        m.setQuantity(dto.getQuantity());
        m.setUnitPrice(dto.getUnitPrice());
        m.setUnitCost(dto.getUnitCost());
        m.setLineTotal(dto.getLineTotal());
        return m;
    }

    public static SalesOrderItemDTO toDTO(SalesOrderItem model) {
        if (model == null) return null;
        SalesOrderItemDTO d = new SalesOrderItemDTO();
        d.setId(model.getId());
        d.setSalesOrderId(model.getSalesOrderId());
        d.setBookId(model.getBookId());
        d.setQuantity(model.getQuantity());
        d.setUnitPrice(model.getUnitPrice());
        d.setUnitCost(model.getUnitCost());
        d.setLineTotal(model.getLineTotal());
        return d;
    }
}
