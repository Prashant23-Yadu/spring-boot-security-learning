package com.qsp.auth.demo.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.auth.demo.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
//Optional avoids NullPointerException
//Spring automatically generates query
    Optional<User> findByEmail(String email);
}
