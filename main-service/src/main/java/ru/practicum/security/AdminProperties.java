package ru.practicum.security;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app.admin")
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AdminProperties {
    String email;
    String name;
    String password;
}
