package com.example.myjournalapp.controller;

import com.example.myjournalapp.entity.User;
import com.example.myjournalapp.services.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> getAlluser(){
        return userService.getUser();
    }

    @PostMapping
    public ResponseEntity<?> CreateUser(@RequestBody User user){
    userService.saveUser(user);
        return new ResponseEntity<>(user,HttpStatus.CREATED);
    }

    @PutMapping("/{username}")
    public ResponseEntity<?> UpdateUser(@RequestBody User user,@PathVariable String username){
        User userDB = userService.findUserName(username);
        if(userDB!=null){
            userDB.setUserName(user.getUserName());
            userDB.setPassWord(user.getPassWord());
            userService.saveUser(userDB);
            return new ResponseEntity<>(userDB,HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
