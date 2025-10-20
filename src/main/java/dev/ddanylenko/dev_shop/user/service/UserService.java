package dev.ddanylenko.dev_shop.user.service;

import dev.ddanylenko.dev_shop.user.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
}
