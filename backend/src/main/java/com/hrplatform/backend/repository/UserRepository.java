package com.hrplatform.backend.repository;

import com.hrplatform.backend.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {

    // ✅ REQUIRED for AuthService
    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);
}
