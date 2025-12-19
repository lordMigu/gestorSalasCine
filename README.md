# 🎬 API Gestión de Cines - Viamatica

Este proyecto es una API REST desarrollada con **Java 17/21** y **Spring Boot 3.4.1** para la gestión de salas de cine y asignación de películas.

## 🚀 Cómo levantar la API

### Requisitos previos

* **JDK 17 o 21** instalado.
* **PostgreSQL** instalado y corriendo.
* **Maven** (opcional, puedes usar el `mvnw` incluido).

### Pasos

1. **Crear la Base de Datos:** En tu cliente de Postgres (pgAdmin), crea una base de datos llamada `viamatica_cines`.
2. **Configurar Credenciales:** Abre `src/main/resources/application.properties` y ajusta tu usuario y contraseña de Postgres.
3. **Carga de datos inicial:** El proyecto incluye un archivo `src/main/resources/import.sql` que se ejecuta automáticamente al iniciar.
4. **Ejecutar:** Desde tu IDE (IntelliJ/Eclipse) ejecuta la clase `CinesApplication.java` o usa la terminal:
```bash
./mvnw spring-boot:run

```


5. **Verificar:** Una vez levantado, accede a la documentación interactiva en:
[http://localhost:8080/swagger-ui/index.html](https://www.google.com/search?q=http://localhost:8080/swagger-ui/index.html)

---

## 🧪 Pruebas con Postman

Para probar los endpoints (especialmente las consultas masivas requeridas), sigue estos pasos:

1. Abre **Postman**.
2. Haz clic en el botón **Import**.
3. Arrastra el archivo JSON de la colección (`PruebaCines.json`) que se encuentra en la raíz de este proyecto.
4. La colección incluye carpetas para el **CRUD** y para los **Requerimientos Especiales** (Búsqueda por fecha, por sala, etc.).

---

## 🛠️ Explicación Técnica de Implementaciones

### 1. Serialización y Proxies de Hibernate

`@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})`

Al usar **Lazy Loading** (carga perezosa), Hibernate no carga los objetos relacionados inmediatamente, sino que crea un "Proxy" (un objeto falso). Cuando la librería Jackson intenta convertir la entidad a JSON, se confunde al leer los campos técnicos de este Proxy. Esta anotación le indica a Jackson que ignore esos campos técnicos, evitando errores de serialización y permitiendo que la API responda correctamente.

### 2. Mapeo de Enums

```java
@Enumerated(EnumType.STRING)
private Estado estado;

```

Por defecto, JPA guarda los Enums como números (0, 1, 2). Si el orden del Enum cambia, los datos en la BD se corrompen. Al usar `EnumType.STRING`, forzamos a que en la base de datos se guarde el texto literal (ej: `'ABIERTO'`), lo cual es mucho más legible y seguro para el mantenimiento.

### 3. Uso de Streams y Map

```java
List<Pelicula> peliculas = asignaciones.stream()
    .map(PeliculaSalaCine::getFkPelicula)
    .collect(Collectors.toList());

```

Aquí transformamos una lista de la tabla intermedia (`PeliculaSalaCine`) en una lista simple de películas. El método `.map` "extrae" la película de cada registro de asignación, y `.collect` agrupa esos resultados en una nueva lista. Es una forma elegante y eficiente de procesar colecciones en Java moderno.

### 4. Consultas por Fecha

```java
List<PeliculaSalaCine> findByFechaInicio(LocalDate fecha);

```

Gracias a **Spring Data JPA**, no necesitamos escribir SQL para búsquedas simples. Al nombrar el método `findBy` seguido del nombre del atributo (`FechaInicio`), Spring genera automáticamente la consulta `SELECT * FROM pelicula_sala_cine WHERE fecha_inicio = ?`.

---

## 📦 Dependencias Clave

* **Spring Boot Parent (3.4.1):** Proporciona la gestión de versiones más estable y moderna para Jakarta EE 10.
* **SpringDoc OpenAPI (2.7.0):** Implementa **Swagger UI**. Es la dependencia estándar para documentar APIs en Spring Boot 3, permitiendo probar los endpoints desde el navegador sin herramientas externas.

---

### 📝 Notas del Desarrollador

* Se implementó **Borrado Lógico** mediante las anotaciones `@SQLDelete` y `@SQLRestriction`.
* Se incluyó una **Función Nativa de PostgreSQL** para obtener la película de mayor duración.
* El desarrollo sigue el patrón de **Arquitectura en Capas**.