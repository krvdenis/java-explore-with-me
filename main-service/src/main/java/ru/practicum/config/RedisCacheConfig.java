package ru.practicum.config;

import org.springframework.boot.autoconfigure.cache.RedisCacheManagerBuilderCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;

import java.time.Duration;

@Configuration
@EnableCaching
public class RedisCacheConfig {

    @Bean
    public RedisCacheConfiguration cacheConfiguration() {
        return RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(15))
                .disableCachingNullValues();
    }

    @Bean
    public RedisCacheManagerBuilderCustomizer redisCacheManagerBuilderCustomizer(
            RedisCacheConfiguration defaultConfig) {
        return builder -> builder
                // Группа "users": храним 15 минут
                .withCacheConfiguration("users", defaultConfig.entryTtl(Duration.ofMinutes(15)))
                // Группа "categories": справочник меняется редко, храним 6 часов
                .withCacheConfiguration("categories", defaultConfig.entryTtl(Duration.ofHours(6)))
                // Группа "categories_list": справочник меняется редко, храним 6 часов
                .withCacheConfiguration("categories_list", defaultConfig.entryTtl(Duration.ofHours(6)))
                // Группа "events": данные динамичные, храним всего 2 минуты
                .withCacheConfiguration("events", defaultConfig.entryTtl(Duration.ofMinutes(2)))
                // Группа "compilations": данные храним 15 минут
                .withCacheConfiguration("compilations", defaultConfig.entryTtl(Duration.ofMinutes(15)))
                // Группа "compilations_list": данные храним 15 минут
                .withCacheConfiguration("compilations_list", defaultConfig.entryTtl(Duration.ofMinutes(15)))
                // Группа "own_requests_list": данные динамичные, храним всего 3 минуты
                .withCacheConfiguration("own_requests_list", defaultConfig.entryTtl(Duration.ofMinutes(3)));
    }
}
