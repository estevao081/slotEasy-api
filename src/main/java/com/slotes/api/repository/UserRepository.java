package com.slotes.api.repository;

import com.slotes.api.model.Product;
import com.slotes.api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByDrt(String drt);
    boolean existsByDrt(String drt);
    boolean existsByDrtAndIdNot(String drt, Long id);
    Optional<User> findByName(String name);
    List<User> findByNameContainingIgnoreCase(String name);
}
