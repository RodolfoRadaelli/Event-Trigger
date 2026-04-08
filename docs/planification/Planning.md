# Planning Project
## Bussiness Problem
- Se necesita almacenar logs de eventos asincronico.
    - No se debe perder información incluso durante caida.
    - No debe haber problemas de inconsistencia de datos
    - La BD que produce los eventos no debería ser dependiente de la BD que almacena los logs

## Usuarios
- Usuarios de base de datos (solo boton de creación)
- Administradores que vean los logs y agregar notaciones
- Jefe: ver reportes de solo lecturas

## MVP
- El producto debe tener 2 servicios
    - 1 para guardar eventos en forma de log
    - El otro que genere esos eventos como gestión de base de datos relacional
    - Que se comuniquen por patron de diseño sin rabbit MQ

- El producto debe tener un cliente
    - Es el que facilitará el crear eventos
    - Es el que presentará los logs comodamente

## Product Backlog
- Como usuario quiero generar un log por cada transacción que realice para tener log de revisión y seguridad para él y su empresa.
    - Botones automaticos para generar eventos
    - Eventos con fecha y hora de producción, tipo de evento
- Como jefe quiero ver el log comodamente para tener visión panorámica de los eventos y problemas
    - No se puede editar nada, solo ver.
    - Tiene eventos, hora y fecha.
- Como administrador quiere poder tener accesso a todo el log pero sin poder editar ya que no se tiene conocimiento para evitar problemas
    - No puedo editar eventos, fechas y horas
    - Puedo llenar comentarios y accion.
    - Quiero ver errores de caida de servicio de base de datos, o auditoria

## Herramientas:
- Eventos de base de datos: Java y springboot + JPA/Hibernate y mysql
- Manejo de logs: MongoDB + RabbitMQ + spring cloud
- Despliegue: Docker + git + localStack

## DOD
- Código debe pasar los test unitarios hechos en JUnit/Mockito
- Los servicios debe estar dockerizado y corriendo en contenedores
- La comunicación se debe realizar a través de Rabbit y nunca directo
- El log se guarda en mongo con el formato JSON
- El CI/CD en gitaction debe funcionar y estar configurado
- Localstack debe tener configurado S3
- QUiero que incliso si un servicio se cae, los mensajes y eventos no se pierdan y queden en cola

## Notas de proyecto
- ADR (Architecture decision record)
    - Documento por decisión
    - docs/adr/xxx-decision.md
    - Formato
```
# ADR 001: Uso de RabbitMQ para Mensajería Asíncrona

**Estado:** Aceptado
**Fecha:** 2026-03-27
**Autor:** Rodolfo

## Contexto
Necesitamos que el sistema de logs no bloquee la transacción principal en MySQL. Además, el sistema de auditoría debe ser resiliente a caídas.

## Decisión
Utilizaremos **RabbitMQ** como Message Broker intermediario.

## Justificación
1. **Desacoplamiento:** El servicio productor no necesita saber si el de logs está vivo.
2. **Persistencia:** RabbitMQ permite configurar colas "Durable" para no perder mensajes si el servidor se reinicia.
3. **Escalabilidad:** En el futuro, podríamos tener múltiples consumidores de logs sin cambiar el productor.

## Consecuencias
- Agrega complejidad a la infraestructura (necesitamos un contenedor de Docker más).
- Debemos manejar la "Consistencia Eventual" (el log no aparece instantáneamente).
```

## Tareas faltante
- Primer spring
    - crear proyecto inicial
    - Crear git y ramificación
    - Crear repositorio
    - Dockerizar
    - AWS/localStack
    - Readme y docs de decisiones por tecnologías básicas
- Segundo spring
    - Crear evento 
    - Crear lector y emisor de logs
    - testing
    - CI/CD Gitaction


    - Crear base de datos mongoDB
    - Guardar y almacenar
    - Agregar spring sprincloud
    - Agregar rabbitMQ
    - Agregar localstack
