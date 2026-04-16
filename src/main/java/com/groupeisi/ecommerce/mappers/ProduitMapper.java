package com.groupeisi.ecommerce.mappers;

import com.groupeisi.ecommerce.dto.ProduitDTO;
import com.groupeisi.ecommerce.entities.Produit;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class ProduitMapper {

    private ProduitMapper() {
    }

    /**
     * Mappe uniquement les champs simples et userId. La couche service récupérera l'entité User.
     */
    public static Produit toEntity(ProduitDTO dto) {
        if (dto == null) return null;
        Produit p = new Produit();
        p.setId(dto.getId());
        p.setRef(dto.getRef());
        p.setName(dto.getName());
        p.setStock(dto.getStock());
        return p;
    }

    public static ProduitDTO toDTO(Produit entity) {
        if (entity == null) return null;
        ProduitDTO dto = new ProduitDTO();
        dto.setId(entity.getId());
        dto.setRef(entity.getRef());
        dto.setName(entity.getName());
        dto.setStock(entity.getStock());
        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getId());
            dto.setUserEmail(entity.getUser().getEmail());
        }
        return dto;
    }

    public static List<ProduitDTO> toDTOList(List<Produit> entities) {
        if (entities == null) return Collections.emptyList();
        return entities.stream().map(ProduitMapper::toDTO).collect(Collectors.toList());
    }
}
