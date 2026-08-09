---
name: fp-sesion
description: Implementa el incremento de código de una sesión de FP (Unidad III, S12 a S16) sobre las implementaciones de referencia de market-cli (pymarket-cli-final en Python, la vigente, o market-cli-final en Java, reservada para la transición futura). Usar cuando se pida "avanza la sesión SXX de FP", "implementa S1X" o "continúa con la siguiente sesión de FP".
---

# Sesión de FP (market-cli)

Este skill implementa **una sola sesión** del curso FP sobre el código de
`market-cli-final` o `pymarket-cli-final` (raíz de este repo). No mezcla el
trabajo de dos sesiones ni adelanta alcance de sesiones futuras.

A diferencia de LP2 (donde el skill hermano `lp2-sesion` construye
incrementos sesión a sesión sobre un backend que crece), en FP el código de
este repo **ya está en estado "final"**: `App.java`/`app.py` son un único
archivo consolidado que representa el producto completo de la Unidad III,
no un checkpoint por sesión. "Avanzar una sesión" aquí significa modificar
o extender ese archivo consolidado según el alcance que le corresponde a
esa sesión concreta, no crear una carpeta nueva por sesión.

## Antes de escribir código

1. Confirma que la sesión pedida cae en **S12-S16** (Unidad III, Proyecto
   Sello). Las sesiones S1-S11 (Unidades I y II) no tienen código de
   referencia en este repo — ver `docs/productos.md`: esos portafolios se
   evidencian en las entregas del estudiante, fuera de `market-cli`. Si te
   piden avanzar S1-S11, dilo explícitamente en vez de inventar código
   dentro de `market-cli-final`/`pymarket-cli-final`.
2. Decide sobre cuál implementación trabajar:
   - Por defecto, **`pymarket-cli-final`** (Python) — es la vigente (ver
     `../../../CLAUDE.md`, sección "Relación entre `market-cli-final` y
     `pymarket-cli-final`").
   - Solo trabaja `market-cli-final` (Java) si se pide explícitamente la
     transición a Java; no la actualices "en espejo" por defecto cada vez
     que cambias la versión Python.
3. Lee el alcance de la sesión en `docs/proyecto-sello/index.md` (tabla
   "Alineamiento por sesiones de la Unidad III" y sección "5. Producto
   Final" con la lista mínima de capacidades) y complementa con
   `docs/index.md` y `docs/productos.md` para el detalle de unidad.
4. Lee **completo** el archivo que vas a tocar
   (`pymarket-cli-final/app.py` o `market-cli-final/App.java`) antes de
   editar: son 400-560 líneas en un solo archivo sin capas ni módulos, así
   que no hay forma de ver "solo la parte de una sesión" por separado —
   necesitas el contexto completo para no romper el menú ni las funciones
   ya existentes.

## Reglas al implementar

- Implementa **solo el incremento de la sesión pedida**, ni más ni menos.
  Ejemplo: si la sesión es S12 (estructuras estáticas), no adelantes pilas
  o colas de S13 ni árboles/grafos de S14.
- Respeta la forma ya presente en el archivo: funciones top-level en
  español, `snake_case` en Python (`registrar_producto`, `leer_entero`) o
  `camelCase` en Java (`registrarProducto`, `leerTexto`); sin clases de
  dominio adicionales en Python (usa `dict`), con clases simples
  (`Producto`, `Movimiento`) en Java.
- No introduzcas un framework, ORM, base de datos externa ni build tool
  (Maven/Gradle/`requirements.txt`) que no exista ya — ambas
  implementaciones son deliberadamente de un solo archivo, sin
  dependencias externas más allá de la biblioteca estándar de cada
  lenguaje.
- La persistencia sigue el patrón de instantánea completa: cargar todo a
  memoria al iniciar, reemplazar el CSV completo al guardar. No conviertas
  eso en operaciones incrementales sobre el archivo.
- No pre-crees carpetas de datos ni reportes "por si acaso" para sesiones
  futuras; créalas solo cuando la sesión concreta las necesite (p. ej.
  `reportes/` ya existe como concepto en ambos README pero solo se genera
  en runtime).
- No repliques automáticamente un cambio de `pymarket-cli-final` en
  `market-cli-final` (o viceversa) salvo que te lo pidan: son
  implementaciones de referencia independientes, no un espejo
  sincronizado.

## Verificación

El onboarding completo (prerrequisitos, cómo ejecutar, cómo verificar,
flujo de demo) vive en el `README.md` de cada carpeta — léelo antes de
verificar, no lo repitas de memoria:

- `../../../pymarket-cli-final/README.md` (la vigente, Python).
- `../../../market-cli-final/README.md` (reservada para la transición a
  Java, no activa).

Ninguna de las dos implementaciones tiene suite de pruebas automatizada
ni build tool configurado, así que ambos README describen la misma
lógica de verificación manual: recorrer el flujo de demo de punta a
punta y también los casos inválidos (entrada vacía, código duplicado,
stock insuficiente, etc.), luego confirmar que la instantánea persiste
tras cerrar y reabrir el programa.

Si la sesión agrega una validación o regla de negocio nueva, verifica
específicamente ese caso inválido nuevo, además del flujo general del
README.

## Al terminar

Resume en 3-5 líneas: qué implementación se tocó (Python/Java), qué
opciones del menú o funciones quedaron nuevas o modificadas, qué se
verificó manualmente y qué queda pendiente para la siguiente sesión (S12
a S16).
