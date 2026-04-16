package com.groupeisi.ecommerce.mappers;

import com.groupeisi.ecommerce.dto.AchatDTO;
import com.groupeisi.ecommerce.entities.Achat;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class AchatMapper {

    private AchatMapper() {
    }

    /**
     * Mappe uniquement les champs simples et les IDs (productId, userId). La couche service récupérera les entités.
     */
    public static Achat toEntity(AchatDTO dto) {
        if (dto == null) return null;
        Achat a = new Achat();
        a.setId(dto.getId());
        a.setDateP(dto.getDateP());
        a.setQuantity(dto.getQuantity());
        return a;
    }

    public static AchatDTO toDTO(Achat entity) {
        if (entity == null) return null;
        AchatDTO dto = new AchatDTO();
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

    public static List<AchatDTO> toDTOList(List<Achat> entities) {
        if (entities == null) return Collections.emptyList();
        return entities.stream().map(AchatMapper::toDTO).collect(Collectors.toList());
    }
}
