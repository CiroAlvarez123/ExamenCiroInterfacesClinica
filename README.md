# Clínica Huellas

Aplicación de escritorio desarrollada en JavaFX para gestionar las mascotas
y las visitas de una clínica veterinaria.

## Tecnologías utilizadas

- Java (JDK 27).
- JavaFX 21.0.6.
- FXML.
- CSS.
- Maven.
- IntelliJ IDEA.
- Git.

## Funcionalidades

- H1 Listado de mascotas: visualización de las mascotas registradas.
- H2 Búsqueda: filtrado por nombre y especie en tiempo real.
- H3 Baja de mascota: eliminación mediante confirmación.
- H4 Resumen: número de mascotas por especie y facturación total.
- H5 Alta de mascota: registro de mascotas y validación de campos.
- H6 Ficha de mascota: consulta de datos e historial de visitas.
- H7 Registrar visita: incorporación de nuevas visitas veterinarias.
- H8 Ver totales: actualización del número de visitas y la facturación.

## Arquitectura

El proyecto sigue el patrón MVC y una arquitectura de tres capas:

- Controller: gestión de eventos e interacción con las vistas.
- Service: lógica de negocio, validaciones y cálculos.
- DAO: acceso y modificación de los datos en memoria.
- Models: representación de las mascotas y sus visitas.

## Estructura del proyecto

```text
src/main/
├── java/
│   ├── org.example.examencirointerfacesclinica/
│   │   ├── controllers/
│   │   │   ├── MainController.java
│   │   │   ├── AltaController.java
│   │   │   └── FichaController.java
│   │   ├── DAO/
│   │   │   └── MascotaDAO.java
│   │   ├── models/
│   │   │   ├── Mascota.java
│   │   │   └── Visita.java
│   │   ├── service/
│   │   │   └── MascotaService.java
│   │   ├── App.java
│   │   └── Navigation.java
│   └── module-info.java
└── resources/
    ├── main.fxml
    ├── alta.fxml
    ├── ficha.fxml
    ├── estilos.css
    └── logo.png
```

## Ventanas

La aplicación dispone de tres ventanas:

- Ventana principal: listado, búsqueda, eliminación y resumen.
- Ventana de alta: formulario de registro de mascotas.
- Ventana de ficha: datos de la mascota, historial y registro de visitas.

## Manual de estilo

Las tres ventanas comparten una hoja de estilos CSS.

- Color principal: verde (#2E7D6B).
- Color secundario: naranja (#F28C28).
- Tipografía: Arial.
- Títulos: 22 pt en negrita.
- Subtítulos: 16 pt.
- Texto general: 14 pt.
- Logo corporativo de Clínica Huellas.

## Almacenamiento de datos

La aplicación no utiliza bases de datos ni ficheros para almacenar
información.

Los datos se mantienen en memoria durante la ejecución. Al iniciar
la aplicación se cargan seis mascotas de ejemplo de tres especies
diferentes, algunas con visitas registradas.

Todos los cambios se pierden al cerrar la aplicación.

## Instrucciones de ejecución

1. Abrir el proyecto con IntelliJ IDEA.
2. Configurar el JDK 27.
3. Cargar las dependencias de Maven.
4. Ejecutar la clase App.java.

## Autor

Ciro Álvarez Garrido 2º DAM
