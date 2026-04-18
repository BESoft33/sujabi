package com.placeholder.api.repository;

import com.placeholder.api.entity.User;
import com.placeholder.api.entity.UserCredentials;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserCredentialsRepository extends JpaRepository<UserCredentials, Long> {
    Optional<UserCredentials> findByUser(User user);
    Optional<UserCredentials> findByUserId(Long userId);
}