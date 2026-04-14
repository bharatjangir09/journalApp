package com.example.journalApp.service;

import com.example.journalApp.entity.JournalEntry;
import com.example.journalApp.entity.UserEntry;
import com.example.journalApp.repository.UserRepository;
import org.apache.catalina.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public void saveUser(UserEntry user) {
        userRepository.save(user);
    }

    public List<UserEntry> getAll() {
        return userRepository.findAll();
    }

    public UserEntry getByUserName(@PathVariable String username) {
        return userRepository.findByUserName(username);
    }

    public Optional<UserEntry> getById(ObjectId myId) {
        return Optional.ofNullable(userRepository.findById(myId).orElse(null));
    }
    
    public boolean deleteByUserName(@PathVariable String username) {
        try {
            userRepository.deleteByUserName(username);
            return true;
        }
        catch (Exception e) {
            return false;
        }

    }
}

