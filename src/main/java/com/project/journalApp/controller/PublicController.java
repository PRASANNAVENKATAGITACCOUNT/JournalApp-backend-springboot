package com.project.journalApp.controller;


import com.project.journalApp.entity.UserEntity;
import com.project.journalApp.services.UserEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/public/")
public class PublicController {

    @Autowired
    private UserEntityService userService;


    @PostMapping("/create-user")
    public void createUser(@RequestBody UserEntity userEntity){
        userService.saveNewUserEntity(userEntity);
    }

    @PostMapping("/health-check")
    public String healthCheck(){
        return "Health Ok.";
    }
}
