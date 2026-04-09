package com.student.wellness.service;

import com.student.wellness.dto.JournalRequest;
import com.student.wellness.dto.JournalResponse;
import com.student.wellness.exception.NotFoundException;
import com.student.wellness.model.Journal;
import com.student.wellness.model.User;
import com.student.wellness.repository.JournalRepository;
import com.student.wellness.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class JournalService {

    private final JournalRepository journalRepository;
    private final UserRepository userRepository;

    public JournalService(JournalRepository journalRepository, UserRepository userRepository) {
        this.journalRepository = journalRepository;
        this.userRepository = userRepository;
    }

    public List<JournalResponse> getAllJournals() {
        return journalRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public JournalResponse getJournalById(Long id) {
        Journal journal = journalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Journal not found with id: " + id));
        return toResponse(journal);
    }

    public JournalResponse createJournal(JournalRequest req) {
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + req.getUserId()));

        Journal journal = new Journal();
        journal.setContent(req.getContent());
        journal.setMood(req.getMood());
        journal.setDate(req.getDate());
        journal.setUser(user);

        return toResponse(journalRepository.save(journal));
    }

    public JournalResponse updateJournal(Long id, JournalRequest req) {
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + req.getUserId()));

        Journal saved = journalRepository.findById(id)
                .map(existing -> {
                    existing.setContent(req.getContent());
                    existing.setMood(req.getMood());
                    existing.setDate(req.getDate());
                    existing.setUser(user);
                    return journalRepository.save(existing);
                })
                .orElseThrow(() -> new NotFoundException("Journal not found with id: " + id));

        return toResponse(saved);
    }

    public void deleteJournal(Long id) {
        if (!journalRepository.existsById(id)) {
            throw new NotFoundException("Journal not found with id: " + id);
        }
        journalRepository.deleteById(id);
    }

    private JournalResponse toResponse(Journal journal) {
        Long userId = journal.getUser() == null ? null : journal.getUser().getId();
        return new JournalResponse(
                journal.getId(),
                journal.getContent(),
                journal.getMood(),
                journal.getDate(),
                journal.getCreatedAt(),
                userId
        );
    }
}

