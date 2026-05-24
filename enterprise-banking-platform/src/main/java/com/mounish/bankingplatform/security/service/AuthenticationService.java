package com.mounish.bankingplatform.security.service;

import com.mounish.bankingplatform.security.dto.LoginRequest;
import com.mounish.bankingplatform.security.dto.LoginResponse;
import com.mounish.bankingplatform.security.entity.AppUser;
import com.mounish.bankingplatform.security.jwt.JwtService;
import com.mounish.bankingplatform.security.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final AppUserRepository appUserRepository;

    private final JwtService jwtService;

    private final PasswordEncoder passwordEncoder;

    public LoginResponse login(LoginRequest request) {

        AppUser user =
                appUserRepository.findByUsername(
                        request.username()
                ).orElseThrow(() ->
                        new RuntimeException("Invalid credentials")
                );

//        // TEMPORARY plain password check
//        if (!user.getPassword().equals(request.password())) {
//            throw new RuntimeException("Invalid credentials");
//        }
        if (!passwordEncoder.matches(
                request.password(),
                user.getPassword()
        )) {
            throw new RuntimeException("Invalid credentials");
        }

        String token =
                jwtService.generateToken(user.getUsername(), user.getRole().name());

        return new LoginResponse(token);
    }
}