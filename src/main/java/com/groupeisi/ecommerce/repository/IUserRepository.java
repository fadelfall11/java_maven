package com.groupeisi.ecommerce.repository;

import com.groupeisi.ecommerce.entities.User;

public interface IUserRepository extends IRepository<User> {

    User findByEmail(String email);
}
