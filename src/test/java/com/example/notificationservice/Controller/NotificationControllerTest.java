package com.example.notificationservice.Controller;

import com.example.notificationservice.controller.NotificationController;
import com.example.notificationservice.service.NotificationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(NotificationController.class)
class NotificationControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @MockBean
        private NotificationService notificationService;

        @Autowired
        private ObjectMapper objectMapper;

        @Test
        void enviarNotificacion_DebeRetornar200CuandoSeEnviaCorrectamente() throws Exception {

                NotificationController.NotificationRequest request = new NotificationController.NotificationRequest();

                request.setTipo("EMAIL");
                request.setDestino("test@test.com");
                request.setMensaje("Mensaje de prueba");

                when(notificationService.sendNotification(
                                anyString(),
                                anyString(),
                                anyString()))
                                .thenReturn(true);

                mockMvc.perform(post("/api/notificaciones/enviar")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.exito").value(true))
                                .andExpect(jsonPath("$.tipo").value("EMAIL"))
                                .andExpect(jsonPath("$.destino").value("test@test.com"));
        }

        @Test
        void enviarNotificacion_DebeRetornar400CuandoParametrosSonInvalidos() throws Exception {

                NotificationController.NotificationRequest request = new NotificationController.NotificationRequest();

                request.setTipo("EMAIL");
                request.setDestino("test@test.com");
                request.setMensaje("Mensaje");

                when(notificationService.sendNotification(
                                anyString(),
                                anyString(),
                                anyString()))
                                .thenThrow(new IllegalArgumentException("Tipo inválido"));

                mockMvc.perform(post("/api/notificaciones/enviar")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.exito").value(false));
        }

        @Test
        void enviarEmail_DebeRetornar200CuandoSeEnviaCorrectamente() throws Exception {

                NotificationController.EmailRequest request = new NotificationController.EmailRequest();

                request.setDestino("correo@test.com");
                request.setAsunto("Prueba");
                request.setMensaje("Mensaje");

                when(notificationService.sendEmailNotification(
                                anyString(),
                                anyString(),
                                anyString()))
                                .thenReturn(true);

                mockMvc.perform(post("/api/notificaciones/email")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.exito").value(true))
                                .andExpect(jsonPath("$.destino")
                                                .value("correo@test.com"));
        }

        @Test
        void enviarEmail_DebeRetornar500CuandoOcurreError() throws Exception {

                NotificationController.EmailRequest request = new NotificationController.EmailRequest();

                request.setDestino("correo@test.com");
                request.setAsunto("Prueba");
                request.setMensaje("Mensaje");

                when(notificationService.sendEmailNotification(
                                anyString(),
                                anyString(),
                                anyString()))
                                .thenThrow(new RuntimeException());

                mockMvc.perform(post("/api/notificaciones/email")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isInternalServerError())
                                .andExpect(jsonPath("$.exito").value(false));
        }

        @Test
        void enviarSMS_DebeRetornar200CuandoSeEnviaCorrectamente() throws Exception {

                NotificationController.SMSRequest request = new NotificationController.SMSRequest();

                request.setTelefono("+56912345678");
                request.setDestino("Paciente");
                request.setMensaje("Recordatorio");

                when(notificationService.sendSMSNotification(
                                anyString(),
                                anyString(),
                                anyString()))
                                .thenReturn(true);

                mockMvc.perform(post("/api/notificaciones/sms")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.exito").value(true))
                                .andExpect(jsonPath("$.telefono")
                                                .value("+56912345678"));
        }

        @Test
        void enviarSMS_DebeRetornar500CuandoOcurreError() throws Exception {

                NotificationController.SMSRequest request = new NotificationController.SMSRequest();

                request.setTelefono("+56912345678");
                request.setDestino("Paciente");
                request.setMensaje("Recordatorio");

                when(notificationService.sendSMSNotification(
                                anyString(),
                                anyString(),
                                anyString()))
                                .thenThrow(new RuntimeException());

                mockMvc.perform(post("/api/notificaciones/sms")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isInternalServerError())
                                .andExpect(jsonPath("$.exito").value(false));
        }
}