package com.naxe.config.cache.local;

import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.Collections;
import java.util.concurrent.TimeUnit;


@SuppressWarnings("squid:S3740")
@Slf4j
@Configuration
@EnableCaching
@ConditionalOnProperty(value = "app.cache.local.enable", havingValue = "true", matchIfMissing = true)
public class LocalCacheConfig {

    @Value("${app.cache.local.timeoutSeconds}")
    private long timeoutSeconds;

    @Bean
    public Caffeine caffeineConfig() {
        return Caffeine.newBuilder().expireAfterWrite(timeoutSeconds, TimeUnit.SECONDS);
    }

    @Bean
    @Primary
    public CacheManager localCacheManager(Caffeine caffeineCacheBuilder) {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager();
        cacheManager.setCacheNames(Collections.singletonList("localCache"));
        log.info("Configuring local cache manager");
        log.info("Using caffeine: {}", caffeineCacheBuilder.toString());

        cacheManager.setCaffeine(caffeineCacheBuilder);
        return cacheManager;
    }

    @Bean("customKeyGenerator")
    public KeyGenerator keyGenerator() {
        return new CustomKeyGenerator();
    }
}