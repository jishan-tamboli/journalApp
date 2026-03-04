package com.stayfit.journalApp.controller;

import com.stayfit.journalApp.entity.JournalEntry;
import com.stayfit.journalApp.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {
    @Autowired
    private JournalEntryService journalEntryService ;

    @GetMapping("/getAllData")
    public List<JournalEntry> getAll(){
        return journalEntryService.getAll();
    }

    @PostMapping("/add")
    public JournalEntry createEntry(@RequestBody JournalEntry myEntry){
        myEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(myEntry);
        return myEntry;
    }
    @PostMapping("/addAll")
    public List<JournalEntry> createMultipleEntries(@RequestBody List<JournalEntry> entries){
        for (JournalEntry entry : entries){
            entry.setDate(LocalDateTime.now());
            journalEntryService.saveEntry(entry);
        }
        return entries;
    }
@GetMapping("/findbyid/{myId}")
    public JournalEntry getJournalEntryById(@PathVariable ObjectId myId){
       return journalEntryService.findbyId(myId).orElse(null);
}

@DeleteMapping("/deleteById/{myId}")
    public boolean deleteJournalEntryById(@PathVariable ObjectId myId){
        journalEntryService.deleteById(myId);
        return true;
    }


}
