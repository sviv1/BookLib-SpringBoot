package com.notificationVivekApplication.NotificationService.service;

import com.notificationVivekApplication.NotificationService.model.Notification;
import com.notificationVivekApplication.NotificationService.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {
    @Autowired
    private final NotificationRepository notificationRepository;
    // so if use final then the object needs initialisation so that's why when i used the private final the red line appears when i dont write the constructor for it


    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public Notification createNotification(Notification notification) {
        notification.setDateTime(LocalDateTime.now());
        return notificationRepository.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }
}
