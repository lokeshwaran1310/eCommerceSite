package com.example.eCommerceSite.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import com.example.eCommerceSite.entity.User;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class UserRepoTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private UserRepo userRepo;

    @Test
    void testFindByUsername() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@test.com");
        user.setPassword("password");
        user.setRole("CUSTOMER");
        
        entityManager.persistAndFlush(user);
        
        User found = userRepo.findByUsername("testuser");
        
        assertNotNull(found);
        assertEquals("testuser", found.getUsername());
        assertEquals("test@test.com", found.getEmail());
    }

    @Test
    void testFindByRole() {
        User user1 = new User();
        user1.setUsername("admin");
        user1.setEmail("admin@test.com");
        user1.setPassword("password");
        user1.setRole("ADMIN");
        
        User user2 = new User();
        user2.setUsername("customer");
        user2.setEmail("customer@test.com");
        user2.setPassword("password");
        user2.setRole("CUSTOMER");
        
        entityManager.persistAndFlush(user1);
        entityManager.persistAndFlush(user2);
        
        List<User> admins = userRepo.findByRole("ADMIN");
        
        assertEquals(1, admins.size());
        assertEquals("admin", admins.get(0).getUsername());
    }

    @Test
    void testFindByUsernameNotFound() {
        User found = userRepo.findByUsername("nonexistent");
        assertNull(found);
    }
}