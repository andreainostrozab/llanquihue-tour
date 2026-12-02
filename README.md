# LlanquihueTourApp

## Autora
- **Nombre:** Andrea Inostroza Bascuñán
- **Carrera:** Analista Programador Computacional

## Descripción
Programa en Java que almacena distintos tipos de servicios turísticos en una colección `List<ServicioTuristico>`. La clase `GestorServicios` crea y devuelve la colección, `Main` la recorre con `for-each` y muestra la información mediante `mostrarInformacion()`, sobrescrito en cada subclase para mostrar sus datos específicos mediante polimorfismo.

## Estructura del proyecto
- `src/model`: clase base `ServicioTuristico` y sus subclases.
- `src/data`: clase `GestorServicios`, que crea y devuelve la colección polimórfica de servicios turísticos.
- `src/ui`: clase `Main`, que recibe la colección, la recorre y muestra los servicios. Inicia el programa.
- `README.md`: descripción e instrucciones del proyecto.

## Cómo ejecutar la clase Main
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `src/ui/Main.java`.
3. Ejecutar el método `main` con el botón verde del IDE.

---

**Repositorio de GitHub:** https://github.com/andreainostrozab/llanquihue-tour

**Fecha de entrega:** 07/12/2026