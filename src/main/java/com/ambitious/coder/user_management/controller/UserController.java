package com.ambitious.coder.user_management.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import org.springframework.validation.annotation.Validated;

import com.ambitious.coder.user_management.dto.Response;
import com.ambitious.coder.user_management.dto.UserRequest;
import com.ambitious.coder.user_management.service.UserService;
import com.ambitious.coder.user_management.entity.UserEntity;

import java.util.List;

@RestController
public class UserController{
    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/user")
    public ResponseEntity<Response> createUser(@RequestBody UserRequest user){
        System.out.println(user);

        UserEntity res = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(new Response("user created successfully", res));
    }


    @GetMapping("/user/list")
    public ResponseEntity<Response> getUserList() {
        List<UserEntity> users = userService.getAllUsers();
        return ResponseEntity.status(HttpStatus.OK).body(new Response("user fetched successfully", users));
    }


    @GetMapping("/user")
    public ResponseEntity<Response> getUser(@RequestParam @NotBlank(message="email cannot be empty") @Email(message="invalid email id") String email) {
        UserEntity user = userService.findByEmail(email);
        return ResponseEntity.status(HttpStatus.OK).body(new Response("user fetched successfully", user));
    }

    @PutMapping("/user")
    public ResponseEntity<Response> editUser(@RequestBody UserRequest input){
        UserEntity user = userService.updateUser(input);
        return ResponseEntity.ok().body(new Response("user updated successfully", user));
    }

    @DeleteMapping("/user/{email}")
    public ResponseEntity<Response> deleteByEmail(@PathVariable @NotBlank @Email String email){
        userService.deleteByEmail(email);
        return ResponseEntity.ok().body(new Response("user deleted successfully", null));
    }
}