package com.student.wellness.service;

import com.student.wellness.dto.NotificationRequest;
import com.student.wellness.dto.NotificationResponse;
import com.student.wellness.exception.NotFoundException;
import com.student.wellness.model.Notification;
import com.student.wellness.repository.NotificationRepository;
import com.student.wellness.model.User;
import com.student.wellness.repository.UserRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public NotificationService(NotificationRepository notificationRepository, UserRepository userRepository) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    public List<NotificationResponse> getAllNotifications() {
        return notificationRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public NotificationResponse getNotificationById(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Notification not found with id: " + id));
        return toResponse(notification);
    }

    public NotificationResponse createNotification(NotificationRequest req) {
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + req.getUserId()));

        Notification notification = new Notification();
        notification.setMessage(req.getMessage());
        notification.setUser(user);

        return toResponse(notificationRepository.save(notification));
    }

    public NotificationResponse updateNotification(Long id, NotificationRequest req) {
        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + req.getUserId()));

        Notification saved = notificationRepository.findById(id)
                .map(existing -> {
                    existing.setMessage(req.getMessage());
                    existing.setUser(user);
                    return notificationRepository.save(existing);
                })
                .orElseThrow(() -> new NotFoundException("Notification not found with id: " + id));
        return toResponse(saved);
    }

    public void deleteNotification(Long id) {
        if (!notificationRepository.existsById(id)) {
            throw new NotFoundException("Notification not found with id: " + id);
        }
        notificationRepository.deleteById(id);
    }

    public NotificationResponse markRead(Long id) {
        Notification saved = notificationRepository.findById(id)
                .map(existing -> {
                    existing.setIsRead(true);
                    return notificationRepository.save(existing);
                })
                .orElseThrow(() -> new NotFoundException("Notification not found with id: " + id));
        return toResponse(saved);
    }

    private NotificationResponse toResponse(Notification notification) {
        Long userId = notification.getUser() == null ? null : notification.getUser().getId();
        return new NotificationResponse(
                notification.getId(),
                notification.getMessage(),
                notification.getIsRead(),
                notification.getCreatedAt(),
                userId
        );
    }
}

