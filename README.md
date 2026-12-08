# Fundamentos de Programación

Material del curso de Fundamentos de Programación 2026-2 de la Universidad Peruana Unión.

## Implementación vigente

El curso se implementa en **Java 21**. El sílabo mantiene los temas independientes del lenguaje. Las guías de sesión se publican como páginas `.md` en `docs/sesiones/`; por ahora están migradas **S1** y **S2**. Los cuadernos en Python de S3 a S16 (`docs/S03_*.ipynb` … `docs/S16_*.ipynb`) se publican en el menú, marcados "(Python)", como referencia hasta reescribir cada sesión en Java (ver `docs/plan-trabajo.md`).

## Estructura

```text
market-cli/
  docs/              Sílabo, guías de sesión, anexos y proyecto sello
    sesiones/        Guías en Java 21 (S01, S02, ...)
  sesiones/          Código resultante de cada guía (S01/, ...)
  market-cli-final/  Referencia Java del producto final (Proyecto Sello)
  mkdocs.yml         Navegación del libro digital
```

## Productos del curso

- **Unidad I:** portafolio de algoritmos, programación secuencial y condicional, funciones y TDD introductorio.
- **Unidad II:** portafolio de ciclos, arreglos, operaciones algorítmicas, CRUD en memoria, refactorización e instantánea de datos.
- **Unidad III:** Proyecto Sello con estructuras estáticas y dinámicas, integración y sustentación.

Los portafolios de U1 y U2 se desarrollan en las guías y entregas del estudiante; no son versiones previas del Proyecto Sello.

## Ejecutar el código de una sesión

```bash
cd sesiones/S01
javac HolaMundo.java
java HolaMundo
```

## Ejecutar el producto final de referencia

```bash
cd market-cli-final
javac App.java
java App
```

La documentación se publica con MkDocs a partir de [docs/index.md](docs/index.md).
