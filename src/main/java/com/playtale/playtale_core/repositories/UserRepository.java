package com.playtale.playtale_core.repositories;

import com.playtale.playtale_core.domain.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

}
