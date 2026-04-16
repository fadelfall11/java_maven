package com.groupeisi.ecommerce.services.impl;

import com.groupeisi.ecommerce.dto.VenteDTO;
import com.groupeisi.ecommerce.entities.Produit;
import com.groupeisi.ecommerce.entities.User;
import com.groupeisi.ecommerce.entities.Vente;
import com.groupeisi.ecommerce.mappers.VenteMapper;
import com.groupeisi.ecommerce.repository.IProduitRepository;
import com.groupeisi.ecommerce.repository.IUserRepository;
import com.groupeisi.ecommerce.repository.IVenteRepository;
import com.groupeisi.ecommerce.repository.ProduitRepository;
import com.groupeisi.ecommerce.repository.UserRepository;
import com.groupeisi.ecommerce.repository.VenteRepository;
import com.groupeisi.ecommerce.services.IVenteService;
import org.apache.log4j.Logger;

import java.util.List;

public class VenteService implements IVenteService {

    private static final Logger logger = Logger.getLogger(VenteService.class);

    private final IVenteRepository venteRepository = new VenteRepository();
    private final IProduitRepository produitRepository = new ProduitRepository();
    private final IUserRepository userRepository = new UserRepository();

    @Override
    public VenteDTO save(VenteDTO dto) {
        logger.info("Création vente pour produit id: " + dto.getProductId());
        Vente entity = VenteMapper.toEntity(dto);
        if (dto.getProductId() != null) {
            Produit product = produitRepository.get(dto.getProductId());
            if (product != null) entity.setProduct(product);
        }
        if (dto.getUserId() != null) {
            User user = userRepository.get(dto.getUserId());
            if (user != null) entity.setUser(user);
        }
        entity = venteRepository.save(entity);
        logger.info("Vente créée avec id: " + entity.getId());
        return VenteMapper.toDTO(entity);
    }

    @Override
    public VenteDTO update(VenteDTO dto) {
        logger.info("Mise à jour vente id: " + dto.getId());
        Vente entity = VenteMapper.toEntity(dto);
        Vente existing = venteRepository.get(dto.getId());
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
            entity = venteRepository.update(entity);
        }
        return VenteMapper.toDTO(entity);
    }

    @Override
    public void remove(Long id) {
        logger.info("Suppression vente id: " + id);
        venteRepository.remove(id);
    }

    @Override
    public VenteDTO get(Long id) {
        logger.debug("Récupération vente id: " + id);
        return VenteMapper.toDTO(venteRepository.get(id));
    }

    @Override
    public List<VenteDTO> getAll() {
        logger.debug("Récupération de toutes les ventes");
        return VenteMapper.toDTOList(venteRepository.getAll());
    }
}
