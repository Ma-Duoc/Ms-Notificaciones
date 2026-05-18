package com.example.notificationservice.service;

import com.example.notificationservice.factory.NotificationFactory;
import com.example.notificationservice.model.Notification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {
    
    private final NotificationFactory notificationFactory;
    
    /**
     * Envía una notificación del tipo especificado
     * @param type tipo de notificación (EMAIL o SMS)
     * @param recipient destinatario
     * @param message mensaje a enviar
     * @return true si el envío fue exitoso
     */
    public boolean sendNotification(String type, String recipient, String message) {
        try {
            log.info("Enviando notificación tipo: {} para: {}", type, recipient);
            
            Notification notification = notificationFactory.createNotification(type, recipient, message);
            boolean result = notification.send();
            
            if (result) {
                log.info("Notificación enviada exitosamente. Tipo: {}, Destinatario: {}", type, recipient);
            } else {
                log.error("Error al enviar notificación. Tipo: {}, Destinatario: {}", type, recipient);
            }
            
            return result;
        } catch (IllegalArgumentException e) {
            log.error("Parámetros inválidos al enviar notificación: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al enviar notificación: {}", e.getMessage(), e);
            throw new RuntimeException("Error al enviar notificación", e);
        }
    }
    
    /**
     * Envía una notificación por correo electrónico
     * @param recipient correo electrónico del destinatario
     * @param subject asunto del correo
     * @param message cuerpo del mensaje
     * @return true si el envío fue exitoso
     */
    public boolean sendEmailNotification(String recipient, String subject, String message) {
        try {
            log.info("Enviando correo electrónico a: {}", recipient);
            
            Notification notification = notificationFactory.createNotification("EMAIL");
            if (notification instanceof com.example.notificationservice.model.EmailNotification) {
                com.example.notificationservice.model.EmailNotification emailNotification = 
                    (com.example.notificationservice.model.EmailNotification) notification;
                emailNotification.setRecipient(recipient);
                emailNotification.setSubject(subject);
                emailNotification.setMessage(message);
            }
            
            return notification.send();
        } catch (Exception e) {
            log.error("Error al enviar correo electrónico: {}", e.getMessage(), e);
            throw new RuntimeException("Error al enviar correo electrónico", e);
        }
    }
    
    /**
     * Envía una notificación por SMS
     * @param phoneNumber número de teléfono del destinatario
     * @param recipient nombre del destinatario
     * @param message mensaje SMS
     * @return true si el envío fue exitoso
     */
    public boolean sendSMSNotification(String phoneNumber, String recipient, String message) {
        try {
            log.info("Enviando SMS al teléfono: {} para: {}", phoneNumber, recipient);
            
            Notification notification = notificationFactory.createNotification("SMS");
            if (notification instanceof com.example.notificationservice.model.SMSNotification) {
                com.example.notificationservice.model.SMSNotification smsNotification = 
                    (com.example.notificationservice.model.SMSNotification) notification;
                smsNotification.setPhoneNumber(phoneNumber);
                smsNotification.setRecipient(recipient);
                smsNotification.setMessage(message);
            }
            
            return notification.send();
        } catch (Exception e) {
            log.error("Error al enviar SMS: {}", e.getMessage(), e);
            throw new RuntimeException("Error al enviar SMS", e);
        }
    }
}
