package com.groupeisi.ecommerce.services.impl;

import com.groupeisi.ecommerce.dto.ProduitDTO;
import com.groupeisi.ecommerce.entities.Produit;
import com.groupeisi.ecommerce.entities.User;
import com.groupeisi.ecommerce.mappers.ProduitMapper;
import com.groupeisi.ecommerce.repository.IProduitRepository;
import com.groupeisi.ecommerce.repository.IUserRepository;
import com.groupeisi.ecommerce.repository.ProduitRepository;
import com.groupeisi.ecommerce.repository.UserRepository;
import com.groupeisi.ecommerce.services.IProduitService;
import org.apache.log4j.Logger;

import java.util.List;

public class ProduitService implements IProduitService {

    private static final Logger logger = Logger.getLogger(ProduitService.class);

    private final IProduitRepository produitRepository = new ProduitRepository();
    private final IUserRepository userRepository = new UserRepository();

    @Override
    public ProduitDTO save(ProduitDTO dto) {
        logger.info("Création produit ref: " + dto.getRef());
        if (dto.getRef() != null && produitRepository.findByRef(dto.getRef()) != null) {
            throw new IllegalArgumentException("REF_EXISTS");
        }
        Produit entity = ProduitMapper.toEntity(dto);
        if (dto.getUserId() != null) {
            User user = userRepository.get(dto.getUserId());
            if (user != null) entity.setUser(user);
        }
        entity = produitRepository.save(entity);
        logger.info("Produit créé avec id: " + entity.getId());
        return ProduitMapper.toDTO(entity);
    }

    @Override
    public ProduitDTO update(ProduitDTO dto) {
        logger.info("Mise à jour produit id: " + dto.getId());
        Produit entity = ProduitMapper.toEntity(dto);
        Produit existing = produitRepository.get(dto.getId());
        if (existing != null) {
            if (dto.getRef() != null) {
                Produit byRef = produitRepository.findByRef(dto.getRef());
                if (byRef != null && byRef.getId() != null && !byRef.getId().equals(existing.getId())) {
                    throw new IllegalArgumentException("REF_EXISTS");
                }
            }
            entity.setId(existing.getId());
            if (dto.getUserId() != null) {
                User user = userRepository.get(dto.getUserId());
                if (user != null) entity.setUser(user);
            } else {
                entity.setUser(existing.getUser());
            }
            entity = produitRepository.update(entity);
        }
        return ProduitMapper.toDTO(entity);
    }

    @Override
    public void remove(Long id) {
        logger.info("Suppression produit id: " + id);
        produitRepository.remove(id);
    }

    @Override
    public ProduitDTO get(Long id) {
        logger.debug("Récupération produit id: " + id);
        return ProduitMapper.toDTO(produitRepository.get(id));
    }

    @Override
    public List<ProduitDTO> getAll() {
        logger.debug("Récupération de tous les produits");
        return ProduitMapper.toDTOList(produitRepository.getAll());
    }
}
