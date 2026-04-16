package com.groupeisi.ecommerce.services;

import com.groupeisi.ecommerce.dto.VenteDTO;

import java.util.List;

public interface IVenteService {

    VenteDTO save(VenteDTO dto);

    VenteDTO update(VenteDTO dto);

    void remove(Long id);

    VenteDTO get(Long id);

    List<VenteDTO> getAll();
}
