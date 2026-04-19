package com.example.myjournalapp.controller;

import com.example.myjournalapp.entity.JournalEntry;
import com.example.myjournalapp.services.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalentryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public List<JournalEntry> getAll(){
    return journalEntryService.getEntry();
    }

    @GetMapping("id/{myid}")
    public JournalEntry getById(@PathVariable ObjectId myid){
        return journalEntryService.findById(myid).orElse(null);
    }

    @PostMapping
    public JournalEntry createEntry(@RequestBody JournalEntry myentry){
        myentry.setDate(LocalDateTime.now());
        return journalEntryService.saveEntry(myentry);
    }

    @DeleteMapping("id/{myid}")
    public boolean deleteById(@PathVariable ObjectId myid){
         journalEntryService.deleteById(myid);
        return true;
    }

    @PutMapping("id/{myid}")
    public JournalEntry updateEntryById(@PathVariable ObjectId myid,@RequestBody JournalEntry newEntry){
        JournalEntry old = journalEntryService.findById(myid).orElse(null);
        if(old !=null)
        {
            old.setTitle(newEntry.getTitle()!=null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
            old.setContent(newEntry.getContent()!=null && !newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent());
        }

        return journalEntryService.saveEntry(old);
    }
}
