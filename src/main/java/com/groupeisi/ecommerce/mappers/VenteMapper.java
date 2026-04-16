package com.groupeisi.ecommerce.mappers;

import com.groupeisi.ecommerce.dto.VenteDTO;
import com.groupeisi.ecommerce.entities.Vente;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class VenteMapper {

    private VenteMapper() {
    }

    /**
     * Mappe uniquement les champs simples et les IDs (productId, userId). La couche service récupérera les entités.
     */
    public static Vente toEntity(VenteDTO dto) {
        if (dto == null) return null;
        Vente v = new Vente();
        v.setId(dto.getId());
        v.setDateP(dto.getDateP());
        v.setQuantity(dto.getQuantity());
        return v;
    }

    public static VenteDTO toDTO(Vente entity) {
        if (entity == null) return null;
        VenteDTO dto = new VenteDTO();
        dto.setId(entity.getId());
        dto.setDateP(entity.getDateP());
        dto.setQuantity(entity.getQuantity());
        if (entity.getProduct() != null) {
            dto.setProductId(entity.getProduct().getId());
            dto.setProductRef(entity.getProduct().getRef());
        }
        if (entity.getUser() != null) {
            dto.setUserId(entity.getUser().getId());
            dto.setUserEmail(entity.getUser().getEmail());
        }
        return dto;
    }

    public static List<VenteDTO> toDTOList(List<Vente> entities) {
        if (entities == null) return Collections.emptyList();
        return entities.stream().map(VenteMapper::toDTO).collect(Collectors.toList());
    }
}
