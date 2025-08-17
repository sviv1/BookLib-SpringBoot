package com.notificationVivekApplication.NotificationService.controller;

import com.notificationVivekApplication.NotificationService.model.Notification;
import com.notificationVivekApplication.NotificationService.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

     @Autowired
     private final NotificationService notificationService;

     public NotificationController(NotificationService notificationService, NotificationService notificationService1) {
         this.notificationService = notificationService1;
     }
     @PostMapping
     public ResponseEntity<Notification> createNotification(@RequestBody Notification notification) {
         Notification savedNotification = notificationService.createNotification(notification);
         return ResponseEntity.ok().body(savedNotification);
     }

     @GetMapping
     public ResponseEntity<List<Notification>> getAllNotifications() {
         List<Notification> allNotifications = notificationService.getAllNotifications();
         return ResponseEntity.ok().body(allNotifications);
     }
}
