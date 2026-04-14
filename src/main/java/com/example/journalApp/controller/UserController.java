package com.example.journalApp.controller;

import com.example.journalApp.entity.JournalEntry;
import com.example.journalApp.entity.UserEntry;
import com.example.journalApp.service.JournalEntryService;
import com.example.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<UserEntry>> getUsers() {
        List<UserEntry> entries = userService.getAll();
        if(entries != null && !entries.isEmpty()) {
            return new ResponseEntity<>(entries, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody UserEntry user) {
        try {
            userService.saveUser(user);
            return new ResponseEntity<>(user, HttpStatus.CREATED);
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }


    }

    @GetMapping("/name/{username}")
    public ResponseEntity<?> getByName(@PathVariable String username) {

        UserEntry entry = userService.getByUserName(username);
        if(entry != null) {
            return new ResponseEntity<>(entry, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/name/{username}")
    public ResponseEntity<?> updateUser(@PathVariable String username, @RequestBody UserEntry userEntry) {
        UserEntry user = userService.getByUserName(username);
        if(user != null) {
            user.setUserName(userEntry.getUserName() != null && !userEntry.getUserName().equals("") ? userEntry.getUserName() : user.getUserName());
            user.setPassword(userEntry.getPassword() != null && !userEntry.getPassword().equals("") ? userEntry.getPassword() : user.getPassword());
            userService.saveUser(user);
            return new ResponseEntity<>(user, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }


}
