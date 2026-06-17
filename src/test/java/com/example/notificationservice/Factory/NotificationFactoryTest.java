package com.example.notificationservice.Factory;

import com.example.notificationservice.factory.NotificationFactory;
import com.example.notificationservice.model.EmailNotification;
import com.example.notificationservice.model.Notification;
import com.example.notificationservice.model.SMSNotification;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationFactoryTest {

    private NotificationFactory notificationFactory;

    @BeforeEach
    void setUp() {
        notificationFactory = new NotificationFactory();
    }

    @Test
    void createNotification_DebeCrearEmailNotification() {

        Notification notification = notificationFactory.createNotification("EMAIL");

        assertNotNull(notification);
        assertTrue(notification instanceof EmailNotification);
    }

    @Test
    void createNotification_DebeCrearSMSNotification() {

        Notification notification = notificationFactory.createNotification("SMS");

        assertNotNull(notification);
        assertTrue(notification instanceof SMSNotification);
    }

    @Test
    void createNotification_DebeAceptarMinusculasYEspacios() {

        Notification notification = notificationFactory.createNotification("  email  ");

        assertNotNull(notification);
        assertTrue(notification instanceof EmailNotification);
    }

    @Test
    void createNotification_DebeLanzarExcepcionCuandoTipoEsNull() {

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> notificationFactory.createNotification(null));

        assertEquals(
                "El tipo de notificación no puede ser nulo o vacío",
                exception.getMessage());
    }

    @Test
    void createNotification_DebeLanzarExcepcionCuandoTipoEsVacio() {

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> notificationFactory.createNotification(" "));

        assertEquals(
                "El tipo de notificación no puede ser nulo o vacío",
                exception.getMessage());
    }

    @Test
    void createNotification_DebeLanzarExcepcionCuandoTipoNoExiste() {

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> notificationFactory.createNotification("WHATSAPP"));

        assertTrue(
                exception.getMessage().contains(
                        "Tipo de notificación no soportado"));
    }

    @Test
    void createNotificationConDatos_DebeConfigurarEmailCorrectamente() {

        Notification notification = notificationFactory.createNotification(
                "EMAIL",
                "correo@test.com",
                "Mensaje de prueba");

        assertNotNull(notification);
        assertTrue(notification instanceof EmailNotification);

        EmailNotification email = (EmailNotification) notification;

        assertEquals(
                "correo@test.com",
                email.getRecipient());

        assertEquals(
                "Mensaje de prueba",
                email.getMessage());

        assertEquals(
                "Notificación del Sistema",
                email.getSubject());
    }

    @Test
    void createNotificationConDatos_DebeConfigurarSmsCorrectamente() {

        Notification notification = notificationFactory.createNotification(
                "SMS",
                "+56911111111",
                "Mensaje SMS");

        assertNotNull(notification);
        assertTrue(notification instanceof SMSNotification);

        SMSNotification sms = (SMSNotification) notification;

        assertEquals(
                "+56911111111",
                sms.getRecipient());

        assertEquals(
                "+56911111111",
                sms.getPhoneNumber());

        assertEquals(
                "Mensaje SMS",
                sms.getMessage());
    }
}