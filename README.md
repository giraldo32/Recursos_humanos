# 👥 Sistema de Gestión de Recursos Humanos

Sistema web completo para la gestión de información de funcionarios con operaciones CRUD, desarrollado en Java con PostgreSQL.

## 🚀 Características

- ✅ **Gestión completa de funcionarios** (Crear, Leer, Actualizar, Eliminar)
- ✅ **Interfaz web moderna y responsive** con diseño profesional
- ✅ **Base de datos PostgreSQL** para persistencia de datos
- ✅ **API REST** implementada con HttpServer
- ✅ **Búsqueda y filtros** en tiempo real
- ✅ **Validación de datos** en frontend y backend
- ✅ **Estadísticas** de funcionarios

## 📋 Requisitos Previos

- **Java JDK 17** o superior
- **PostgreSQL** 12 o superior
- **Maven** (opcional, incluye scripts batch)

## 🗄️ Configuración de Base de Datos

### 1. Crear la base de datos

```sql
CREATE DATABASE Recursos_humanos;
```

### 2. Crear las tablas

```sql
-- Conectarse a la base de datos
\c Recursos_humanos

-- Tabla de tipos de documento
CREATE TABLE tipo_documento (
  id SERIAL PRIMARY KEY,
  nombre VARCHAR(50) NOT NULL UNIQUE
);

-- Tabla de estados civiles
CREATE TABLE estado_civil (
  id SERIAL PRIMARY KEY,
  nombre VARCHAR(50) NOT NULL UNIQUE
);

-- Tabla de funcionarios
CREATE TABLE funcionarios (
  id SERIAL PRIMARY KEY,
  tipo_documento_id INT NOT NULL REFERENCES tipo_documento(id),
  numero_documento VARCHAR(50) NOT NULL,
  nombres VARCHAR(100) NOT NULL,
  apellidos VARCHAR(100) NOT NULL,
  estado_civil_id INT NOT NULL REFERENCES estado_civil(id),
  sexo CHAR(1) NOT NULL,
  direccion VARCHAR(200),
  telefono VARCHAR(50),
  email VARCHAR(100),
  fecha_nacimiento DATE,
  CONSTRAINT uq_func_doc UNIQUE (tipo_documento_id, numero_documento)
);

-- Insertar datos de catálogo
INSERT INTO tipo_documento (nombre)
VALUES ('Cédula de ciudadanía'), ('Cédula de extranjería'), 
       ('Tarjeta de identidad'), ('Pasaporte');

INSERT INTO estado_civil (nombre)
VALUES ('Soltero(a)'), ('Casado(a)'), ('Unión libre'), 
       ('Divorciado(a)'), ('Viudo(a)');
```

### 3. Configurar credenciales

Edita el archivo `src/com/myorg/util/DBUtil.java` si tus credenciales son diferentes:

```java
private static final String URL = "jdbc:postgresql://localhost:5432/Recursos_humanos";
private static final String USER = "postgres";
private static final String PASSWORD = "admin";
```

## 🔧 Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/giraldo32/Recursos_humanos.git
cd Recursos_humanos/funcionarios-app
```

### 2. Descargar el driver PostgreSQL

Ejecuta el script para descargar automáticamente el driver JDBC:

```bash
descargar-driver.bat
```

O descarga manualmente desde: https://jdbc.postgresql.org/download/

### 3. Compilar el proyecto

```bash
compilar-web.bat
```

## ▶️ Ejecución

### Iniciar el servidor

```bash
run-web.bat
```

O usa los scripts individuales:

```bash
# Compilar
compilar-web.bat

# Ejecutar
ejecutar-web.bat
```

### Acceder a la aplicación

Abre tu navegador en: **http://localhost:8080**

## 📁 Estructura del Proyecto

```
funcionarios-app/
├── lib/                                    # Dependencias (PostgreSQL JDBC)
│   └── postgresql-42.7.4.jar
├── src/
│   └── com/myorg/
│       ├── util/
│       │   └── DBUtil.java                 # Conexión PostgreSQL
│       └── funcionarios/
│           ├── models/
│           │   └── Funcionario.java        # Modelo de datos
│           ├── repositories/
│           │   └── FuncionarioRepository.java  # Capa de datos SQL
│           ├── services/
│           │   └── FuncionarioService.java     # Lógica de negocio
│           ├── server/
│           │   └── WebServer.java          # Servidor HTTP y API REST
│           └── controllers/
│               └── FuncionarioController.java
├── public/                                 # Frontend
│   ├── index.html                          # Interfaz web
│   ├── css/
│   │   └── styles.css                      # Estilos
│   └── js/
│       └── app.js                          # Lógica del cliente
├── bin/                                    # Clases compiladas
├── run-web.bat                             # Compilar y ejecutar
├── compilar-web.bat                        # Solo compilar
├── ejecutar-web.bat                        # Solo ejecutar
└── descargar-driver.bat                    # Descargar driver PostgreSQL
```

## 🔌 API REST

### Endpoints disponibles

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/funcionarios` | Listar todos los funcionarios |
| GET | `/api/funcionarios?id={id}` | Obtener funcionario por ID |
| POST | `/api/funcionarios` | Crear nuevo funcionario |
| PUT | `/api/funcionarios` | Actualizar funcionario |
| DELETE | `/api/funcionarios?id={id}` | Eliminar funcionario |

### Ejemplo de JSON

```json
{
  "id": 1,
  "tipo_documento_id": 1,
  "numero_documento": "123456789",
  "nombres": "Juan Carlos",
  "apellidos": "Pérez Gómez",
  "estado_civil_id": 2,
  "sexo": "M",
  "direccion": "Calle 123 #45-67",
  "telefono": "3001234567",
  "email": "juan.perez@example.com",
  "fecha_nacimiento": "1985-06-15"
}
```

## 🛠️ Tecnologías Utilizadas

- **Backend:**
  - Java 17
  - HttpServer (com.sun.net.httpserver)
  - JDBC PostgreSQL Driver
  - Patrón Repository

- **Frontend:**
  - HTML5
  - CSS3 (Flexbox, Grid, Variables CSS)
  - JavaScript ES6+
  - Fetch API
  - Font Awesome 6.4.0

- **Base de Datos:**
  - PostgreSQL 12+

## 📊 Funcionalidades del Frontend

- **Dashboard con estadísticas** en tiempo real
- **Formulario modal** para crear/editar funcionarios
- **Tabla interactiva** con búsqueda y filtros
- **Validación de campos** en el cliente
- **Notificaciones toast** para acciones
- **Diseño responsive** para móviles y tablets
- **Confirmación de eliminación** con modal

## 🔐 Validaciones Implementadas

- ✅ Campos obligatorios
- ✅ Formato de email válido
- ✅ Formato de teléfono (10 dígitos)
- ✅ Formato de documento numérico
- ✅ Fecha de nacimiento válida
- ✅ Restricción de unicidad documento-tipo

## 🐛 Solución de Problemas

### Error: ClassNotFoundException PostgreSQL
**Solución:** Ejecuta `descargar-driver.bat` o descarga manualmente el driver

### Error: Connection refused
**Solución:** Verifica que PostgreSQL esté corriendo:
```bash
# Windows
sc query postgresql-x64-XX
```

### Error: Database does not exist
**Solución:** Crea la base de datos `Recursos_humanos` y ejecuta el script SQL

### Error: Authentication failed
**Solución:** Verifica usuario y contraseña en `DBUtil.java`

## 📝 Próximas Mejoras

- [ ] Gestión de grupo familiar
- [ ] Gestión de formación académica
- [ ] Exportación a PDF/Excel
- [ ] Gráficos y reportes
- [ ] Sistema de autenticación
- [ ] Historial de cambios
- [ ] Respaldos automáticos

## 👥 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -m 'Agrega nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la [Licencia MIT](LICENSE).

## 👨‍💻 Autor

**Usuario:** giraldo32

---

⭐ Si este proyecto te fue útil, considera darle una estrella en GitHub
