# LlanquihueTourApp

## Autora
- **Nombre:** Andrea Inostroza Bascuñán
- **Carrera:** Analista Programador Computacional

## Descripción

Aplicación Java para gestionar guías turísticos, vehículos y colaboradores externos de Llanquihue Tour. Las entidades comparten la clase base `RecursoAgencia` y la interfaz `Registrable`. `GestorEntidades` carga registros desde `resources/entidades.txt`, los almacena en una lista y permite mostrar un resumen y buscar guías por especialidad. Cada guía contiene un objeto `Direccion`, aplicando composición. El sistema también valida que el ID no esté vacío mediante `IdInvalidoException`.


## Estructura del proyecto

- `src/model`: interfaz `Registrable`, clase base `RecursoAgencia`, clases `GuiaTuristico`, `Vehiculo`, `ColaboradorExterno` y `Direccion`.
- `src/data`: clase `GestorEntidades`, que carga y administra las entidades.
- `src/ui`: clase `Main`, que presenta las opciones del programa mediante ventanas.
- `src/util`: excepción personalizada `IdInvalidoException`.
- `resources/entidades.txt`: registros iniciales de guías, vehículos y colaboradores.

El proyecto conserva además clases de ejercicios anteriores sobre servicios turísticos.

## Cómo ejecutar la clase Main
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `src/ui/Main.java`.
3. Ejecutar el método `main` con el botón verde del IDE.
4. Usar el menú para registrar entidades, mostrar el resumen o buscar guías por especialidad.
5. Elegir Salir para cerrar el programa.

---

**Repositorio de GitHub:**
```bash
https://github.com/andreainostrozab/llanquihue-tour
```

**Fecha de entrega:** 20/12/2026