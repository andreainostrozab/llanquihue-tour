# LlanquihueTourApp

## Autora
- **Nombre:** Andrea Inostroza Bascuñán
- **Carrera:** Analista Programador Computacional

## Descripción
Aplicación Java para registrar guías turísticos, vehículos y colaboradores externos. Las clases `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno` heredan de `RecursoAgencia` e implementan la interfaz `Registrable`, que exige definir el método `mostrarResumen()`. `GestorEntidades` almacena estas entidades en una colección `ArrayList<Registrable>`, la recorre y utiliza `instanceof` para contar cada tipo y generar un resumen. La interfaz gráfica, creada con `JOptionPane`, permite ingresar entidades y visualizar el resumen.

## Estructura del proyecto
- `src/model`: interfaz `Registrable`, clase base `RecursoAgencia` y las clases `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno`. Clase base `ServicioTuristico` y sus subclases `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`.
- `src/data`: clases `GestorEntidades` y `GestorServicios`.
- `src/ui`: clase `Main`, que permite registrar entidades y mostrar el resumen mediante ventanas.
- `README.md`: descripción e instrucciones del proyecto.

## Cómo ejecutar la clase Main
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `src/ui/Main.java`.
3. Ejecutar el método `main` con el botón verde del IDE.
4. En el menú, elegir una entidad para registrar y completar los datos solicitados.
5. Seleccionar Mostrar resumen para ver los registros y los totales. 
6. Elegir Salir para cerrar el programa.

---

**Repositorio de GitHub:** https://github.com/andreainostrozab/llanquihue-tour

**Fecha de entrega:** 12/12/2026