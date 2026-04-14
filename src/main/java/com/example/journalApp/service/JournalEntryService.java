package com.example.journalApp.service;

import com.example.journalApp.entity.JournalEntry;
import com.example.journalApp.entity.UserEntry;
import com.example.journalApp.repository.JournalEntryRepository;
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
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    @Transactional
    public void saveEntry(JournalEntry journalEntry, String username) {
        try {
            UserEntry user = userService.getByUserName(username);
            journalEntry.setDate_time(LocalDateTime.now());
            JournalEntry entry = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(entry);
            userService.saveUser(user);
        }
        catch (Exception e) {
            System.out.println(e);
        }

    }

    public void saveEntry(JournalEntry journalEntry) {
        journalEntry.setDate_time(LocalDateTime.now());
        JournalEntry entry = journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAll() {
        return journalEntryRepository.findAll();
    }

    public List<JournalEntry> getAll(String username) {
        UserEntry user = userService.getByUserName(username);
        return user.getJournalEntries();
    }

    public Optional<JournalEntry> getById(ObjectId myId) {
        return Optional.ofNullable(journalEntryRepository.findById(myId).orElse(null));
    }
    
    public boolean deleteById(ObjectId myId, String username) {
        try {
            UserEntry user = userService.getByUserName(username);
            journalEntryRepository.deleteById(myId);
            user.getJournalEntries().removeIf(x -> x.getId().equals(myId));
            userService.saveUser(user);
            return true;
        }
        catch (Exception e) {
            return false;
        }

    }
}

