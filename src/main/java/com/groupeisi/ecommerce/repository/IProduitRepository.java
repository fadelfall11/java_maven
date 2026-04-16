package com.groupeisi.ecommerce.repository;

import com.groupeisi.ecommerce.entities.Produit;

public interface IProduitRepository extends IRepository<Produit> {

    Produit findByRef(String ref);
}
