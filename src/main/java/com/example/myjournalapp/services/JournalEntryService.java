package com.example.myjournalapp.services;

import com.example.myjournalapp.entity.JournalEntry;
import com.example.myjournalapp.repository.JournalEntryRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepo journalEntryRepo;

    public JournalEntry  saveEntry(JournalEntry journalEntry){
       return journalEntryRepo.save(journalEntry);
    }

    public List<JournalEntry>getEntry(){
        return journalEntryRepo.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id){
        return journalEntryRepo.findById(id);
    }

    public  void deleteById(ObjectId id){
        journalEntryRepo.deleteById(id);
    }
}
