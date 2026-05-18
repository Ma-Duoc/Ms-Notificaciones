package com.example.notificationservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SMSNotification implements Notification {
    
    private String recipient;
    private String message;
    private String phoneNumber;
    
    @Override
    public boolean send() {
        System.out.println("=== ENVIANDO SMS ===");
        System.out.println("Para: " + recipient);
        System.out.println("Teléfono: " + phoneNumber);
        System.out.println("Mensaje: " + message);
        System.out.println("Estado: SMS enviado exitosamente");
        System.out.println("=======================");
        return true;
    }
    
    @Override
    public NotificationType getType() {
        return NotificationType.SMS;
    }
}
