package com.groupeisi.ecommerce.mappers;

import com.groupeisi.ecommerce.dto.UserDTO;
import com.groupeisi.ecommerce.entities.User;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class UserMapper {

    private UserMapper() {
    }

    public static User toEntity(UserDTO dto) {
        if (dto == null) return null;
        User u = new User();
        u.setId(dto.getId());
        u.setEmail(dto.getEmail());
        u.setPassword(dto.getPassword());
        return u;
    }

    public static UserDTO toDTO(User entity) {
        if (entity == null) return null;
        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setEmail(entity.getEmail());
        dto.setPassword(entity.getPassword());
        return dto;
    }

    public static List<UserDTO> toDTOList(List<User> entities) {
        if (entities == null) return Collections.emptyList();
        return entities.stream().map(UserMapper::toDTO).collect(Collectors.toList());
    }
}
