package com.onlinebilling.business.customer.mapper;

import com.onlinebilling.business.customer.dto.CustomerDTO;
import com.onlinebilling.business.customer.model.Customer;

public class CustomerMapper {

    public static Customer toModel(CustomerDTO dto) {
        if (dto == null) return null;
        Customer m = new Customer();
        m.setAccountNumber(dto.getAccountNumber());
        m.setName(dto.getName());
        m.setAddress(dto.getAddress());
        m.setTelephone(dto.getTelephone());
        m.setEmail(dto.getEmail());
        m.setUnitsConsumed(dto.getUnitsConsumed());
        return m;
    }

    public static CustomerDTO toDTO(Customer model) {
        if (model == null) return null;
        return new CustomerDTO(
                model.getAccountNumber(),
                model.getName(),
                model.getAddress(),
                model.getTelephone(),
                model.getEmail(),
                model.getUnitsConsumed()
        );
    }
}