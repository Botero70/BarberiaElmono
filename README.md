# Barbería El Mono - API REST

## 🚀 Configuración y Conexión

### Prerrequisitos
- Java 17 o superior
- Maven 3.6+
- MySQL 8.0+
- Postman (opcional, para probar la API)

### 1. Configuración de MySQL

#### Opción A: Usando MySQL Workbench
1. Abre MySQL Workbench
2. Conéctate a tu servidor MySQL local
3. Ejecuta el script `database_setup.sql` que está en la raíz del proyecto
4. O crea manualmente la base de datos:
   ```sql
   CREATE DATABASE barberialemono;
   ```

#### Opción B: Usando línea de comandos
```bash
mysql -u root -p
```
Luego ejecuta:
```sql
CREATE DATABASE barberialemono;
```

### 2. Configuración de la aplicación

#### Verificar `application.properties`
El archivo ya está configurado con:
- **Puerto**: 8081
- **Base de datos**: `barberialemono`
- **Usuario**: `root`
- **Contraseña**: (vacía - ajusta según tu configuración)

#### Ajustar configuración si es necesario:
```properties
# Si tu MySQL está en otro puerto
spring.datasource.url=jdbc:mysql://localhost:3306/barberialemono

# Si tienes contraseña
spring.datasource.password=tu_contraseña

# Si quieres usar otro puerto para la app
server.port=8080
```

### 3. Ejecutar la aplicación

#### Opción A: Usando Maven
```bash
mvn spring-boot:run
```

#### Opción B: Usando el JAR
```bash
mvn clean package
java -jar target/barberiaelmono-0.0.1-SNAPSHOT.jar
```

### 4. Probar con Postman

#### Importar la colección
1. Abre Postman
2. Haz clic en "Import"
3. Selecciona el archivo `Postman_Collection.json`
4. La colección se importará automáticamente

#### Endpoints disponibles

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/clientes/ping` | Health check |
| GET | `/api/clientes` | Listar todos los clientes |
| POST | `/api/clientes` | Crear nuevo cliente |
| PUT | `/api/clientes/{id}` | Actualizar cliente existente |

#### Ejemplo de creación de cliente
```json
POST http://localhost:8081/api/clientes
Content-Type: application/json

{
    "nombre": "Juan Pérez",
    "telefono": "3001234567"
}
```

### 5. Verificación

#### Verificar que la aplicación esté corriendo
- Abre tu navegador y ve a: `http://localhost:8081/api/clientes/ping`
- Deberías ver: `"Controlador activo"`

#### Verificar la base de datos
- En MySQL Workbench, ejecuta:
```sql
USE barberialemono;
SELECT * FROM cliente;
```

### 6. Solución de problemas

#### Error de conexión a MySQL
- Verifica que MySQL esté corriendo
- Verifica el puerto (por defecto 3306)
- Verifica usuario y contraseña
- Verifica que la base de datos exista

#### Error de puerto ocupado
- Cambia el puerto en `application.properties`
- O mata el proceso que esté usando el puerto 8081

#### Error de dependencias
- Ejecuta: `mvn clean install`
- Verifica que tienes Java 17+

### 7. Estructura del proyecto

```
src/main/java/
├── barberiaelmono/
│   └── BarberiaElmonoApplication.java
├── controller/
│   └── ClienteController.java
├── dto/
│   └── ClienteDTO.java
├── entity/
│   └── Cliente.java
├── repository/
│   └── ClienteRepository.java
└── service/
    └── ActualizarCliente.java
```

### 8. Logs y debugging

La aplicación está configurada para mostrar:
- SQL queries ejecutadas
- Información de Spring Boot
- Errores detallados

Revisa la consola para ver los logs en tiempo real.

---

## 🎯 Próximos pasos
- Agregar más endpoints (eliminar cliente, buscar por ID)
- Implementar autenticación
- Agregar validaciones adicionales
- Crear tests unitarios 