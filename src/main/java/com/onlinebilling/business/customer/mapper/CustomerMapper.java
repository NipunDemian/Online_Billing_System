package com.onlinebilling.business.customer.mapper;

import com.onlinebilling.business.customer.dto.CustomerDTO;
import com.onlinebilling.business.customer.model.Customer;

public class CustomerMapper {

    public static Customer toModel(CustomerDTO dto) {
        if (dto == null) return null;
        return new Customer(
                dto.getID(),
                dto.getAccountNumber(),
                dto.getName(),
                dto.getAddress(),
                dto.getTelephone(),
                dto.getUnitsConsumed()
        );
    }

    public static CustomerDTO toDTO(Customer model) {
        if (model == null) return null;
        return new CustomerDTO(
                model.getID(),
                model.getAccountNumber(),
                model.getName(),
                model.getAddress(),
                model.getTelephone(),
                model.getUnitsConsumed()
        );
    }
}