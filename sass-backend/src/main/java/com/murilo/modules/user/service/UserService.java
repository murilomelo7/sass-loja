package com.murilo.modules.user.service;

import com.murilo.modules.user.dto.RegisterUserRequest;
import com.murilo.modules.user.entity.Role;
import com.murilo.modules.user.entity.User;
import com.murilo.modules.user.repository.UserRepository;
import com.murilo.security.PasswordService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Set;

@ApplicationScoped
public class UserService {

    @Inject
    UserRepository userRepository;

    @Inject
    PasswordService passwordService;

    @Transactional
    public User register(RegisterUserRequest request) {
        if (userRepository.findByEmail(request.email).isPresent()) {
            throw new RuntimeException("Email Already exists");
        }

        User user = new User();
        user.name = request.name;
        user.email = request.email;
        user.password = passwordService.hash(request.password);

        Role clientRole = Role.find("name", "CLIENT").firstResult();

        user.roles = Set.of(clientRole);

        userRepository.persist(user);

        return user;
    }

    public List<User> listAll() {
        return userRepository.listAll();
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}