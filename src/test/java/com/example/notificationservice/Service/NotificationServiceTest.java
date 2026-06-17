package com.example.notificationservice.Service;

import com.example.notificationservice.factory.NotificationFactory;
import com.example.notificationservice.model.EmailNotification;
import com.example.notificationservice.model.Notification;
import com.example.notificationservice.model.SMSNotification;
import com.example.notificationservice.service.NotificationService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

        @Mock
        private NotificationFactory notificationFactory;

        @Mock
        private Notification notification;

        @InjectMocks
        private NotificationService notificationService;

        @Test
        void sendNotification_DebeRetornarTrueCuandoSeEnviaCorrectamente() {

                when(notificationFactory.createNotification(
                                "EMAIL",
                                "test@test.com",
                                "Hola"))
                                .thenReturn(notification);

                when(notification.send()).thenReturn(true);

                boolean resultado = notificationService.sendNotification(
                                "EMAIL",
                                "test@test.com",
                                "Hola");

                assertTrue(resultado);

                verify(notificationFactory, times(1))
                                .createNotification("EMAIL", "test@test.com", "Hola");

                verify(notification, times(1)).send();
        }

        @Test
        void sendNotification_DebeRetornarFalseCuandoFallaElEnvio() {

                when(notificationFactory.createNotification(
                                "EMAIL",
                                "test@test.com",
                                "Hola"))
                                .thenReturn(notification);

                when(notification.send()).thenReturn(false);

                boolean resultado = notificationService.sendNotification(
                                "EMAIL",
                                "test@test.com",
                                "Hola");

                assertFalse(resultado);

                verify(notification, times(1)).send();
        }

        @Test
        void sendNotification_DebeLanzarIllegalArgumentExceptionCuandoFactoryFalla() {

                when(notificationFactory.createNotification(
                                anyString(),
                                anyString(),
                                anyString()))
                                .thenThrow(new IllegalArgumentException("Tipo inválido"));

                IllegalArgumentException exception = assertThrows(
                                IllegalArgumentException.class,
                                () -> notificationService.sendNotification(
                                                "INVALIDO",
                                                "destino",
                                                "mensaje"));

                assertEquals("Tipo inválido", exception.getMessage());
        }

        @Test
        void sendNotification_DebeLanzarRuntimeExceptionCuandoOcurreErrorInesperado() {

                when(notificationFactory.createNotification(
                                anyString(),
                                anyString(),
                                anyString()))
                                .thenThrow(new RuntimeException("Error inesperado"));

                RuntimeException exception = assertThrows(
                                RuntimeException.class,
                                () -> notificationService.sendNotification(
                                                "EMAIL",
                                                "destino",
                                                "mensaje"));

                assertEquals("Error al enviar notificación", exception.getMessage());
        }

        @Test
        void sendEmailNotification_DebeEnviarCorreoCorrectamente() {

                EmailNotification emailNotification = mock(EmailNotification.class);

                when(notificationFactory.createNotification("EMAIL"))
                                .thenReturn(emailNotification);

                when(emailNotification.send()).thenReturn(true);

                boolean resultado = notificationService.sendEmailNotification(
                                "correo@test.com",
                                "Asunto",
                                "Mensaje");

                assertTrue(resultado);

                verify(emailNotification).setRecipient("correo@test.com");
                verify(emailNotification).setSubject("Asunto");
                verify(emailNotification).setMessage("Mensaje");
                verify(emailNotification).send();
        }

        @Test
        void sendEmailNotification_DebeLanzarRuntimeExceptionCuandoFalla() {

                when(notificationFactory.createNotification("EMAIL"))
                                .thenThrow(new RuntimeException("Error"));

                RuntimeException exception = assertThrows(
                                RuntimeException.class,
                                () -> notificationService.sendEmailNotification(
                                                "correo@test.com",
                                                "Asunto",
                                                "Mensaje"));

                assertEquals(
                                "Error al enviar correo electrónico",
                                exception.getMessage());
        }

        @Test
        void sendSMSNotification_DebeEnviarSmsCorrectamente() {

                SMSNotification smsNotification = mock(SMSNotification.class);

                when(notificationFactory.createNotification("SMS"))
                                .thenReturn(smsNotification);

                when(smsNotification.send()).thenReturn(true);

                boolean resultado = notificationService.sendSMSNotification(
                                "+56911111111",
                                "Cristian",
                                "Hola");

                assertTrue(resultado);

                verify(smsNotification).setPhoneNumber("+56911111111");
                verify(smsNotification).setRecipient("Cristian");
                verify(smsNotification).setMessage("Hola");
                verify(smsNotification).send();
        }

        @Test
        void sendSMSNotification_DebeLanzarRuntimeExceptionCuandoFalla() {

                when(notificationFactory.createNotification("SMS"))
                                .thenThrow(new RuntimeException("Error"));

                RuntimeException exception = assertThrows(
                                RuntimeException.class,
                                () -> notificationService.sendSMSNotification(
                                                "+56911111111",
                                                "Cristian",
                                                "Hola"));

                assertEquals(
                                "Error al enviar SMS",
                                exception.getMessage());
        }
}