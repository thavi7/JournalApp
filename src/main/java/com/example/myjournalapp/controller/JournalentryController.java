package com.example.myjournalapp.controller;

import com.example.myjournalapp.entity.JournalEntry;
import com.example.myjournalapp.entity.User;
import com.example.myjournalapp.services.JournalEntryService;
import com.example.myjournalapp.services.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class JournalentryController {

    @Autowired
    private JournalEntryService journalEntryService;
    @Autowired
    private UserService userService;


    @GetMapping("{username}")
    public ResponseEntity<?> getAllJournalEntriesOfUser(@PathVariable String username){
        User user = userService.findUserName(username);
        List<JournalEntry> entry = user.getJournalEntries();
        if(entry!=null && !entry.isEmpty()){
            return new ResponseEntity<>(entry, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("id/{myid}")
    public ResponseEntity<?> getById(@PathVariable ObjectId myid){
        Optional<JournalEntry> entry = journalEntryService.findById(myid);
        if(entry.isPresent()){
            return new ResponseEntity<>(entry.get(), HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("{username}")
    public ResponseEntity<?> createEntry(@RequestBody JournalEntry myentry,@PathVariable String username){
        try{
            journalEntryService.saveEntry(myentry,username);
            return new ResponseEntity<>(myentry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("id/{username}/{myid}")
    public ResponseEntity<?> deleteById(@PathVariable ObjectId myid,@PathVariable String username){
         journalEntryService.deleteById(myid,username);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("id/{username}/{myid}")
    public ResponseEntity<?> updateEntryById(@PathVariable String username,@PathVariable ObjectId myid,@RequestBody JournalEntry newEntry){

        JournalEntry old = journalEntryService.findById(myid).orElse(null);
        if(old !=null)
        {
            old.setTitle(newEntry.getTitle()!=null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
            old.setContent(newEntry.getContent()!=null && !newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent());
            journalEntryService.saveEntry(old);
            return new ResponseEntity<>(old, HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
}
