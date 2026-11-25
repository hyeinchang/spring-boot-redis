package com.fastcampus.springbootredis.service;

import com.fastcampus.springbootredis.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class CacheServiceTest {
    @Autowired
    private CacheService cacheService;

    @Test
    void cacheDataService() {
        // Given
        User user = new User(1L, "testUser", "test@example.com", LocalDateTime.now());

        // When
        cacheService.cacheData("user:1", user, 60);
        Optional<User> cacheUser = cacheService.getCachedData("user:1", User.class);

        // Then
        assertTrue(cacheUser.isPresent());
        assertEquals(user.getUsername(), cacheUser.get().getUsername());
    }
}
