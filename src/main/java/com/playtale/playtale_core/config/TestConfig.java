package com.playtale.playtale_core.config;

import com.playtale.playtale_core.domain.user.User;
import com.playtale.playtale_core.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;


    @Override
    public void run(String... args) throws Exception {

        User u1 = new User(null, "John", "john@email.com", "123456789");
        User u2 = new User(null, "Mary", "mary@email.com", "987654321");

        userRepository.saveAll(Arrays.asList(u1, u2));
    }
}
