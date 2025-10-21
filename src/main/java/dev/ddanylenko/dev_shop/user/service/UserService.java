package dev.ddanylenko.dev_shop.user.service;

import dev.ddanylenko.dev_shop.user.model.UserDto;
import dev.ddanylenko.dev_shop.user.model.UserEntity;
import dev.ddanylenko.dev_shop.user.model.UserMapper;
import dev.ddanylenko.dev_shop.user.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final Logger logger = LoggerFactory.getLogger(UserService.class);

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserEntity> getAll() {
        logger.info("Getting all users");
        return userRepository.findAll();
    }

    public UserEntity getById(long id) {
        logger.info("Getting user with id {}", id);
        return findById(id);
    }

    public UserEntity createUser(UserDto userDto){
        logger.info("Creating new user {}", userDto);
        if(userDto.getId() != null){
            throw new IllegalArgumentException("User id should be null");
        }
        UserEntity userEntity = UserMapper.UserDtoToUserEntity(userDto);
        return userRepository.save(userEntity);
    }

    public UserEntity updateUser(UserDto userDto) {
        logger.info("Updating user {}", userDto);
        UserEntity userEntity = findById(userDto.getId());
        userEntity = UserMapper.UserDtoToUserEntity(userDto);
        return userRepository.save(userEntity);
    }

    public UserEntity findById(long id){
        return userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Wasn't founded user with id: " + id));
    }
}
