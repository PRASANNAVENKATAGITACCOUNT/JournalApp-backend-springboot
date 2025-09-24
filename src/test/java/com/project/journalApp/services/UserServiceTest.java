package com.project.journalApp.services;

import com.project.journalApp.entity.UserEntity;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    UserEntityService userEntityService;

    @ParameterizedTest
    @ValueSource(strings = {
            "Vinod Kumar",
            "Vikram",
            "Akash"
    })
    public void getCreatedUsers(String username){
        assertNotNull(userEntityService.getUserByUserName(username));
    }


    @ParameterizedTest
    @ArgumentsSource(UserArgumentsProvider.class)
    public void createUser(UserEntity user){
        assertNotNull(userEntityService.saveNewUserEntity(user));
    }







}
