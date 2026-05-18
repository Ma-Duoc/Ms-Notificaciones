package com.example.notificationservice.model;

public interface Notification {
    
    /**
     * Envía la notificación
     * @return true si el envío fue exitoso, false en caso contrario
     */
    boolean send();
    
    /**
     * Obtiene el mensaje de la notificación
     * @return el mensaje de la notificación
     */
    String getMessage();
    
    /**
     * Obtiene el destinatario de la notificación
     * @return el destinatario
     */
    String getRecipient();
    
    /**
     * Obtiene el tipo de notificación
     * @return tipo de notificación (EMAIL, SMS)
     */
    NotificationType getType();
    
    /**
     * Enumeración de tipos de notificación
     */
    enum NotificationType {
        EMAIL,
        SMS
    }
}
