package com.app.rhkjk;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.rhkjk.models.User;

public interface UserRepo extends JpaRepository<User, Long> {
        Optional<User> findByEmail(String email);
}
