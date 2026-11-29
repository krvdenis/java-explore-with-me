package ru.practicum.security;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.practicum.user.admin.AdminUserService;
import ru.practicum.user.dto.NewUserRequest;

@Component
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DataInitializer implements CommandLineRunner {
    AdminUserService adminUserService;
    AdminProperties adminProperties;

    @Override
    public void run(String... args) {
        String adminEmail = adminProperties.getEmail();

        if (!adminUserService.existsByEmail(adminEmail)) {
            log.info("Супер-администратор по умолчанию не найден. Запуск инициализации...");
            NewUserRequest adminRequest = NewUserRequest.builder()
                    .email(adminEmail)
                    .name(adminProperties.getName())
                    .password(adminProperties.getPassword())
                    .build();
            adminUserService.createSuperAdmin(adminRequest);
        } else {
            log.debug("Супер-администратор по умолчанию ({}) уже существует в БД.", adminEmail);
        }
    }
}