package com.student.wellness.service;

import com.student.wellness.dto.NutritionLogRequest;
import com.student.wellness.dto.NutritionLogResponse;
import com.student.wellness.exception.NotFoundException;
import com.student.wellness.model.NutritionLog;
import com.student.wellness.model.User;
import com.student.wellness.repository.NutritionLogRepository;
import com.student.wellness.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class NutritionLogService {

    private final NutritionLogRepository nutritionLogRepository;
    private final UserRepository userRepository;

    public NutritionLogService(NutritionLogRepository nutritionLogRepository, UserRepository userRepository) {
        this.nutritionLogRepository = nutritionLogRepository;
        this.userRepository = userRepository;
    }

    public List<NutritionLogResponse> getAllNutritionLogs() {
        return nutritionLogRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public NutritionLogResponse getNutritionLogById(Long id) {
        NutritionLog log = nutritionLogRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Nutrition log not found with id: " + id));
        return toResponse(log);
    }

    public NutritionLogResponse createNutritionLog(NutritionLogRequest req) {
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + req.getUserId()));

        NutritionLog log = new NutritionLog();
        log.setMeal(req.getMeal());
        log.setCalories(req.getCalories());
        log.setDate(req.getDate());
        log.setUser(user);

        return toResponse(nutritionLogRepository.save(log));
    }

    public NutritionLogResponse updateNutritionLog(Long id, NutritionLogRequest req) {
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + req.getUserId()));

        NutritionLog saved = nutritionLogRepository.findById(id)
                .map(existing -> {
                    existing.setMeal(req.getMeal());
                    existing.setCalories(req.getCalories());
                    existing.setDate(req.getDate());
                    existing.setUser(user);
                    return nutritionLogRepository.save(existing);
                })
                .orElseThrow(() -> new NotFoundException("Nutrition log not found with id: " + id));

        return toResponse(saved);
    }

    public void deleteNutritionLog(Long id) {
        if (!nutritionLogRepository.existsById(id)) {
            throw new NotFoundException("Nutrition log not found with id: " + id);
        }
        nutritionLogRepository.deleteById(id);
    }

    private NutritionLogResponse toResponse(NutritionLog log) {
        Long userId = log.getUser() == null ? null : log.getUser().getId();
        return new NutritionLogResponse(log.getId(), log.getMeal(), log.getCalories(), log.getDate(), userId);
    }
}

