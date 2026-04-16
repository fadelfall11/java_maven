package com.groupeisi.ecommerce.services;

import com.groupeisi.ecommerce.dto.UserDTO;

import java.util.List;

public interface IUserService {

    UserDTO save(UserDTO dto);

    UserDTO update(UserDTO dto);

    void remove(Long id);

    UserDTO get(Long id);

    List<UserDTO> getAll();

    UserDTO login(String email, String password);
}
