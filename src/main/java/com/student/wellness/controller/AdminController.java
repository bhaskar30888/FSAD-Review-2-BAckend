package com.student.wellness.controller;

import com.student.wellness.dto.AdminAnalyticsSummary;
import com.student.wellness.dto.UserResponse;
import com.student.wellness.repository.GoalRepository;
import com.student.wellness.repository.JournalRepository;
import com.student.wellness.repository.ProgramRepository;
import com.student.wellness.repository.ResourceRepository;
import com.student.wellness.repository.UserRepository;
import com.student.wellness.service.UserService;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final UserRepository userRepository;
    private final ResourceRepository resourceRepository;
    private final ProgramRepository programRepository;
    private final GoalRepository goalRepository;
    private final JournalRepository journalRepository;
    private final UserService userService;

    public AdminController(
            UserRepository userRepository,
            ResourceRepository resourceRepository,
            ProgramRepository programRepository,
            GoalRepository goalRepository,
            JournalRepository journalRepository,
            UserService userService
    ) {
        this.userRepository = userRepository;
        this.resourceRepository = resourceRepository;
        this.programRepository = programRepository;
        this.goalRepository = goalRepository;
        this.journalRepository = journalRepository;
        this.userService = userService;
    }

    @GetMapping("/analytics/summary")
    public AdminAnalyticsSummary analyticsSummary() {
        return new AdminAnalyticsSummary(
                userRepository.count(),
                resourceRepository.count(),
                programRepository.count(),
                goalRepository.countByStatus("active"),
                journalRepository.count()
        );
    }

    @GetMapping("/reports")
    public List<UserResponse> reports() {
        return userService.getLast5Users();
    }
}

