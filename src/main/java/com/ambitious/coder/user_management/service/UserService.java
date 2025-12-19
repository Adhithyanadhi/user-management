package com.ambitious.coder.user_management.service;

import com.ambitious.coder.user_management.dto.UserRequest;
import com.ambitious.coder.user_management.entity.UserEntity;
import com.ambitious.coder.user_management.dto.Response;
import com.ambitious.coder.user_management.dao.UserRepo;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserService{
    private UserRepo userRepo;

    public UserService(UserRepo userRepo){
        this.userRepo = userRepo;
    }

    @Transactional
    public Response createUser(UserRequest input){
        System.out.println("In createUser");
        UserEntity user = new UserEntity(input.name(), input.email(), input.password());
        
        UserEntity res = userRepo.save(user);

        res = userRepo.save(user);
        res = userRepo.save(user);
        res = userRepo.save(user);
        user.setName("asdf");
        res = userRepo.save(user);

        Response resp;
        if(res.getId() != 0){
            resp = new Response("User Created Successfully", res);
        } else {
            resp = new Response("Failed user creation", null);
        }
        return resp;
    }
}