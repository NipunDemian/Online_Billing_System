package com.onlinebilling.business.sales.mapper;

import com.onlinebilling.business.sales.dto.SalesOrderDTO;
import com.onlinebilling.business.sales.dto.SalesOrderItemDTO;
import com.onlinebilling.business.sales.model.SalesOrder;
import com.onlinebilling.business.sales.model.SalesOrderItem;

import java.util.ArrayList;
import java.util.List;

public class SalesOrderMapper {

    private SalesOrderMapper() {}

    public static SalesOrder toModel(SalesOrderDTO dto) {
        if (dto == null) return null;
        SalesOrder m = new SalesOrder();
        m.setId(dto.getId());
        m.setCustomerAccountNumber(dto.getCustomerAccountNumber());
        m.setTotalAmount(dto.getTotalAmount());
        m.setCreatedAt(dto.getCreatedAt());
        m.setCreatedBy(dto.getCreatedBy());
        if (dto.getItems() != null) {
            List<SalesOrderItem> items = new ArrayList<>();
            for (SalesOrderItemDTO i : dto.getItems()) {
                items.add(SalesOrderItemMapper.toModel(i));
            }
            m.setItems(items);
        }
        return m;
    }

    public static SalesOrderDTO toDTO(SalesOrder model) {
        if (model == null) return null;
        SalesOrderDTO d = new SalesOrderDTO();
        d.setId(model.getId());
        d.setCustomerAccountNumber(model.getCustomerAccountNumber());
        d.setTotalAmount(model.getTotalAmount());
        d.setCreatedAt(model.getCreatedAt());
        d.setCreatedBy(model.getCreatedBy());
        if (model.getItems() != null) {
            List<SalesOrderItemDTO> items = new ArrayList<>();
            for (SalesOrderItem i : model.getItems()) {
                items.add(SalesOrderItemMapper.toDTO(i));
            }
            d.setItems(items);
        }
        return d;
    }
}
