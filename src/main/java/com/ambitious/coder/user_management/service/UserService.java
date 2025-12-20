package com.ambitious.coder.user_management.service;

import com.ambitious.coder.user_management.dto.UserRequest;
import com.ambitious.coder.user_management.entity.UserEntity;
import com.ambitious.coder.user_management.dto.Response;
import com.ambitious.coder.user_management.dao.UserRepo;
import com.ambitious.coder.user_management.exception.NotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
import java.lang.Exception;

@Service
public class UserService{
    private UserRepo userRepo;

    public UserService(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    @Transactional
    public UserEntity createUser(UserRequest input){
        System.out.println("In createUser");
        UserEntity user = new UserEntity(input.name(), input.email(), input.password());
        
        UserEntity res = userRepo.save(user);

        res = userRepo.save(user);
        res = userRepo.save(user);
        res = userRepo.save(user);
        user.setName("asdf");
        res = userRepo.save(user);

        return res;
    }


    public UserEntity findByEmail(String email)  {
        UserEntity user = userRepo.findByEmail(email).orElseThrow(() -> new NotFoundException("User not found"));
        return user;
    }

    public UserEntity updateUser(UserRequest input){
        UserEntity user = findByEmail(input.email());
        user.setName(input.name());
        user.setPassword(input.password());
        return userRepo.save(user);
    }


    @Transactional
    public Boolean deleteByEmail(String email){
        long res = userRepo.deleteByEmail(email);
        if (res == 0){
            throw new NotFoundException(String.format("User not found for email %s", email));
        }
        return true;
    }
}