package com.onlinebilling.business.customer.mapper;

import com.onlinebilling.business.customer.dto.CustomerDTO;
import com.onlinebilling.business.customer.model.Customer;

public class CustomerMapper {
    public static Customer toModel(CustomerDTO dto) {
        Customer model = new Customer();
        model.setAccountNumber(dto.getAccountNumber());
        model.setName(dto.getName());
        model.setAddress(dto.getAddress());
        model.setTelephone(dto.getTelephone());
        model.setUnitsConsumed(dto.getUnitsConsumed());
        return model;
    }

    public static CustomerDTO toDTO(Customer model) {
        CustomerDTO dto = new CustomerDTO();
        dto.setAccountNumber(model.getAccountNumber());
        dto.setName(model.getName());
        dto.setAddress(model.getAddress());
        dto.setTelephone(model.getTelephone());
        dto.setUnitsConsumed(model.getUnitsConsumed());
        return dto;
    }
}
