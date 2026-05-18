
Microservicio para gestión de notificaciones con implementación del patrón de diseño Factory. Este servicio permite enviar notificaciones a través de múltiples canales (correo electrónico y SMS) con una arquitectura limpia y escalable.

## Descripción

MS-Notificaciones es un microservicio Spring Boot que proporciona una API REST para el envío de notificaciones a través de diferentes canales. El servicio implementa el patrón de diseño Factory para la creación de objetos de notificación, permitiendo una fácil extensión para agregar nuevos tipos de notificaciones en el futuro.

### Características Principales

- Envío de notificaciones por correo electrónico
- Envío de notificaciones por SMS
- Patrón Factory para creación de notificaciones
- Arquitectura en capas (Controller, Service, Factory, Model)
- Manejo robusto de errores y validaciones
- API REST con respuestas JSON estandarizadas
- Inyección de dependencias con Spring
- SLF4J    

## Arquitectura

El proyecto sigue una arquitectura en capas con separación clara de responsabilidades:

```
┌─────────────────────────────────────────────────────────┐
│                   Presentation Layer                      │
│              (NotificationController)                     │
└────────────────────┬────────────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────────────┐
│                    Business Layer                         │
│               (NotificationService)                       │
└────────────────────┬────────────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────────────┐
│                    Factory Layer                          │
│              (NotificationFactory)                        │
└────────────────────┬────────────────────────────────────┘
                     │
┌────────────────────▼────────────────────────────────────┐
│                     Model Layer                           │
│        (Notification, EmailNotification, SMSNotification)│
└─────────────────────────────────────────────────────────┘
```

### Flujo de Datos

1. El cliente envía una solicitud HTTP al Controller
2. El Controller valida la solicitud y delega al Service
3. El Service utiliza el Factory para crear la notificación apropiada
4. La notificación concreta ejecuta el método `send()`
5. El resultado se retorna al cliente en formato JSON

## Tecnologías

| Tecnología | Versión | Descripción |
|------------|---------|-------------|
| Spring Boot | 3.2.5 | Framework principal para aplicaciones Java |
| Java | 17 | Lenguaje de programación |
| Maven | 3.6+ | Herramienta de gestión de dependencias |
| Lombok | Latest | Reducción de código boilerplate |
| Spring Boot DevTools | Latest | Herramientas de desarrollo con hot-reload |
| Spring Boot Validation | Latest | Validación de datos con Bean Validation |
| SLF4J | Latest | Facade de logging |

## Estructura del Proyecto

```
MS-Notificaciones/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/notificationservice/
│   │   │       ├── NotificationServiceApplication.java    # Clase principal
│   │   │       ├── controller/
│   │   │       │   └── NotificationController.java        # Endpoints REST
│   │   │       ├── service/
│   │   │       │   └── NotificationService.java           # Lógica de negocio
│   │   │       ├── factory/
│   │   │       │   └── NotificationFactory.java           # Patrón Factory
│   │   │       └── model/
│   │   │           ├── Notification.java                  # Interfaz base
│   │   │           ├── EmailNotification.java             # Implementación Email
│   │   │           └── SMSNotification.java               # Implementación SMS
│   │   └── resources/
│   │       └── application.properties                    # Configuración
│   └── test/                                               # Pruebas unitarias
├── pom.xml                                                # Configuración Maven
└── README.md                                              # Documentación
```
El servicio estará disponible en: `http://localhost:8086`

### Configuración

El archivo `application.properties` contiene la configuración principal:

```properties
# Puerto del servidor
server.port=8086

# Nombre de la aplicación
spring.application.name=notification-service

# Configuración de logging
logging.level.com.example.notificationservice=INFO
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %msg%n
```

## Endpoints API

### 1. Enviar Notificación Genérica

Envía una notificación según el tipo especificado (EMAIL o SMS).

```
POST /api/notificaciones/enviar
```

**Request Body:**
```json
{
  "tipo": "EMAIL",
  "destino": "usuario@ejemplo.com",
  "mensaje": "Mensaje de prueba"
}
```

**Response (200 OK):**
```json
{
  "exito": true,
  "mensaje": "Notificación enviada exitosamente",
  "tipo": "EMAIL",
  "destino": "usuario@ejemplo.com"
}
```

**Response (400 Bad Request):**
```json
{
  "exito": false,
  "error": "Parámetros inválidos: Tipo de notificación no soportado: XXX"
}
```

### 2. Enviar Correo Electrónico

Envía una notificación específica por correo electrónico.

```
POST /api/notificaciones/email
```

**Request Body:**
```json
{
  "destino": "usuario@ejemplo.com",
  "asunto": "Asunto del correo",
  "mensaje": "Contenido del mensaje"
}
```

**Response (200 OK):**
```json
{
  "exito": true,
  "mensaje": "Email enviado exitosamente",
  "destino": "usuario@ejemplo.com"
}
```

### 3. Enviar SMS

Envía una notificación específica por SMS.

```
POST /api/notificaciones/sms
```

**Request Body:**
```json
{
  "telefono": "+1234567890",
  "destino": "Juan Pérez",
  "mensaje": "Contenido del SMS"
}
```

**Response (200 OK):**
```json
{
  "exito": true,
  "mensaje": "SMS enviado exitosamente",
  "telefono": "+1234567890",
  "destino": "Juan Pérez"
}
```

## Ejemplos de Uso

### cURL

#### Enviar notificación por correo
```bash
curl -X POST http://localhost:8086/api/notificaciones/enviar \
  -H "Content-Type: application/json" \
  -d '{
    "tipo": "EMAIL",
    "destino": "test@ejemplo.com",
    "mensaje": "Hola, este es un mensaje de prueba"
  }'
```

#### Enviar correo específico
```bash
curl -X POST http://localhost:8086/api/notificaciones/email \
  -H "Content-Type: application/json" \
  -d '{
    "destino": "cliente@empresa.com",
    "asunto": "Bienvenido",
    "mensaje": "Gracias por registrarte en nuestro servicio"
  }'
```

#### Enviar SMS
```bash
curl -X POST http://localhost:8086/api/notificaciones/sms \
  -H "Content-Type: application/json" \
  -d '{
    "telefono": "+1234567890",
    "destino": "María García",
    "mensaje": "Tu código de verificación es 123456"
  }'
```

### JavaScript (Fetch)

```javascript
// Enviar email
fetch('http://localhost:8086/api/notificaciones/email', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
    destino: 'user@example.com',
    asunto: 'Alerta del Sistema',
    mensaje: 'Se ha detectado una actividad inusual'
  })
})
.then(response => response.json())
.then(data => console.log(data));
```

### Python (Requests)

```python
import requests

# Enviar SMS
url = 'http://localhost:8086/api/notificaciones/sms'
payload = {
    'telefono': '+1234567890',
    'destino': 'Juan Pérez',
    'mensaje': 'Tu pedido ha sido enviado'
}
response = requests.post(url, json=payload)
print(response.json())
```

## Patrón Factory

El proyecto implementa el patrón de diseño Factory Method para la creación de objetos de notificación. Este patrón permite:

- **Desacoplamiento**: El cliente no conoce la clase concreta de la notificación
- **Extensibilidad**: Fácil agregar nuevos tipos de notificaciones

### Componentes del Patrón

1. **Notification (Interface)**: Define el contrato común para todas las notificaciones
   ```java
   public interface Notification {
       boolean send();
       String getMessage();
       String getRecipient();
       NotificationType getType();
   }
   ```

2. **NotificationFactory (Factory)**: Crea instancias de notificaciones según el tipo
   ```java
   public Notification createNotification(String type)
   public Notification createNotification(String type, String recipient, String message)
   ```

3. **EmailNotification (Concrete Product)**: Implementación para correos electrónicos
4. **SMSNotification (Concrete Product)**: Implementación para SMS

### Diagrama de Clases

```
┌─────────────────────────┐
│    NotificationFactory   │
├─────────────────────────┤
│ + createNotification()   │
└──────────┬──────────────┘
           │
           │ creates
           ▼
┌─────────────────────────┐       ┌─────────────────────────┐
│     <<interface>>       │       │   NotificationType      │
│     Notification         │◄──────│   (enum)                │
├─────────────────────────┤       ├─────────────────────────┤
│ + send(): boolean        │       │ EMAIL                   │
│ + getMessage(): String   │       │ SMS                     │
│ + getRecipient(): String │       └─────────────────────────┘
│ + getType(): Type        │
└──────────┬──────────────┘
           ▲
           │ implements
           │
    ┌──────┴──────┐
    │             │
┌───▼─────┐  ┌───▼──────┐
│  Email  │  │    SMS    │
│Notification│Notification│
├─────────┤  ├──────────┤
│- recipient│  │- recipient│
│- message  │  │- message  │
│- subject  │  │- phoneNumber│
├─────────┤  ├──────────┤
│+ send()  │  │+ send()   │
└─────────┘  └──────────┘
```

## Comportamiento de las Notificaciones

Las notificaciones se imprimen en la consola con el siguiente formato:

### Correo Electrónico
```
=== ENVIANDO CORREO ELECTRÓNICO ===
Para: usuario@ejemplo.com
Asunto: Asunto del correo
Mensaje: Contenido del mensaje
Estado: Correo enviado exitosamente
=================================
```

### SMS
```
=== ENVIANDO SMS ===
Para: Juan Pérez
Teléfono: +1234567890
Mensaje: Contenido del SMS
Estado: SMS enviado exitosamente
=======================
```

## Logging

La aplicación implementa un sistema de logging completo con SLF4J:

### Niveles de Logging

- **INFO**: Operaciones exitosas y eventos importantes
- **ERROR**: Fallos y excepciones
- **DEBUG**: Información detallada (configurable)

### Formato de Log

```
2024-05-15 10:30:45 - Recibida solicitud de notificación: tipo=EMAIL, destino=user@example.com
2024-05-15 10:30:45 - Enviando notificación tipo: EMAIL para: user@example.com
2024-05-15 10:30:45 - Notificación enviada exitosamente. Tipo: EMAIL, Destinatario: user@example.com
```

### Configuración

El logging se configura en `application.properties`:

```properties
logging.level.com.example.notificationservice=INFO
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %msg%n
```

## Desarrollo

### Estructura de Paquetes

- **controller**: Manejo de endpoints HTTP y solicitudes REST
- **service**: Lógica de negocio y orquestación de operaciones
- **factory**: Implementación del patrón Factory para creación de objetos
- **model**: Entidades, interfaces y DTOs del dominio

