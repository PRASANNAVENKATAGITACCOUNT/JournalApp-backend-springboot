package com.project.journalApp.controller;


import com.project.journalApp.entity.UserEntity;
import com.project.journalApp.services.UserEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserEntityService userService;

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody UserEntity userEntity){
        Authentication authentication  = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        Optional<UserEntity> user = userService.getUserByUserName(username);
        if(user.isPresent()){
            user.get().setUserName(userEntity.getUserName());
            user.get().setPassword(userEntity.getPassword());
            userService.saveNewUserEntity(user.get());
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUser(){
        Authentication authentication  = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        userService.deleteUserByName(username);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }




}
