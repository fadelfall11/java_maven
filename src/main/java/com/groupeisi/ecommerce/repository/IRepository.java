package com.groupeisi.ecommerce.repository;

import java.util.List;

public interface IRepository<T> {

    T save(T entity);

    T update(T entity);

    void remove(Long id);

    T get(Long id);

    List<T> getAll();
}
