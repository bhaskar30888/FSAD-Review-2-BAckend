package com.student.wellness.controller;

import com.student.wellness.dto.NutritionLogRequest;
import com.student.wellness.dto.NutritionLogResponse;
import com.student.wellness.service.NutritionLogService;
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
@RequestMapping("/nutrition/logs")
@CrossOrigin(origins = "*")
public class NutritionLogController {

    private final NutritionLogService nutritionLogService;

    public NutritionLogController(NutritionLogService nutritionLogService) {
        this.nutritionLogService = nutritionLogService;
    }

    @GetMapping
    public List<NutritionLogResponse> getAllNutritionLogs() {
        return nutritionLogService.getAllNutritionLogs();
    }

    @GetMapping("/{id}")
    public NutritionLogResponse getNutritionLogById(@PathVariable Long id) {
        return nutritionLogService.getNutritionLogById(id);
    }

    @PostMapping
    public NutritionLogResponse createNutritionLog(@Valid @RequestBody NutritionLogRequest log) {
        return nutritionLogService.createNutritionLog(log);
    }

    @PutMapping("/{id}")
    public NutritionLogResponse updateNutritionLog(@PathVariable Long id, @Valid @RequestBody NutritionLogRequest log) {
        return nutritionLogService.updateNutritionLog(id, log);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNutritionLog(@PathVariable Long id) {
        nutritionLogService.deleteNutritionLog(id);
        return ResponseEntity.noContent().build();
    }
}

