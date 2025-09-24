package com.project.journalApp.services;

import com.project.journalApp.entity.UserEntity;
import com.project.journalApp.repositories.UserEntityRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.mockito.Mockito.when;



public class UserDetailsServiceImplTest {

    @InjectMocks
    public UserDetailsServiceImpl userDetailsService;

    //MockBean for @SpringBootTest
    @Mock
    public UserEntityRepository userRepository;

    @BeforeEach
     void setUp(){
        MockitoAnnotations.initMocks(this);
    }


    @Test
    void loadUserByUsernameTest(){
        UserEntity user = new UserEntity();
        user.setUserName("Vinod");
        user.setPassword("vinod@2005");
        user.setRoles(new ArrayList<>());
        when(userRepository.findByUserName(ArgumentMatchers.anyString()))
                 .thenReturn(user);
        UserDetails userDetails = userDetailsService.loadUserByUsername("Vinod");
        Assertions.assertNotNull(userDetails);
    }


}
