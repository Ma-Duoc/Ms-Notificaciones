# Notification Service

Microservicio para gestión de notificaciones con patrón Factory.

## Descripción

Este microservicio permite enviar notificaciones a través de diferentes canales (correo electrónico y SMS) utilizando el patrón de método de fábrica. Implementa una arquitectura limpia con separación de responsabilidades y sigue las mejores prácticas de Spring Boot.

## Aritectura

El proyecto implementa el patrón Factory para la creación de notificaciones y sigue una arquitectura en capas:

```
src/main/java/com/example/notificationservice/
- controller/          # Controladores REST (Endpoints HTTP)
- service/            # Lógica de negocio y servicios
- factory/            # Implementación del patrón Factory
- model/              # Modelos de datos y entidades
```

## Tecnologías

- **Spring Boot 3.2.5** - Framework principal
- **Java 17** - Versión de Java
- **Maven** - Gestión de dependencias
- **Lombok** - Reducción de código boilerplate
- **Spring Boot DevTools** - Herramientas de desarrollo
- **Spring Boot Validation** - Validaciones

## Endpoints API

### 1. Enviar Notificación Genérica
```
POST /api/notificaciones/enviar
```

**Body:**
```json
{
  "tipo": "EMAIL",
  "destino": "usuario@ejemplo.com",
  "mensaje": "Mensaje de prueba"
}
```

### 2. Enviar Correo Electrónico
```
POST /api/notificaciones/email
```

**Body:**
```json
{
  "destino": "usuario@ejemplo.com",
  "asunto": "Asunto del correo",
  "mensaje": "Contenido del mensaje"
}
```

### 3. Enviar SMS
```
POST /api/notificaciones/sms
```

**Body:**
```json
{
  "telefono": "+1234567890",
  "destino": "Nombre del destinatario",
  "mensaje": "Contenido del SMS"
}
```

## Ejecución

### Prerrequisitos
- Java 17 o superior
- Maven 3.6 o superior

### Iniciar la aplicación
```bash
mvn spring-boot:run
```

El servicio estará disponible en: http://localhost:8080

## Ejemplos de Uso con cURL

### Enviar notificación por correo
```bash
curl -X POST http://localhost:8080/api/notificaciones/enviar \
  -H "Content-Type: application/json" \
  -d '{
    "tipo": "EMAIL",
    "destino": "test@ejemplo.com",
    "mensaje": "Hola, este es un mensaje de prueba"
  }'
```

### Enviar SMS
```bash
curl -X POST http://localhost:8080/api/notificaciones/sms \
  -H "Content-Type: application/json" \
  -d '{
    "telefono": "+1234567890",
    "destino": "Juan Pérez",
    "mensaje": "SMS de prueba"
  }'
```

## Comportamiento

Las notificaciones se imprimen en la consola de la aplicación con el siguiente formato:

**Correo Electrónico:**
```
=== ENVIANDO CORREO ELECTRÓNICO ===
Para: usuario@ejemplo.com
Asunto: Asunto del correo
Mensaje: Contenido del mensaje
Estado: Correo enviado exitosamente
=================================
```

**SMS:**
```
=== ENVIANDO SMS ===
Para: Juan Pérez
Teléfono: +1234567890
Mensaje: Contenido del SMS
Estado: SMS enviado exitosamente
=======================
```

## Patrón Factory Implementado

El proyecto utiliza el patrón Factory para crear instancias de notificaciones:

- **NotificationFactory**: Clase principal que crea notificaciones según el tipo
- **Notification**: Interfaz base con métodos comunes
- **EmailNotification**: Implementación para correos electrónicos
- **SMSNotification**: Implementación para SMS

## Respuestas API

Todas las respuestas siguen el formato:

**Éxito (200):**
```json
{
  "exito": true,
  "mensaje": "Notificación enviada exitosamente",
  "tipo": "EMAIL",
  "destino": "usuario@ejemplo.com"
}
```

**Error (400/500):**
```json
{
  "exito": false,
  "error": "Mensaje de error descriptivo"
}
```

## Logging

La aplicación incluye logging completo de todas las operaciones:
- Nivel INFO para operaciones exitosas
- Nivel ERROR para fallos y excepciones
- Formato personalizado para consola

## Desarrollo

### Estructura de paquetes
- `controller`: Endpoints REST y manejo de HTTP
- `service`: Lógica de negocio y orquestación
- `factory`: Creación de objetos con patrón Factory
- `model`: Entidades y DTOs

### Configuración
- Puerto: 8080 (configurable en `application.properties`)
- Logging configurado para nivel INFO en paquete de la aplicación

## Pruebas

Se recomienda usar Postman o cURL para probar los endpoints. La aplicación incluye manejo robusto de errores y validación de parámetros.
