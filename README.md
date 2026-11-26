# Metodología de Sistemas II - Trabajo Práctico Integrador (segunda parte)

UTN Avellaneda - Tecnicatura Universitaria en Programación - División 141

Implementación en **Java** de los ejercicios de patrones de diseño y refactoring del segundo parcial.
Los diagramas de clases están hechos con **PlantUML** (carpeta `diagramas/`, fuente `.puml` y exportación `.png`).

| Carpeta | Ejercicio | Patrón |
|---|---|---|
| `ej1-banco` | Gestión de transacciones bancarias | Strategy |
| `ej2-hotel` | Pago de reservas con distintos medios | Adapter |
| `ej3-videojuego` | Combates de Mago y Guerrero | Template Method |
| `ej4-sensores` | Monitoreo ambiental con paneles | Observer |
| `ej5-gremios` | Gremios y gestor central de héroes | Factory Method + Singleton + Facade |
| `refactoring/original` | Código original del enunciado (no compila, se deja como referencia) | - |
| `refactoring/corregido` | Código refactorizado | Replace Conditional with Polymorphism (Strategy) |

## Cómo ejecutar

Requiere JDK 17 o superior. Desde la raíz del repositorio, por ejemplo para el ejercicio 1:

```bash
javac -encoding UTF-8 -d out/ej1 ej1-banco/src/*.java
java -cp out/ej1 Main
```

Cambiando la carpeta se ejecuta cualquiera de los otros ejercicios (`ej2-hotel`, `ej3-videojuego`, `ej4-sensores`, `ej5-gremios`, `refactoring/corregido`).

## Diagramas

Para regenerar las imágenes:

```bash
cd diagramas
java -jar plantuml.jar -charset UTF-8 -tpng *.puml
```
