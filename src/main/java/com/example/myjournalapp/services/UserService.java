package com.example.myjournalapp.services;

import com.example.myjournalapp.entity.User;
import com.example.myjournalapp.repository.UserRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserService {
    @Autowired
    private UserRepo userRepo;

    public User saveUser(User user){
        return userRepo.save(user);
    }

    public List<User> getUser(){
        return userRepo.findAll();
    }

    public Optional<User> findUserById(ObjectId id){
        return userRepo.findById(id);
    }

    public User findUserName(String username){
        return userRepo.findByUserName(username);
    }
}
