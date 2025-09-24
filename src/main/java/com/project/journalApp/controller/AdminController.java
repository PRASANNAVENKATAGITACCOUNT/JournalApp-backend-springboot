package com.project.journalApp.controller;


import com.project.journalApp.entity.UserEntity;
import com.project.journalApp.services.UserEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {


    @Autowired
    private UserEntityService userService;


    @GetMapping("/all-users")
    public List<UserEntity> getAllUsers(){
        return userService.getAllUsers();
    }

    @PostMapping("/create-admin")
    public UserEntity createAdmin(@RequestBody UserEntity userEntity){
        return userService.saveAdmin(userEntity);
    }
}
