package com.student.wellness.service;

import com.student.wellness.dto.GoalRequest;
import com.student.wellness.dto.GoalResponse;
import com.student.wellness.exception.NotFoundException;
import com.student.wellness.model.Goal;
import com.student.wellness.model.User;
import com.student.wellness.repository.GoalRepository;
import com.student.wellness.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class GoalService {

    private final GoalRepository goalRepository;
    private final UserRepository userRepository;

    public GoalService(GoalRepository goalRepository, UserRepository userRepository) {
        this.goalRepository = goalRepository;
        this.userRepository = userRepository;
    }

    public List<GoalResponse> getAllGoals() {
        return goalRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public GoalResponse getGoalById(Long id) {
        Goal goal = goalRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Goal not found with id: " + id));
        return toResponse(goal);
    }

    public GoalResponse createGoal(GoalRequest req) {
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + req.getUserId()));

        Goal goal = new Goal();
        goal.setTitle(req.getTitle());
        goal.setTargetDate(req.getTargetDate());
        goal.setStatus(req.getStatus());
        goal.setProgress(req.getProgress());
        goal.setUser(user);

        return toResponse(goalRepository.save(goal));
    }

    public GoalResponse updateGoal(Long id, GoalRequest req) {
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + req.getUserId()));

        Goal saved = goalRepository.findById(id)
                .map(existing -> {
                    existing.setTitle(req.getTitle());
                    existing.setTargetDate(req.getTargetDate());
                    existing.setStatus(req.getStatus());
                    existing.setProgress(req.getProgress());
                    existing.setUser(user);
                    return goalRepository.save(existing);
                })
                .orElseThrow(() -> new NotFoundException("Goal not found with id: " + id));

        return toResponse(saved);
    }

    public void deleteGoal(Long id) {
        if (!goalRepository.existsById(id)) {
            throw new NotFoundException("Goal not found with id: " + id);
        }
        goalRepository.deleteById(id);
    }

    private GoalResponse toResponse(Goal goal) {
        Long userId = goal.getUser() == null ? null : goal.getUser().getId();
        return new GoalResponse(
                goal.getId(),
                goal.getTitle(),
                goal.getTargetDate(),
                goal.getStatus(),
                goal.getProgress(),
                userId
        );
    }
}

