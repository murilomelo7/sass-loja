package com.murilo.modules.auth;

import com.murilo.modules.auth.dto.LoginRequest;
import com.murilo.modules.auth.dto.LoginResponse;
import com.murilo.modules.user.entity.User;
import com.murilo.modules.user.service.UserService;
import com.murilo.security.PasswordService;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.time.Duration;
import java.util.Set;

@ApplicationScoped
public class AuthService {

    @Inject
    UserService userService;

    @Inject
    PasswordService passwordService;

    public LoginResponse login(LoginRequest request) {

        User user = userService.findByEmail(request.email);

        if (!passwordService.verify(request.password, user.password)) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = Jwt.issuer("saas-app")
                .subject(user.email)
                .groups(
                        user.roles.stream()
                                .map(role -> role.name)
                                .collect(java.util.stream.Collectors.toSet())
                )
                .expiresIn(Duration.ofHours(2))
                .sign();

        return new LoginResponse(token);
    }
}