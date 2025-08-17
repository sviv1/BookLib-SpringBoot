package com.springboot_demo.vivek;

public class NotificationRequestDTO {
     private String message;
    public NotificationRequestDTO() {}
    public NotificationRequestDTO(String message) {
        this.message = message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public String getMessage(){
        return message;
    }
}
