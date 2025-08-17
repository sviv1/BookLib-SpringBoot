package com.notificationVivekApplication.NotificationService.repository;

import com.notificationVivekApplication.NotificationService.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
// Repository: it’s a smart auto-query generator + DB bridge


@Repository
public interface NotificationRepository extends JpaRepository<Notification,Integer> {

}
