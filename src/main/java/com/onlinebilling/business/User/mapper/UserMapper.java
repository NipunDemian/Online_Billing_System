package com.onlinebilling.business.User.mapper;

import com.onlinebilling.business.User.dto.UserDTO;
import com.onlinebilling.business.User.model.User;

public class UserMapper {
    public static User toModel(UserDTO dto) {
        if (dto == null) return null;
        return new User(
                dto.getID(),
                dto.getName(),
                dto.getRole(),
                dto.getPassword()
        );
    }

    public static UserDTO toDTO(User model) {
        if (model == null) return null;
        return new UserDTO(
                model.getId(),
                model.getUsername(),
                model.getRole(),
                model.getPassword()
        );
    }
}
