# Auth Service

Microservicio responsable de la autenticación y generación de tokens JWT para la plataforma bancaria.

## Stack Tecnológico

- Java 17
- Spring Boot 3
- Spring Security
- Spring WebFlux
- MongoDB Reactive
- JWT
- Spring Cloud Config
- Eureka Client
- Docker

## Prerrequisitos

- JDK 17
- Maven 3.9.16
- MongoDB
- Config Server
- Eureka Server

## Compilación

```bash
mvn clean package
```

## Ejecución Local

### Perfil DEV

```bash
java -jar target/auth-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev
```

### Perfil QA

```bash
java -jar target/auth-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=qa
```

### Perfil PROD

```bash
java -jar target/auth-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

## Docker

### Construcción de la Imagen

```bash
docker build -t auth-service:1.0 .
```

### Ejecución DEV

```bash
docker run \
-e SPRING_PROFILES_ACTIVE=dev \
-p 8086:8086 \
auth-service:1.0
```

### Ejecución QA

```bash
docker run \
-e SPRING_PROFILES_ACTIVE=qa \
-p 8086:8086 \
auth-service:1.0
```

### Ejecución PROD

```bash
docker run \
-e SPRING_PROFILES_ACTIVE=prod \
-p 8086:8086 \
auth-service:1.0
```

## Calidad

### Ejecutar Pruebas

```bash
mvn test
```

### Generar Cobertura

```bash
mvn clean test
```

### Reporte JaCoCo

```text
target/site/jacoco/index.html
```

## Configuración

La configuración del servicio es administrada mediante Spring Cloud Config Server.

Perfiles soportados:

- dev
- qa
- prod

## Seguridad

Autenticación basada en JWT.

Configuraciones externas:

- jwt.secret
- jwt.expiration

## Integraciones

- MongoDB
- Eureka Server
- Config Server

## Documentación API

La especificación de la API se encuentra definida mediante contrato OpenAPI.

## Observabilidad

Endpoints Actuator:

```text
/actuator/health
/actuator/info
```