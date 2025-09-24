package com.project.journalApp.services;


import com.project.journalApp.entity.JournalEntity;
import com.project.journalApp.entity.UserEntity;
import com.project.journalApp.repositories.JournalEntityRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntityService {

    @Autowired
    private JournalEntityRepository journalEntityRepository;

    @Autowired
    private UserEntityService userService;


    @Transactional
    public JournalEntity saveEntity(JournalEntity journalEntity, String userName){
        try {
            Optional<UserEntity> user = userService.getUserByUserName(userName);
            journalEntity.setDate(LocalDateTime.now());
            JournalEntity saved = journalEntityRepository.save(journalEntity);
            if (user.isPresent()) {
                user.get().getJournalEntities().add(saved);
                userService.saveUserEntity(user.get());
            }
            return saved;
        }catch (Exception e){
            System.out.println(e);
            throw new RuntimeException("An Error occured while saving journal "+ e.getMessage());
        }
    }

    public JournalEntity saveEntity(JournalEntity journalEntity){
        JournalEntity saved = journalEntityRepository.save(journalEntity);
        return saved;
    }

    public List<JournalEntity> getAllJournals() {
        return journalEntityRepository.findAll();
    }

    public Optional<JournalEntity> getJournalById(ObjectId journalObjectId){
        return journalEntityRepository.findById(journalObjectId);
    }

    public Optional<JournalEntity> updateJournalEntity(ObjectId id,JournalEntity journalEntity){
       Optional<JournalEntity> oldEntity = journalEntityRepository.findById(id);
       if(oldEntity.isPresent()){
           oldEntity.get().setContent((journalEntity.getContent()!=null && !journalEntity.getContent().isEmpty())
                   ?  journalEntity.getContent() : oldEntity.get().getContent());
           oldEntity.get().setTitle((journalEntity.getTitle()!=null && !journalEntity.getTitle().isEmpty())
                   ?  journalEntity.getTitle() : oldEntity.get().getTitle());
          JournalEntity journal=journalEntityRepository.save(oldEntity.get());
          return Optional.of(journal);
       }
       return oldEntity;
    }

    public boolean deleteJournal(ObjectId journalId, String userName){
        boolean removed=false;
        try {
            Optional<UserEntity> user = userService.getUserByUserName(userName);
            if(user.isPresent()){
                removed=user.get().getJournalEntities().removeIf(x-> x.getId().equals(journalId));
                userService.saveUserEntity(user.get());
            }
            journalEntityRepository.deleteById(journalId);
            return removed;
        }catch (Exception e){
            System.out.println(e);
           throw new RuntimeException("An error occured while deleting the entry. "+(e.getMessage()));
        }
    }

}
