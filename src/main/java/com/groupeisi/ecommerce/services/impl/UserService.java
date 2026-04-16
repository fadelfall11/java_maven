package com.groupeisi.ecommerce.services.impl;

import com.groupeisi.ecommerce.dto.UserDTO;
import com.groupeisi.ecommerce.entities.User;
import com.groupeisi.ecommerce.mappers.UserMapper;
import com.groupeisi.ecommerce.repository.IUserRepository;
import com.groupeisi.ecommerce.repository.UserRepository;
import com.groupeisi.ecommerce.services.IUserService;
import org.apache.log4j.Logger;

import java.util.List;

public class UserService implements IUserService {

    private static final Logger logger = Logger.getLogger(UserService.class);

    private final IUserRepository userRepository = new UserRepository();

    @Override
    public UserDTO save(UserDTO dto) {
        logger.info("Création utilisateur: " + dto.getEmail());
        User entity = UserMapper.toEntity(dto);
        entity = userRepository.save(entity);
        logger.info("Utilisateur créé avec id: " + entity.getId());
        return UserMapper.toDTO(entity);
    }

    @Override
    public UserDTO update(UserDTO dto) {
        logger.info("Mise à jour utilisateur id: " + dto.getId());
        User entity = UserMapper.toEntity(dto);
        User existing = userRepository.get(dto.getId());
        if (existing != null) {
            entity.setId(existing.getId());
            entity = userRepository.update(entity);
        }
        return UserMapper.toDTO(entity);
    }

    @Override
    public void remove(Long id) {
        logger.info("Suppression utilisateur id: " + id);
        userRepository.remove(id);
    }

    @Override
    public UserDTO get(Long id) {
        logger.debug("Récupération utilisateur id: " + id);
        return UserMapper.toDTO(userRepository.get(id));
    }

    @Override
    public List<UserDTO> getAll() {
        logger.debug("Récupération de tous les utilisateurs");
        return UserMapper.toDTOList(userRepository.getAll());
    }

    @Override
    public UserDTO login(String email, String password) {
        logger.info("Tentative de connexion: " + email);
        User user = userRepository.findByEmail(email);
        if (user != null && password != null && password.equals(user.getPassword())) {
            logger.info("Connexion réussie: " + email);
            return UserMapper.toDTO(user);
        }
        logger.warn("Échec connexion: " + email);
        return null;
    }
}
