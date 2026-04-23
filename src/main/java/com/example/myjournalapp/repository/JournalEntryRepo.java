package com.example.myjournalapp.repository;

import com.example.myjournalapp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public interface JournalEntryRepo extends MongoRepository<JournalEntry, ObjectId> {

}
