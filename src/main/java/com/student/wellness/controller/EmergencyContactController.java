package com.student.wellness.controller;

import com.student.wellness.dto.EmergencyContactRequest;
import com.student.wellness.dto.EmergencyContactResponse;
import com.student.wellness.service.EmergencyContactService;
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
@RequestMapping("/emergency/contacts")
@CrossOrigin(origins = "*")
public class EmergencyContactController {

    private final EmergencyContactService emergencyContactService;

    public EmergencyContactController(EmergencyContactService emergencyContactService) {
        this.emergencyContactService = emergencyContactService;
    }

    @GetMapping
    public List<EmergencyContactResponse> getAllEmergencyContacts() {
        return emergencyContactService.getAllEmergencyContacts();
    }

    @GetMapping("/{id}")
    public EmergencyContactResponse getEmergencyContactById(@PathVariable Long id) {
        return emergencyContactService.getEmergencyContactResponseById(id);
    }

    @PostMapping
    public EmergencyContactResponse createEmergencyContact(@Valid @RequestBody EmergencyContactRequest contact) {
        return emergencyContactService.createEmergencyContact(contact);
    }

    @PutMapping("/{id}")
    public EmergencyContactResponse updateEmergencyContact(@PathVariable Long id, @Valid @RequestBody EmergencyContactRequest contact) {
        return emergencyContactService.updateEmergencyContact(id, contact);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmergencyContact(@PathVariable Long id) {
        emergencyContactService.deleteEmergencyContact(id);
        return ResponseEntity.noContent().build();
    }
}

