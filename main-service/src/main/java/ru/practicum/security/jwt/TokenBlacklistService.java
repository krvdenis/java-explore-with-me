package ru.practicum.security.jwt;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Date;

@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TokenBlacklistService {
    StringRedisTemplate redisTemplate;
    JwtUtils jwtUtils;
    static String BLACKLIST_PREFIX = "blacklist";

    public void blacklistToken(String token) {
        Date expirationDate = jwtUtils.getExpirationDateFromToken(token);
        long remainingTimeMs = expirationDate.getTime() - System.currentTimeMillis();

        if (remainingTimeMs > 0) {
            String key = BLACKLIST_PREFIX + token;
            redisTemplate.opsForValue().set(key, "revoked", Duration.ofMillis(remainingTimeMs));
            log.info("Токен помещен в чёрный список Redis на {} мс", remainingTimeMs);
        }
    }

    public boolean isBlacklisted(String token) {
        String key = BLACKLIST_PREFIX + token;
        return redisTemplate.hasKey(key);
    }
}
