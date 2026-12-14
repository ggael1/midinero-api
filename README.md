# MiDinero API

API REST para el control de gastos personales. Proyecto integrador de Tecnologías de construcción de servicios web (UVM).

Equipo: Gael (API Spring Boot) y Dulce (base de datos).

## Tecnologías

- Java 21 y Spring Boot 4.2
- Spring Data JPA (Hibernate) con MySQL 8
- Spring Security con JWT (firma HS256)
- Maven (se usa el wrapper incluido, no hay que instalar Maven)
- Postman para pruebas

## Requisitos

- JDK 21
- MySQL 8
- Git

## 1. Base de datos

1. Entra a MySQL con tu usuario root y ejecuta el script **una sola vez** (las categorías base se insertan sin validar duplicados):

   ```sql
   source C:/ruta/al/proyecto/database/schema.sql
   ```

2. Crea un usuario para la API con permisos solo sobre la base `MiDinero`:

   ```sql
   CREATE USER IF NOT EXISTS 'midinero_user'@'localhost' IDENTIFIED BY 'TU_CONTRASEÑA';
   GRANT ALL PRIVILEGES ON MiDinero.* TO 'midinero_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

Cada quien trabaja con su propia base local, los datos no se comparten.

## 2. Variables de entorno

Las credenciales no se guardan en el código. Se definen en la terminal antes de correr la app:

| Variable | Para qué sirve |
|---|---|
| `DB_USER` | Usuario de MySQL (si no se define, usa `midinero_user`) |
| `DB_PASSWORD` | Contraseña de ese usuario |
| `JWT_SECRET` | Clave que firma los tokens (mínimo 32 caracteres) |

Para generar una clave en PowerShell:

```powershell
$bytes = New-Object byte[] 48
$rng = New-Object System.Security.Cryptography.RNGCryptoServiceProvider
$rng.GetBytes($bytes)
[Convert]::ToBase64String($bytes)
```

Después, en la misma ventana donde vas a correr la app:

```powershell
$env:DB_PASSWORD="tu_contraseña_de_mysql"
$env:JWT_SECRET="la_clave_generada"
```

## 3. Correr la API

Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

Linux o Mac:

```bash
./mvnw spring-boot:run
```

La API queda en `http://localhost:8080`. Si todo salió bien, la consola muestra `HikariPool-1 - Start completed` y `Started MidineroApiApplication`.

## Endpoints

| Método | Ruta | Acceso | Descripción |
|---|---|---|---|
| GET | `/salud` | Público | Comprueba que la API está arriba |
| POST | `/api/auth/registro` | Público | Crea una cuenta (contraseña cifrada con BCrypt) |
| POST | `/api/auth/login` | Público | Devuelve un token JWT |
| GET | `/api/perfil` | Token | Datos del usuario del token |
| GET | `/api/categorias` | Token | Lista las categorías |

Las rutas con token se llaman con el header `Authorization: Bearer <token>`.

En desarrollo: movimientos (RF2 y RF3), filtros y reportes (RF5).

## Estructura

```
src/main/java/mx/midinero/midinero_api/
├── controller/   Reciben las peticiones HTTP
├── service/      Reglas de negocio
├── repository/   Acceso a la base de datos (Spring Data JPA)
├── model/        Entidades (tablas)
├── dto/          Datos que entran y salen de la API
├── exception/    Errores personalizados y manejador global
└── config/       Seguridad y JWT
database/
└── schema.sql    Script de la base de datos
```

## Flujo de trabajo en equipo

- La rama `main` siempre debe compilar y correr.
- Cada tarea se trabaja en su propia rama, por ejemplo `feature/movimientos`.
- Antes de empezar a trabajar, actualizar con `git pull`.
- Al terminar, se sube la rama y se abre un Pull Request en GitHub para revisarlo antes de unirlo a `main`.

## Notas

- En el script de la base, la columna de contraseña de `usuarios` se llama `passsword` (con tres s) y la entidad `Usuario` está mapeada a ese nombre.
- `movimientos` guarda `tipo` y la categoría también tiene `tipo`: la API debe validar que coincidan.
