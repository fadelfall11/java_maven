package com.groupeisi.ecommerce.services.impl;

import com.groupeisi.ecommerce.dto.AchatDTO;
import com.groupeisi.ecommerce.entities.Achat;
import com.groupeisi.ecommerce.entities.Produit;
import com.groupeisi.ecommerce.entities.User;
import com.groupeisi.ecommerce.mappers.AchatMapper;
import com.groupeisi.ecommerce.repository.IAchatRepository;
import com.groupeisi.ecommerce.repository.IProduitRepository;
import com.groupeisi.ecommerce.repository.IUserRepository;
import com.groupeisi.ecommerce.repository.AchatRepository;
import com.groupeisi.ecommerce.repository.ProduitRepository;
import com.groupeisi.ecommerce.repository.UserRepository;
import com.groupeisi.ecommerce.services.IAchatService;
import org.apache.log4j.Logger;

import java.util.List;

public class AchatService implements IAchatService {

    private static final Logger logger = Logger.getLogger(AchatService.class);

    private final IAchatRepository achatRepository = new AchatRepository();
    private final IProduitRepository produitRepository = new ProduitRepository();
    private final IUserRepository userRepository = new UserRepository();

    @Override
    public AchatDTO save(AchatDTO dto) {
        logger.info("Création achat pour produit id: " + dto.getProductId());
        Achat entity = AchatMapper.toEntity(dto);
        if (dto.getProductId() != null) {
            Produit product = produitRepository.get(dto.getProductId());
            if (product != null) entity.setProduct(product);
        }
        if (dto.getUserId() != null) {
            User user = userRepository.get(dto.getUserId());
            if (user != null) entity.setUser(user);
        }
        entity = achatRepository.save(entity);
        logger.info("Achat créé avec id: " + entity.getId());
        return AchatMapper.toDTO(entity);
    }

    @Override
    public AchatDTO update(AchatDTO dto) {
        logger.info("Mise à jour achat id: " + dto.getId());
        Achat entity = AchatMapper.toEntity(dto);
        Achat existing = achatRepository.get(dto.getId());
        if (existing != null) {
            entity.setId(existing.getId());
            if (dto.getProductId() != null) {
                Produit product = produitRepository.get(dto.getProductId());
                if (product != null) entity.setProduct(product);
            } else {
                entity.setProduct(existing.getProduct());
            }
            if (dto.getUserId() != null) {
                User user = userRepository.get(dto.getUserId());
                if (user != null) entity.setUser(user);
            } else {
                entity.setUser(existing.getUser());
            }
            entity = achatRepository.update(entity);
        }
        return AchatMapper.toDTO(entity);
    }

    @Override
    public void remove(Long id) {
        logger.info("Suppression achat id: " + id);
        achatRepository.remove(id);
    }

    @Override
    public AchatDTO get(Long id) {
        logger.debug("Récupération achat id: " + id);
        return AchatMapper.toDTO(achatRepository.get(id));
    }

    @Override
    public List<AchatDTO> getAll() {
        logger.debug("Récupération de tous les achats");
        return AchatMapper.toDTOList(achatRepository.getAll());
    }
}
