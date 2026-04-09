package com.student.wellness.config;

import com.student.wellness.model.EmergencyContact;
import com.student.wellness.repository.EmergencyContactRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmergencyContactSeeder {

    @Bean
    public CommandLineRunner seedEmergencyContacts(EmergencyContactRepository emergencyContactRepository) {
        return args -> {
            if (emergencyContactRepository.count() > 0) {
                return;
            }

            List<EmergencyContact> contacts = List.of(
                    new EmergencyContact(null, "Campus Security", "100", "Emergency"),
                    new EmergencyContact(null, "Campus Health Center", "101", "Medical"),
                    new EmergencyContact(null, "Student Counseling", "102", "Mental Health"),
                    new EmergencyContact(null, "Fire Department", "103", "Emergency")
            );

            emergencyContactRepository.saveAll(contacts);
        };
    }
}

