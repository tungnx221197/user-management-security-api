package com.example.api04.repository;

import com.example.api04.dto.UserDto;
import com.example.api04.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

  boolean existsByEmail(String email);

  boolean existsByUsername(String username);

  Optional<User> findByUsernameOrEmail(String username, String email);
}
