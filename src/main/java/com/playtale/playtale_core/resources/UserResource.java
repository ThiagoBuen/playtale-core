package com.playtale.playtale_core.resources;

import com.playtale.playtale_core.domain.user.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping(value = "/users")
public class UserResource {

    @GetMapping
    public ResponseEntity<User> findAll() {
        User u = new User(UUID.randomUUID(), "John", "john@gmail.com", "99999999");
        return ResponseEntity.ok().body(u);
    }


}
