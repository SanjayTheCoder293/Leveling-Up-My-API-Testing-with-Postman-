package com.example.demo;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/journal") // All URLs now start with /journal
public class JournalEntryController {
	
    // Our "In-Memory Database"
    private static Map<Integer, JournalEntry> journalEntries = new HashMap<>();

    // Initial data (Static Block)
    static {
        journalEntries.put(1, new JournalEntry(1, "FigureOut", "Podcast Notes"));
        journalEntries.put(2, new JournalEntry(2, "DeepWork", "Summary of Cal Newport"));
    }

    // 1. READ ALL: GET http://localhost:8080/journal
    @GetMapping
    public List<JournalEntry> getAll() {
        return new ArrayList<>(journalEntries.values());
    }

    // 2. CREATE: POST http://localhost:8080/journal?id=3&title=New&content=Words
    @PostMapping
    public String createEntry(@RequestParam int id, @RequestParam String title, @RequestParam String content) {
        journalEntries.put(id, new JournalEntry(id, title, content));
        return "Journal saved successfully!";
    }

    // 3. UPDATE: PUT http://localhost:8080/journal/update?id=1&content=UpdatedContent
    @PutMapping("/update")
    public String updateEntry(@RequestParam int id, @RequestParam String content) {
        if (journalEntries.containsKey(id)) {
            journalEntries.get(id).setContent(content);
            return "Journal " + id + " updated!";
        }
        return "Journal not found!";
    }

    // 4. DELETE: DELETE http://localhost:8080/journal/delete?id=1
    @DeleteMapping("/delete")
    public String deleteEntry(@RequestParam int id) {
        journalEntries.remove(id);
        return "Journal " + id + " deleted!";
    }
}



