# SEGURIDAD DE LA INFORMACIÓN - Tarea: Implementación de Diagrama

Este proyecto implementa un sistema de gestión de usuarios con funcionalidades de autenticación, recuperación de contraseñas y monitoreo de actividades, desarrollado como parte de la materia de Seguridad de la Información.

## Estructura del Proyecto

```
src/main/java/com/example/javatest/model/
├── Cliente.java          # Entidad Cliente
├── Usuario.java          # Entidad Usuario
├── Recuperacion.java     # Entidad para recuperación de contraseñas
├── Autenticacion.java    # Entidad para datos de autenticación
└── Monitoreo.java        # Entidad para registro de actividades
```

## Requisitos Previos

- Java 11 o superior
- SQLite3
- Maven (opcional, para gestión de dependencias)

### Instalación de SQLite en macOS

1. **Usando Homebrew (recomendado)**:
   ```bash
   # Instalar Homebrew (si no lo tienes)
   /bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
   
   # Instalar SQLite
   brew install sqlite
   
   # Verificar la instalación
   sqlite3 --version
   ```

2. **Usando MacPorts**:
   ```bash
   # Instalar MacPorts (si no lo tienes)
   # Descargar desde: https://www.macports.org/install.php
   
   # Instalar SQLite
   sudo port install sqlite3
   ```

3. **Verificar la instalación**:
   ```bash
   sqlite3 --version
   # Deberías ver algo como: 3.43.2 2023-10-10 13:08:14 05513a4e2d040f46e2b5d0a0a7f8ae7c778d1c2f8d1d5d4165966994920a8e9f
   ```

4. **Iniciar SQLite**:
   ```bash
   # Para crear/abrir una base de datos
   sqlite3 nombre_base_datos.db
   ```
   
   Una vez dentro del shell de SQLite, puedes ejecutar comandos SQL terminados con `;`
   ```sql
   .tables       -- Mostrar tablas
   .schema       -- Mostrar esquema
   .help         -- Ver ayuda
   .exit         -- Salir
   ```

## Configuración de la Base de Datos

1. **Crear la base de datos SQLite**:
   ```bash
   cd /ruta/al/proyecto
   sqlite3 javatest.db
   ```

2. **Ejecutar el script SQL** (dentro de SQLite):
   ```sql
   -- Tabla Cliente
   CREATE TABLE Cliente (
       idCliente INTEGER PRIMARY KEY AUTOINCREMENT,
       nombre TEXT NOT NULL,
       apellido TEXT NOT NULL,
       mail TEXT UNIQUE NOT NULL,
       telefono TEXT
   );

   -- Tabla Usuario
   CREATE TABLE Usuario (
       idUsuario INTEGER PRIMARY KEY AUTOINCREMENT,
       idCliente INTEGER NOT NULL,
       usuario TEXT UNIQUE NOT NULL,
       contrasena TEXT NOT NULL,
       estadoCuenta TEXT NOT NULL DEFAULT 'activa',
       fechaCreacion DATETIME DEFAULT CURRENT_TIMESTAMP,
       FOREIGN KEY (idCliente) REFERENCES Cliente(idCliente)
   );

   -- Tabla Recuperacion
   CREATE TABLE Recuperacion (
       idRecuperacion INTEGER PRIMARY KEY AUTOINCREMENT,
       idUsuario INTEGER UNIQUE NOT NULL,
       fechaExpiracion DATETIME NOT NULL,
       codigoRecuperacion TEXT NOT NULL,
       usado BOOLEAN DEFAULT 0,
       FOREIGN KEY (idUsuario) REFERENCES Usuario(idUsuario)
   );

   -- Tabla Autenticacion
   CREATE TABLE Autenticacion (
       idAutenticacion INTEGER PRIMARY KEY AUTOINCREMENT,
       idUsuario INTEGER UNIQUE NOT NULL,
       ultimoAcceso DATETIME,
       numeroSesion TEXT,
       codigo TEXT,
       tipoAuth TEXT,
       claveUSB TEXT,
       preguntasSeguridad TEXT,
       FOREIGN KEY (idUsuario) REFERENCES Usuario(idUsuario)
   );

   -- Tabla Monitoreo
   CREATE TABLE Monitoreo (
       idMonitoreo INTEGER PRIMARY KEY AUTOINCREMENT,
       idUsuario INTEGER UNIQUE NOT NULL,
       tipo TEXT NOT NULL,
       momento DATETIME DEFAULT CURRENT_TIMESTAMP,
       ipAcceso TEXT,
       detalle TEXT,
       actor TEXT,
       estadoSesion TEXT,
       FOREIGN KEY (idUsuario) REFERENCES Usuario(idUsuario)
   );

   -- Índices para mejorar el rendimiento
   CREATE INDEX idx_usuario_cliente ON Usuario(idCliente);
   CREATE INDEX idx_recuperacion_usuario ON Recuperacion(idUsuario);
   CREATE INDEX idx_autenticacion_usuario ON Autenticacion(idUsuario);
   CREATE INDEX idx_monitoreo_usuario ON Monitoreo(idUsuario);
   CREATE INDEX idx_monitoreo_momento ON Monitoreo(momento);
   ```

3. **Insertar datos de ejemplo**:
   ```sql
   -- Insertar clientes
   INSERT INTO Cliente (nombre, apellido, mail, telefono) VALUES 
   ('Ana', 'García', 'ana.garcia@example.com', '+1234567890'),
   ('Carlos', 'López', 'carlos.lopez@example.com', '+1987654321');

   -- Insertar usuarios
   INSERT INTO Usuario (idCliente, usuario, contrasena, estadoCuenta) VALUES 
   (1, 'agarcia', '$2a$10$TuClaveHasheada123', 'activa'),
   (2, 'clopez', '$2a$10$OtraClave456', 'activa');
   ```

## Compilación y Ejecución

### Usando Maven:

1. **Compilar el proyecto**:
   ```bash
   mvn clean compile
   ```

2. **Ejecutar la aplicación**:
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.javatest.Main"
   ```

### Usando Java directamente:

1. **Compilar**:
   ```bash
   javac -d target/classes src/main/java/com/example/javatest/model/*.java
   ```

2. **Ejecutar**:
   ```bash
   java -cp target/classes com.example.javatest.Main
   ```

## Uso de las Clases

### Crear un nuevo cliente y usuario:

```java
// Crear cliente
Cliente cliente = new Cliente();
cliente.setNombre("Juan");
cliente.setApellido("Pérez");
cliente.setMail("juan.perez@example.com");
cliente.setTelefono("+541112345678");

// Crear usuario
Usuario usuario = new Usuario();
usuario.setUsuario("jperez");
usuario.setContrasena(PasswordUtil.hashPassword("miclave123"));
usuario.setEstadoCuenta("activo");
usuario.setCliente(cliente);
cliente.addUsuario(usuario);

// Configurar autenticación
Autenticacion auth = new Autenticacion();
auth.setTipoAuth("correo_contraseña");
auth.setUltimoAcceso(LocalDateTime.now());
auth.setUsuario(usuario);
usuario.setAutenticacion(auth);
```

## Diagrama de Clases

```
+----------------+       +----------------+       +------------------+
|    Cliente     |1     1|     Usuario    |1     1|   Recuperacion   |
+----------------+<>------+----------------+-------+------------------+
| -idCliente     |       | -idUsuario     |       | -idRecuperacion  |
| -nombre        |       | -usuario       |       | -fechaExpiracion |
| -apellido      |       | -contrasena    |       | -codigoRecuperac.|
| -mail          |       | -estadoCuenta  |       | -usado           |
| -telefono      |       | -fechaCreacion |       +------------------+
+----------------+       +----------------+                 ^
       ^                          ^                         |
       |                          |                         |
       |1                       1 |                         |
+----------------+       +----------------+       +------------------+
|  Autenticacion |<------+     Usuario    |       |     Monitoreo    |
+----------------+1     1+----------------+1     1+------------------+
| -idAutenticacion       | -idUsuario     |       | -idMonitoreo     |
| -ultimoAcceso  |       | -usuario       |       | -tipo            |
| -numeroSesion  |       | -contrasena    |       | -momento         |
| -codigo        |       | -estadoCuenta  |       | -ipAcceso        |
| -tipoAuth      |       | -fechaCreacion |       | -detalle         |
| -claveUSB      |       +----------------+       | -actor           |
| -preguntasSeg. |                                | -estadoSesion    |
+----------------+                                +------------------+
```

## Consideraciones de Seguridad

1. Las contraseñas deben almacenarse usando algoritmos de hash seguros (ej: BCrypt)
2. Todas las conexiones a la base de datos deben usar SSL/TLS
3. Validar y sanitizar todas las entradas de usuario
4. Implementar registro de auditoría para operaciones sensibles

## Licencia

Este proyecto es parte de un trabajo académico para la materia de Seguridad de la Información.
