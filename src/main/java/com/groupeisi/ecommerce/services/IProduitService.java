package com.groupeisi.ecommerce.services;

import com.groupeisi.ecommerce.dto.ProduitDTO;

import java.util.List;

public interface IProduitService {

    ProduitDTO save(ProduitDTO dto);

    ProduitDTO update(ProduitDTO dto);

    void remove(Long id);

    ProduitDTO get(Long id);

    List<ProduitDTO> getAll();
}
