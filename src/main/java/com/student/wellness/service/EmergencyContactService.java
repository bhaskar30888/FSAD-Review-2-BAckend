package com.student.wellness.service;

import com.student.wellness.dto.EmergencyContactRequest;
import com.student.wellness.dto.EmergencyContactResponse;
import com.student.wellness.exception.NotFoundException;
import com.student.wellness.model.EmergencyContact;
import com.student.wellness.repository.EmergencyContactRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class EmergencyContactService {

    private final EmergencyContactRepository emergencyContactRepository;

    public EmergencyContactService(EmergencyContactRepository emergencyContactRepository) {
        this.emergencyContactRepository = emergencyContactRepository;
    }

    public List<EmergencyContactResponse> getAllEmergencyContacts() {
        return emergencyContactRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public Optional<EmergencyContact> getEmergencyContactById(Long id) {
        return emergencyContactRepository.findById(id);
    }

    public EmergencyContactResponse getEmergencyContactResponseById(Long id) {
        EmergencyContact contact = emergencyContactRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Emergency contact not found with id: " + id));
        return toResponse(contact);
    }

    public EmergencyContactResponse createEmergencyContact(EmergencyContactRequest req) {
        EmergencyContact contact = new EmergencyContact();
        contact.setName(req.getName());
        contact.setPhone(req.getPhone());
        contact.setRelation(req.getRelation());
        return toResponse(emergencyContactRepository.save(contact));
    }

    public void deleteEmergencyContact(Long id) {
        if (!emergencyContactRepository.existsById(id)) {
            throw new NotFoundException("Emergency contact not found with id: " + id);
        }
        emergencyContactRepository.deleteById(id);
    }

    public EmergencyContactResponse updateEmergencyContact(Long id, EmergencyContactRequest req) {
        EmergencyContact saved = emergencyContactRepository.findById(id)
                .map(existing -> {
                    existing.setName(req.getName());
                    existing.setPhone(req.getPhone());
                    existing.setRelation(req.getRelation());
                    return emergencyContactRepository.save(existing);
                })
                .orElseThrow(() -> new NotFoundException("Emergency contact not found with id: " + id));
        return toResponse(saved);
    }

    private EmergencyContactResponse toResponse(EmergencyContact contact) {
        return new EmergencyContactResponse(contact.getId(), contact.getName(), contact.getPhone(), contact.getRelation());
    }
}

