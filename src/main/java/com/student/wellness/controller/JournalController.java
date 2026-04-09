package com.student.wellness.controller;

import com.student.wellness.dto.JournalRequest;
import com.student.wellness.dto.JournalResponse;
import com.student.wellness.service.JournalService;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/journal")
@CrossOrigin(origins = "*")
public class JournalController {

    private final JournalService journalService;

    public JournalController(JournalService journalService) {
        this.journalService = journalService;
    }

    @GetMapping
    public List<JournalResponse> getAllJournals() {
        return journalService.getAllJournals();
    }

    @GetMapping("/{id}")
    public JournalResponse getJournalById(@PathVariable Long id) {
        return journalService.getJournalById(id);
    }

    @PostMapping
    public JournalResponse createJournal(@Valid @RequestBody JournalRequest journal) {
        return journalService.createJournal(journal);
    }

    @PutMapping("/{id}")
    public JournalResponse updateJournal(@PathVariable Long id, @Valid @RequestBody JournalRequest journal) {
        return journalService.updateJournal(id, journal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJournal(@PathVariable Long id) {
        journalService.deleteJournal(id);
        return ResponseEntity.noContent().build();
    }
}

