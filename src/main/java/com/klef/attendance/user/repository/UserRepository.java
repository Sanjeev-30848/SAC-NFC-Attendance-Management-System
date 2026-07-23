package com.klef.attendance.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.attendance.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> 
{

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

}