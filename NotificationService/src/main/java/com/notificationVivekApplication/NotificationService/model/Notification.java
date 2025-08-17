package com.notificationVivekApplication.NotificationService.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Notification {
      @Id         // marks the field as primary id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private long id;
      private String message;
      private LocalDateTime dateTime;

      public Notification() {};   // default constructor needed by jpa (explicitly if parametrised is there otherwise jpa will take by default) and hibernate to do something from db
      public Notification(String message){
          this.message = message;
          this.dateTime = LocalDateTime.now();
      }

    public long getId() {
        return this.id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}
