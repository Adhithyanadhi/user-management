package com.ambitious.coder.user_management.dao;

import com.ambitious.coder.user_management.entity.UserEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<UserEntity, Integer> {
    Optional<UserEntity> findByEmail(String email) throws Exception;
    long deleteByEmail(String email);
    List<UserEntity> findAll();
}
