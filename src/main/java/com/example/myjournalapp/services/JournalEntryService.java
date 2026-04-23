package com.example.myjournalapp.services;

import com.example.myjournalapp.entity.JournalEntry;
import com.example.myjournalapp.entity.User;
import com.example.myjournalapp.repository.JournalEntryRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepo journalEntryRepo;
    @Autowired
    private UserService userService;

    @Transactional  //if one data stores in one collection then if another didn't then itll throw error since both db should store data in this med=thod
    public JournalEntry  saveEntry(JournalEntry journalEntry, String username) throws Exception {
       try {
           User user = userService.findUserName(username);
           journalEntry.setDate(LocalDateTime.now());
           JournalEntry saved = journalEntryRepo.save(journalEntry);
           user.getJournalEntries().add(saved);
           userService.saveUser(user);
           return saved;
       } catch (Exception e) {
           System.out.println(e);
           throw new Exception("There is an error occurred");
       }
    }
    public JournalEntry  saveEntry(JournalEntry journalEntry){
        journalEntryRepo.save(journalEntry);
        return journalEntry;
    }

    public Optional<JournalEntry> findById(ObjectId id){
        return journalEntryRepo.findById(id);
    }

    public  void deleteById(ObjectId id, String username){
        User user = userService.findUserName(username);
        user.getJournalEntries().removeIf(x->x.getId().equals(id));
        userService.saveUser(user);
        journalEntryRepo.deleteById(id);
    }
}
