package com.ambitious.coder.user_management.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ambitious.coder.user_management.dto.Response;
import com.ambitious.coder.user_management.dto.UserRequest;
import com.ambitious.coder.user_management.service.UserService;

@RestController
public class UserController{
    private UserService user_service;

    public UserController(UserService user_service){
        this.user_service = user_service;
    }

    @PostMapping("/user")
    public ResponseEntity<Response> createUser(@RequestBody UserRequest user){
        System.out.println(user);
        if(user_service == null){
            System.out.println("user service is null");
            Response resp = new Response("user service is null", null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
        }
        Response respBody = user_service.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(respBody);
    }
}