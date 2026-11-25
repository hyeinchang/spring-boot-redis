package com.fastcampus.springbootredis.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class CacheService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    @Autowired
    public CacheService(RedisTemplate<String, Object> redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public void cacheData(String key, Object data, long timeoutSecond) {
        try {
            redisTemplate.opsForValue().set(key, data, timeoutSecond, TimeUnit.SECONDS);
            log.info("Data cached data: {}", key);
        } catch (Exception e) {
            throw new RuntimeException("Cache operation failed", e);
        }
    }

    public <T> Optional<T> getCachedData(String key, Class<T> type) {
        try {
            Object data = redisTemplate.opsForValue().get(key);
            if (data == null) {
                return Optional.empty();
            }
            return Optional.of(objectMapper.convertValue(data, type));
        } catch (Exception e) {
            log.error("Error retrieving cached data: {}", e.getMessage());
            return Optional.empty();
        }
    }

    public void deleteCacheData(String key) {
        try {
            redisTemplate.delete(key);
            log.info("Cache deleted successfully for key: {}", key);
        } catch (Exception e) {
            log.error("Error deleting cached data: {}", e.getMessage());
            throw new  RuntimeException("Cache delete failed", e);
        }
    }
}
