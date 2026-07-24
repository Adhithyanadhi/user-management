package com.ambitious.coder.user_management.service;

import com.ambitious.coder.user_management.dto.UserRequest;
import com.ambitious.coder.user_management.entity.UserEntity;
import com.ambitious.coder.user_management.dao.UserRepo;
import com.ambitious.coder.user_management.exception.NotFoundException;
import com.ambitious.coder.user_management.exception.BadRequestException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
public class UserService{
    private UserRepo userRepo;

    public UserService(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    @Transactional
    public UserEntity createUser(UserRequest input) throws BadRequestException {
        System.out.println("In createUser");
        UserEntity existing = findByEmail(input.email());
        System.out.println("exisint " + existing);
        if(existing.getId() != 0){
            throw new BadRequestException("user exists");
        }
        System.out.println("exisint " + existing);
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
        try{
            UserEntity user = userRepo.findByEmail(email).orElseThrow(() -> new NotFoundException("User not found"));

        } catch(Exception e) {
            System.out.println(e);
        }
        return user;
    }

    public List<UserEntity> getAllUsers()  {
        List<UserEntity> users = userRepo.findAll();
        return users;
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