package com.playtale.playtale_core.services;

import com.playtale.playtale_core.domain.user.User;
import com.playtale.playtale_core.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public List<User> findAll(){
        return repository.findAll();
    }

    public User findById(UUID id) {
        Optional<User> obj = repository.findById(id);
        return obj.get();
    }
}
