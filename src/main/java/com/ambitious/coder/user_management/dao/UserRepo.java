package com.ambitious.coder.user_management.dao;

import com.ambitious.coder.user_management.entity.UserEntity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity, Integer> {}
