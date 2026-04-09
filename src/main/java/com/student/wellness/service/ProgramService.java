package com.student.wellness.service;

import com.student.wellness.dto.ProgramRequest;
import com.student.wellness.dto.ProgramResponse;
import com.student.wellness.exception.NotFoundException;
import com.student.wellness.model.Program;
import com.student.wellness.repository.ProgramRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ProgramService {

    private final ProgramRepository programRepository;

    public ProgramService(ProgramRepository programRepository) {
        this.programRepository = programRepository;
    }

    public List<ProgramResponse> getAllPrograms() {
        return programRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public Optional<Program> getProgramById(Long id) {
        return programRepository.findById(id);
    }

    public ProgramResponse getProgramResponseById(Long id) {
        Program program = programRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Program not found with id: " + id));
        return toResponse(program);
    }

    public ProgramResponse createProgram(ProgramRequest req) {
        Program program = new Program();
        program.setName(req.getName());
        program.setDescription(req.getDescription());
        program.setSchedule(req.getSchedule());
        return toResponse(programRepository.save(program));
    }

    public void deleteProgram(Long id) {
        if (!programRepository.existsById(id)) {
            throw new NotFoundException("Program not found with id: " + id);
        }
        programRepository.deleteById(id);
    }

    public ProgramResponse updateProgram(Long id, ProgramRequest req) {
        Program saved = programRepository.findById(id)
                .map(existingProgram -> {
                    existingProgram.setName(req.getName());
                    existingProgram.setDescription(req.getDescription());
                    existingProgram.setSchedule(req.getSchedule());
                    return programRepository.save(existingProgram);
                })
                .orElseThrow(() -> new NotFoundException("Program not found with id: " + id));
        return toResponse(saved);
    }

    private ProgramResponse toResponse(Program program) {
        return new ProgramResponse(program.getId(), program.getName(), program.getDescription(), program.getSchedule());
    }
}
