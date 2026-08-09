# Plan de trabajo FP

Este documento es el rastreador vivo de avance de las guías de sesión de FP
(`market-cli/docs/`). Se actualiza sesión a sesión; no confundir con el
sílabo (contenido oficial del curso, en `silabo_fp_2026_2.md`).

## Estado actual

- **Formato**: el curso migra de cuadernos Jupyter en Python 3 a guías en
  **Java 21**, escritas como `.md` con la misma estructura de sección
  (Introducción / Explica / Aplica / Crea / Cierre evaluativo) usada en LP2.
- **S1 y S2**: migradas a Java 21. S1 vive en `sesiones/S01_Algoritmos_Datos.md`
  (única sesión publicada en el menú, por el reinicio del repo — ver
  `README.md`/conversación); S2 (`S02_Programacion_Secuencial.md`) sigue
  escrita y correcta, pero por ahora fuera de `sesiones/` y sin publicar en
  `mkdocs.yml`.
- **Anexo "Guía algoritmo a código"**: migrado a Java 21. Ver
  `S00_Guia_algoritmo_a_codigo.md`.
- **S3 en adelante**: pendiente. Los cuadernos `.ipynb` en Python que ya
  existían (`S03_*.ipynb` … `S16_*.ipynb`) se conservan sin publicar en la
  navegación — no se borraron a propósito, quedan como referencia del
  alcance y los ejercicios de cada sesión al momento de reescribirlos en
  Java.
- **Código de referencia del Proyecto Sello** (`market-cli-final/App.java` y
  `pymarket-cli-final/app.py`): ambas implementaciones ya existen completas
  en el repositorio; su relación (cuál es la vigente) no cambia por este
  plan — ver `CLAUDE.md`.

## Cómo se continúa

Cada sesión se migra siguiendo este procedimiento:

1. Leer el alcance oficial de la sesión en `silabo_fp_2026_2.md` (fila de
   esa sesión en la unidad correspondiente) y en `index.md`.
2. Leer el cuaderno `.ipynb` original de esa sesión como referencia de los
   ejercicios y la progresión pedagógica (no como fuente de verdad del
   lenguaje: los ejemplos se reescriben en Java 21, no se traducen literal).
3. Usar `sesiones/S01_Algoritmos_Datos.md` como plantilla estructural y de
   profundidad (secciones, formato de tiempos, rúbrica), adaptando el
   contenido técnico a lo que corresponde a esa sesión.
4. Publicar el `.md` resultante en `mkdocs.yml`, dentro de la unidad que
   corresponda, y retirar el `.ipynb` equivalente de la navegación (el
   archivo `.ipynb` se conserva en `docs/` hasta terminar toda la unidad).

## Hoja de ruta

| Sesión | Foco | Estado |
|---|---|---|
| S1 | Algoritmos, pseudocódigo, modelo EPS, variables y tipos de datos | Hecho (Java 21) |
| S2 | Programación secuencial | Hecho (Java 21) |
| S3 | Programación condicional | Pendiente |
| S4 | Funciones y Desarrollo Guiado por Pruebas | Pendiente |
| S5 | Evaluación de la Unidad I | Pendiente |
| S6 | Estructuras repetitivas definidas | Pendiente |
| S7 | Estructuras repetitivas condicionales | Pendiente |
| S8 | Ciclos anidados, recursividad y procesamiento acumulativo | Pendiente |
| S9 | Operaciones con arreglos | Pendiente |
| S10 | Refactorización, optimización y persistencia básica | Pendiente |
| S11 | Evaluación de la Unidad II | Pendiente |
| S12 | Estructuras de datos estáticas — inicio del Proyecto Sello | Pendiente |
| S13 | Estructuras de datos dinámicas lineales | Pendiente |
| S14 | Árboles y grafos | Pendiente |
| S15 | Sustentación del Proyecto Sello | Pendiente |
| S16 | Evaluación final individual | Pendiente |
