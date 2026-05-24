package com.mounish.bankingplatform.security.config;

import com.mounish.bankingplatform.security.entity.AppUser;
import com.mounish.bankingplatform.security.entity.Role;
import com.mounish.bankingplatform.security.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AdminBootstrap implements CommandLineRunner {

    private final AppUserRepository appUserRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        String username = "admin";

        boolean exists =
                appUserRepository
                        .findByUsername(username)
                        .isPresent();

        if (!exists) {

            AppUser admin =
                    AppUser.builder()
                            .username(username)
                            .password(
                                    passwordEncoder.encode(
                                            "admin123"
                                    )
                            )
                            .role(Role.ADMIN)
                            .createdAt(LocalDateTime.now())
                            .build();

            appUserRepository.save(admin);
        }
    }
}