package com.project.journalApp.controller;

import com.project.journalApp.entity.JournalEntity;
import com.project.journalApp.entity.UserEntity;
import com.project.journalApp.services.JournalEntityService;
import com.project.journalApp.services.UserEntityService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class JournalController {

    @Autowired
    private JournalEntityService journalEntityService;

    @Autowired
    private UserEntityService userService;

    @GetMapping
    public ResponseEntity<?> getAllJournalEntriesOfUser(){
        try {
            Authentication authentication  = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            Optional<UserEntity> user = userService.getUserByUserName(username);
            if (user.isPresent()) {
                List<JournalEntity> all = user.get().getJournalEntities();
                if (all != null)
                    return new ResponseEntity<>(all, HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<?> getJournalEntityById(@PathVariable ObjectId id){
        Authentication authentication  = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        List<JournalEntity> journalEntities = userService.getAllJournalByUserName(username);
        if(journalEntities!=null && !journalEntities.isEmpty()){
            List<JournalEntity>  collect =journalEntities.stream().filter(j-> j.getId().equals(id)).toList();
            if(!collect.isEmpty()) {
                JournalEntity journalEntity = collect.get(0);
                return new ResponseEntity<>(journalEntity, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<?> createJournal(@RequestBody JournalEntity journalEntity){
        try{
            Authentication authentication  = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            JournalEntity journal =journalEntityService.saveEntity(journalEntity, username);
            return new ResponseEntity<>(journal, HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/id/{id}")
    public ResponseEntity<?>  updateJournal(
            @PathVariable ObjectId id,
            @RequestBody JournalEntity newEntity){
        Authentication authentication  = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        List<JournalEntity> journalEntities = userService.getAllJournalByUserName(username);
        if(journalEntities!=null && !journalEntities.isEmpty()){
            List<JournalEntity>  collect =journalEntities.stream().filter(j-> j.getId().equals(id)).toList();
            if(!collect.isEmpty()) {
                JournalEntity oldJournal= collect.get(0);;
                if(oldJournal!=null){
                    oldJournal.setTitle((newEntity.getTitle()!=null && !newEntity.getTitle().equals(""))  ? newEntity.getTitle() : oldJournal.getContent());
                    oldJournal.setContent((newEntity.getContent()!=null && !newEntity.getContent().equals(""))  ? newEntity.getContent() : oldJournal.getContent());
                    return new ResponseEntity<>(journalEntityService.saveEntity(oldJournal), HttpStatus.OK);
                }
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<?>  deleteJournal(@PathVariable ObjectId id){
        try {
            Authentication authentication  = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            boolean result=journalEntityService.deleteJournal(id, username);
            if(result){
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }else{
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}
