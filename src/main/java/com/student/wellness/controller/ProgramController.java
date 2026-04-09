package com.student.wellness.controller;

import com.student.wellness.dto.ProgramRequest;
import com.student.wellness.dto.ProgramResponse;
import com.student.wellness.service.ProgramService;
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
@RequestMapping("/programs")
@CrossOrigin(origins = "*")
public class ProgramController {

    private final ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }

    @GetMapping
    public List<ProgramResponse> getAllPrograms() {
        return programService.getAllPrograms();
    }

    @GetMapping("/{id}")
    public ProgramResponse getProgramById(@PathVariable Long id) {
        return programService.getProgramResponseById(id);
    }

    @PostMapping
    public ProgramResponse createProgram(@Valid @RequestBody ProgramRequest program) {
        return programService.createProgram(program);
    }

    @PutMapping("/{id}")
    public ProgramResponse updateProgram(@PathVariable Long id, @Valid @RequestBody ProgramRequest program) {
        return programService.updateProgram(id, program);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgram(@PathVariable Long id) {
        programService.deleteProgram(id);
        return ResponseEntity.noContent().build();
    }
}
