package com.example.notificationservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailNotification implements Notification {
    
    private String recipient;
    private String message;
    private String subject;
    
    @Override
    public boolean send() {
        System.out.println("=== ENVIANDO CORREO ELECTRÓNICO ===");
        System.out.println("Para: " + recipient);
        System.out.println("Asunto: " + subject);
        System.out.println("Mensaje: " + message);
        System.out.println("Estado: Correo enviado exitosamente");
        System.out.println("=================================");
        return true;
    }
    
    @Override
    public NotificationType getType() {
        return NotificationType.EMAIL;
    }
}
