package com.project.journalApp.services;


import com.project.journalApp.entity.JournalEntity;
import com.project.journalApp.entity.UserEntity;
import com.project.journalApp.repositories.UserEntityRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class UserEntityService {


    @Autowired
    private UserEntityRepository userEntityRepository;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    public UserEntity saveNewUserEntity(UserEntity userEntity){
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword())) ;
        userEntity.setRoles(Arrays.asList("USER"));
        return userEntityRepository.save(userEntity);
    }

    public void saveUserEntity(UserEntity user){
        userEntityRepository.save(user);
    }

    public List<UserEntity> getAllUsers() {
        return userEntityRepository.findAll();
    }

    public Optional<UserEntity> getUserByUserName(String userName){
        return Optional.of(userEntityRepository.findByUserName(userName));
    }

    public List<JournalEntity> getAllJournalByUserName(String username){
        UserEntity entity=userEntityRepository.findByUserName(username);
        if(entity!=null) {
            return entity.getJournalEntities();
        }else{
            return null;
        }
    }
    public boolean deleteUserById(ObjectId id){
        try {
            userEntityRepository.deleteById(id);
            return true;
        }catch (Exception e){
            return false;
        }
    }
    public boolean deleteUserByName(String username){
        try {
            userEntityRepository.deleteByUserName(username);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    public UserEntity saveAdmin(UserEntity userEntity) {
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword())) ;
        userEntity.setRoles(Arrays.asList("USER","ADMIN"));
        return userEntityRepository.save(userEntity);
    }
}
