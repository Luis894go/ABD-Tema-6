# Proyecto Microservicios Dockerizado

Incluye:
- Angular servido con Nginx
- Spring Cloud Gateway
- Microservicio Student conectado a PostgreSQL
- Microservicio Course conectado a MySQL
- Docker Compose para levantar todo

## Ejecutar

```bash
docker compose down -v
docker compose up --build
```

## Abrir

```txt
http://localhost
```

O con la IP de Linux:

```bash
ip a
```

Ejemplo:

```txt
http://10.239.227.88
```

## APIs

```txt
http://TU-IP/api/student/all
http://TU-IP/api/courses/all
```

## Bases de datos

PostgreSQL Student:
- Host local: localhost
- Puerto: 5433
- DB: studentdb
- Usuario: postgres
- Password: postgres

MySQL Course:
- Host local: localhost
- Puerto: 3307
- DB: coursedb
- Usuario: root
- Password: root
