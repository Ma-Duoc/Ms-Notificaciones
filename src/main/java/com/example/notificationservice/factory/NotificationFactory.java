package com.example.notificationservice.factory;

import com.example.notificationservice.model.EmailNotification;
import com.example.notificationservice.model.Notification;
import com.example.notificationservice.model.SMSNotification;
import org.springframework.stereotype.Component;

@Component
public class NotificationFactory {
    
    /**
     * Crea una notificación según el tipo especificado
     * @param type tipo de notificación ("EMAIL" o "SMS")
     * @return instancia de Notification correspondiente
     * @throws IllegalArgumentException si el tipo no es válido
     */
    public Notification createNotification(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de notificación no puede ser nulo o vacío");
        }
        
        switch (type.toUpperCase().trim()) {
            case "EMAIL":
                return new EmailNotification();
            case "SMS":
                return new SMSNotification();
            default:
                throw new IllegalArgumentException("Tipo de notificación no soportado: " + type + 
                                                 ". Tipos válidos: EMAIL, SMS");
        }
    }
    
    /**
     * Crea una notificación con datos preconfigurados
     * @param type tipo de notificación
     * @param recipient destinatario
     * @param message mensaje a enviar
     * @return instancia de Notification configurada
     */
    public Notification createNotification(String type, String recipient, String message) {
        Notification notification = createNotification(type);
        
        if (notification instanceof EmailNotification) {
            EmailNotification emailNotification = (EmailNotification) notification;
            emailNotification.setRecipient(recipient);
            emailNotification.setMessage(message);
            emailNotification.setSubject("Notificación del Sistema");
        } else if (notification instanceof SMSNotification) {
            SMSNotification smsNotification = (SMSNotification) notification;
            smsNotification.setRecipient(recipient);
            smsNotification.setMessage(message);
            smsNotification.setPhoneNumber(recipient); // Simplificación: usa recipient como teléfono
        }
        
        return notification;
    }
}
