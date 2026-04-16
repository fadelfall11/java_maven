package com.groupeisi.ecommerce.services;

import com.groupeisi.ecommerce.dto.AchatDTO;

import java.util.List;

public interface IAchatService {

    AchatDTO save(AchatDTO dto);

    AchatDTO update(AchatDTO dto);

    void remove(Long id);

    AchatDTO get(Long id);

    List<AchatDTO> getAll();
}
