package com.example.notificationservice.controller;

import com.example.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
@Slf4j
public class NotificationController {
    
    private final NotificationService notificationService;
    
    @PostMapping("/enviar")
    public ResponseEntity<Map<String, Object>> enviarNotificacion(@RequestBody NotificationRequest request) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            log.info("Recibida solicitud de notificación: tipo={}, destino={}", 
                    request.getTipo(), request.getDestino());
            
            boolean resultado = notificationService.sendNotification(
                    request.getTipo(), 
                    request.getDestino(), 
                    request.getMensaje()
            );
            
            response.put("exito", resultado);
            response.put("mensaje", resultado ? "Notificación enviada exitosamente" : "Error al enviar notificación");
            response.put("tipo", request.getTipo());
            response.put("destino", request.getDestino());
            
            log.info("Respuesta de envío de notificación: {}", resultado);
            
            return ResponseEntity.ok(response);
            
        } catch (IllegalArgumentException e) {
            log.error("Parámetros inválidos en la solicitud: {}", e.getMessage());
            response.put("exito", false);
            response.put("error", "Parámetros inválidos: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
            
        } catch (Exception e) {
            log.error("Error al procesar la solicitud de notificación: {}", e.getMessage(), e);
            response.put("exito", false);
            response.put("error", "Error interno del servidor");
            return ResponseEntity.internalServerError().body(response);
        }
    }
    
    @PostMapping("/email")
    public ResponseEntity<Map<String, Object>> enviarEmail(@RequestBody EmailRequest request) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            log.info("Recibida solicitud de email: destino={}", request.getDestino());
            
            boolean resultado = notificationService.sendEmailNotification(
                    request.getDestino(), 
                    request.getAsunto(), 
                    request.getMensaje()
            );
            
            response.put("exito", resultado);
            response.put("mensaje", resultado ? "Email enviado exitosamente" : "Error al enviar email");
            response.put("destino", request.getDestino());
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Error al enviar email: {}", e.getMessage(), e);
            response.put("exito", false);
            response.put("error", "Error al enviar email");
            return ResponseEntity.internalServerError().body(response);
        }
    }
    
    @PostMapping("/sms")
    public ResponseEntity<Map<String, Object>> enviarSMS(@RequestBody SMSRequest request) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            log.info("Recibida solicitud de SMS: telefono={}, destino={}", 
                    request.getTelefono(), request.getDestino());
            
            boolean resultado = notificationService.sendSMSNotification(
                    request.getTelefono(), 
                    request.getDestino(), 
                    request.getMensaje()
            );
            
            response.put("exito", resultado);
            response.put("mensaje", resultado ? "SMS enviado exitosamente" : "Error al enviar SMS");
            response.put("telefono", request.getTelefono());
            response.put("destino", request.getDestino());
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("Error al enviar SMS: {}", e.getMessage(), e);
            response.put("exito", false);
            response.put("error", "Error al enviar SMS");
            return ResponseEntity.internalServerError().body(response);
        }
    }
    
    // DTOs para las solicitudes
    public static class NotificationRequest {
        private String tipo;
        private String destino;
        private String mensaje;
        
        // Getters y Setters
        public String getTipo() { return tipo; }
        public void setTipo(String tipo) { this.tipo = tipo; }
        
        public String getDestino() { return destino; }
        public void setDestino(String destino) { this.destino = destino; }
        
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    }
    
    public static class EmailRequest {
        private String destino;
        private String asunto;
        private String mensaje;
        
        // Getters y Setters
        public String getDestino() { return destino; }
        public void setDestino(String destino) { this.destino = destino; }
        
        public String getAsunto() { return asunto; }
        public void setAsunto(String asunto) { this.asunto = asunto; }
        
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    }
    
    public static class SMSRequest {
        private String telefono;
        private String destino;
        private String mensaje;
        
        // Getters y Setters
        public String getTelefono() { return telefono; }
        public void setTelefono(String telefono) { this.telefono = telefono; }
        
        public String getDestino() { return destino; }
        public void setDestino(String destino) { this.destino = destino; }
        
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    }  
}
  