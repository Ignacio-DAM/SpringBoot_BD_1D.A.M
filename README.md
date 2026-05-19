# Gestión de Empleados con Spring Boot y MySQL

Proyecto backend desarrollado con Spring Boot y MySQL para gestionar empleados y departamentos mediante una API REST.

La aplicación permite:

* crear empleados
* consultar registros
* actualizar información
* eliminar empleados
* organizar trabajadores por departamentos

---

# Tecnologías Utilizadas

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven

---

# Estructura del Proyecto

El proyecto está separado por capas para mantener el código ordenado:

* **controlador** → gestiona las peticiones HTTP
* **servicio** → contiene la lógica de negocio
* **repositorio** → acceso a base de datos con JPA
* **dominio** → entidades de la aplicación

---

# Configuración de la Base de Datos

La configuración se encuentra en:

```properties id="g0xjma"
src/main/resources/application.properties
```

Configuración utilizada:

```properties id="t5z3xk"
spring.datasource.url=jdbc:mysql://localhost:3306/empresa_bd?createDatabaseIfNotExist=true

spring.datasource.username=root
spring.datasource.password=root123

spring.jpa.hibernate.ddl-auto=create

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

## Importante

El usuario y contraseña de MySQL deben cambiarse según la configuración del ordenador donde se vaya a ejecutar el proyecto.

Ejemplo:

```properties id="a4iyrk"
spring.datasource.username=username
spring.datasource.password=password
```

La aplicación se ejecuta en:

```text id="zc40w5"
http://localhost:8080
```

---

# Cómo Ejecutar el Proyecto

## 1. Clonar el repositorio

```bash id="q5ig9n"
git clone https://github.com/Ignacio-DAM/SpringBoot_BD_1D.A.M.git
```

---

## 2. Abrir el proyecto

Abrir el proyecto con IntelliJ IDEA o cualquier IDE compatible con Maven.

---

## 3. Configurar MySQL

Modificar usuario y contraseña en:

```properties id="b6t0qo"
application.properties
```

según la configuración local de MySQL.

---

## 4. Ejecutar la aplicación

Ejecutar la clase principal:

```java id="xhtk1f"
EmpresaApplication
```

o desde terminal:

```bash id="2t0h9w"
mvn spring-boot:run
```

---

# Funcionamiento

Al arrancar el proyecto:

* se crea la base de datos automáticamente si no existe
* Hibernate genera las tablas
* se insertan datos de prueba automáticamente mediante `DataLoader`

---

# Datos de Prueba

La aplicación inserta automáticamente:

## Departamentos

* Informática
* Radio

## Empleados

* Juan
* Lucía
* Mario
* Sergio
* Laura
* Carlos

---

# Pruebas

La API fue probada utilizando Postman realizando correctamente todas las operaciones CRUD.

---

# Resultado Final

El proyecto implementa una API REST funcional conectada a MySQL utilizando Spring Boot y JPA/Hibernate.

El objetivo principal fue automatizar la gestión de empleados de forma sencilla, organizada y fácil de mantener.
