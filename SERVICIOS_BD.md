# Servicios de Base de Datos - Barbería El Mono

## Descripción
Se han recreado las clases de bases de datos que tenías anteriormente, organizadas de manera más estructurada y especializada.

## Clases Creadas

### 1. `BasesDeDatos.java`
**Propósito**: Operaciones generales de base de datos
**Ubicación**: `src/main/java/com/barberiaelmono/service/BasesDeDatos.java`

**Métodos principales**:
- `verificarConexion()` - Verifica si la conexión a MongoDB está activa
- `contarClientes()` - Obtiene el total de clientes
- `buscarPorId(String id)` - Busca cliente por ID
- `buscarPorNombre(String nombre)` - Busca cliente por nombre
- `obtenerTodosLosClientes()` - Obtiene todos los clientes
- `existeClienteConCorreo(String correo)` - Verifica si existe un cliente con ese correo
- `obtenerEstadoBaseDatos()` - Obtiene información del estado de la BD

### 2. `InsertarCliente.java`
**Propósito**: Operaciones especializadas de inserción
**Ubicación**: `src/main/java/com/barberiaelmono/service/InsertarCliente.java`

**Métodos principales**:
- `insertarCliente(String nombre, String correo, String contraseña, String telefono)` - Inserta cliente completo
- `insertarClienteBasico(String nombre, String correo, String contraseña)` - Inserta cliente básico
- `insertarClientesMasivo(List<Cliente> clientes)` - Inserción masiva
- `validarDatosCliente(String nombre, String correo, String contraseña)` - Valida datos antes de insertar
- `obtenerEstadisticasInsercion()` - Obtiene estadísticas de inserción

### 3. `EliminarCliente.java`
**Propósito**: Operaciones especializadas de eliminación
**Ubicación**: `src/main/java/com/barberiaelmono/service/EliminarCliente.java`

**Métodos principales**:
- `eliminarClientePorId(String id)` - Elimina por ID
- `eliminarClientePorNombre(String nombre)` - Elimina por nombre
- `eliminarClientePorCorreo(String correo)` - Elimina por correo
- `eliminarClientesMasivo(List<String> ids)` - Eliminación masiva
- `eliminarTodosLosClientes(String confirmacion)` - Elimina todos (requiere confirmación)
- `puedeEliminarCliente(String id)` - Verifica si se puede eliminar
- `obtenerInfoClienteParaEliminar(String id)` - Obtiene info antes de eliminar

### 4. `Clientes.java`
**Propósito**: Clase principal que coordina todas las operaciones
**Ubicación**: `src/main/java/com/barberiaelmono/service/Clientes.java`

**Métodos principales**:
- `obtenerTodosLosClientes()` - Lista todos los clientes como DTO
- `obtenerClientePorId(String id)` - Obtiene cliente por ID
- `obtenerClientePorNombre(String nombre)` - Obtiene cliente por nombre
- `obtenerClientePorCorreo(String correo)` - Obtiene cliente por correo
- `registrarCliente(ClienteDTO dto)` - Registra nuevo cliente
- `actualizarCliente(String id, ClienteDTO dto)` - Actualiza cliente existente
- `eliminarCliente(String id)` - Elimina cliente
- `buscarClientesPorNombre(String nombreParcial)` - Búsqueda parcial por nombre
- `obtenerEstadisticas()` - Estadísticas generales
- `validarDatosCliente(ClienteDTO dto)` - Valida datos del cliente
- `existeCliente(String id)` - Verifica existencia
- `contarClientes()` - Cuenta total de clientes

## Endpoints REST Actualizados

### Endpoints Principales
- `POST /api/clientes` - Registrar cliente
- `PUT /api/clientes/{id}` - Actualizar cliente
- `DELETE /api/clientes/{id}` - Eliminar cliente
- `GET /api/clientes` - Listar todos los clientes

### Endpoints de Búsqueda
- `GET /api/clientes/{id}` - Obtener cliente por ID
- `GET /api/clientes/buscar/nombre/{nombre}` - Buscar por nombre
- `GET /api/clientes/buscar/correo/{correo}` - Buscar por correo

### Endpoints de Información
- `GET /api/clientes/ping` - Verificar estado del controlador
- `GET /api/clientes/estadisticas` - Obtener estadísticas
- `GET /api/clientes/estado` - Estado del sistema
- `GET /api/clientes/contar` - Contar clientes

### Endpoints de Validación
- `POST /api/clientes/validar` - Validar datos de cliente
- `GET /api/clientes/existe/{id}` - Verificar si existe cliente

## Uso de las Clases

### Ejemplo de uso en código:

```java
@Autowired
private Clientes clientes;

@Autowired
private InsertarCliente insertarCliente;

@Autowired
private EliminarCliente eliminarCliente;

@Autowired
private BasesDeDatos basesDeDatos;

// Registrar cliente
String resultado = clientes.registrarCliente(clienteDTO);

// Insertar cliente directamente
String resultado = insertarCliente.insertarCliente("Juan", "juan@email.com", "123456", "1234567890");

// Eliminar cliente
String resultado = eliminarCliente.eliminarClientePorId("123");

// Verificar conexión
boolean conectado = basesDeDatos.verificarConexion();
```

## Características

✅ **Separación de responsabilidades**: Cada clase tiene un propósito específico
✅ **Manejo de errores**: Todos los métodos incluyen manejo de excepciones
✅ **Validaciones**: Validación de datos antes de operaciones
✅ **Mensajes informativos**: Respuestas claras con emojis para mejor UX
✅ **Logging**: Registro de errores en consola
✅ **Flexibilidad**: Múltiples formas de realizar las mismas operaciones
✅ **Seguridad**: Confirmaciones para operaciones destructivas

## Notas Importantes

- Todas las clases están anotadas con `@Service` para inyección de dependencias
- Los métodos devuelven mensajes descriptivos con emojis
- Se mantiene compatibilidad con el sistema existente
- Las operaciones masivas incluyen manejo de errores individuales
- La clase `Clientes` actúa como coordinador principal

