# citas-gerente-api

Web services del **Gerente** del centro de terapias (Spring Boot · Java 21 · base `citas_db`).
El equipo construye todo el código siguiendo su guía.

Ramas: `rama-1-login-clientes`, `rama-2-recepcionistas`, `rama-3-antecedentes`, `rama-4-consultas`.

## Ejecutar en la PC (perfil dev, MySQL de XAMPP)

1. XAMPP: Start en Apache y MySQL. phpMyAdmin → Importar → `database/citas_db.sql`.
2. `.\mvnw spring-boot:run` y abrir http://localhost:8080/

## Ejecutar en Codespaces (perfil demo, H2 en memoria)

Code → Codespaces → crear sobre la rama. Arranca solo. Puerto 8080 en **Public**.

> El login compara contraseñas en texto plano solo para aprender (todos los usuarios de prueba: `Clave123`).
