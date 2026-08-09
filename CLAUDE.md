# FP - market-cli

Workspace de código del curso **Fundamentos de Programación** (FP) en el
repositorio `market-cli` (UPeU, 2026-2). A diferencia de LP2, este repo no
es un monorepo con varias asignaturas: todo lo que hay bajo la raíz
pertenece a FP. Este archivo aplica a todo `market-cli/`.

## Ambientes

FP no tiene el concepto de "ambientes" (local/producción) que sí tiene
LP2. No hay `.env`, no hay `application-*.yml`, no hay contenedores ni
base de datos externa: ambas implementaciones son scripts de consola de un
solo archivo que corren directo con el intérprete/compilador instalado en
la máquina del estudiante:

- **Python 3** (cualquier 3.x reciente; no se fija una versión de
  desarrollo — `.github/workflows/deploy.yml` usa 3.12, pero solo para
  *publicar* la documentación con MkDocs, no para ejecutar el CLI) para
  `pymarket-cli-final/app.py`.
- **Java 21+** para `market-cli-final/App.java` (ver la sección 3.1 de
  `docs/S01_Algoritmos_Datos.md`, o `docs/graalvm21_instalacion.md` para
  compilarlo como ejecutable nativo, opcional).

La persistencia es un archivo CSV plano en `data/`, no una base de datos:
al guardar se reemplaza una **instantánea completa** del archivo, nunca
CRUD directo sobre el CSV (mismo criterio que el sílabo fija para S10).

## Dónde está cada cosa

- **Código de referencia** (dos implementaciones paralelas del mismo caso
  "gestión de productos e inventario básico" — ver la sección siguiente
  sobre cómo se relacionan):
  - `market-cli-final/App.java` — 559 líneas en un solo archivo, clase
    `App` con métodos `static`. Ya viene compilado en el repo
    (`App.class`, `App$Producto.class`, `App$Movimiento.class`,
    `App$ResumenCategoria.class`), pero no hay `pom.xml` ni
    `build.gradle`: se compila y corre directo con `javac`/`java`, sin
    build tool.
  - `market-cli-final/data/productos.csv` y `data/movimientos.csv` —
    contienen **solo encabezados** (`codigo,nombre,categoria,precio,stock`
    y `fecha,codigo,tipo,cantidad`), sin filas de datos. Son la plantilla
    vacía que el programa espera encontrar/crear al arrancar, no un
    dataset de ejemplo cargado.
  - `pymarket-cli-final/app.py` — 405 líneas en un solo archivo, funciones
    top-level (sin clases), estado en memoria como listas de `dict`
    (`productos: list[dict]`, `movimientos: list[dict]`). Todavía no
    existe una carpeta `data/` en el repo para este proyecto (el programa
    la usa/crea en runtime); las rutas están hardcodeadas igual que en la
    versión Java (`Path("data") / "productos.csv"`).
  - Ninguna de las dos tiene suite de pruebas automatizada (no hay JUnit
    ni un `pytest`/`unittest` de proyecto — solo el `assert`/`unittest`
    puntual que el sílabo pide como ejercicio en S4) ni linter
    configurado. Ver "Verificación" en el skill `fp-sesion`.
- **Documentación** (sílabo, guías de sesión, proyecto sello): todo bajo
  `docs/` en la raíz (no hay `docs/fp/` porque este repo es solo de FP):
  - `docs/silabo_fp_2026_2.md` — sílabo oficial vigente (no editar salvo
    pedido explícito). También existen `docs/silabo_fp_2026_1.md` (ciclo
    anterior) y `docs/silabo_fp_2026_2_respaldo_20260721.md` (respaldo
    anterior del mismo sílabo 2026-2) — no confundirlos con el vigente.
  - `docs/S00_Guia_algoritmo_a_codigo.ipynb` y `docs/S01_*.ipynb` ...
    `docs/S16_*.ipynb` — guía de cada sesión, **como notebook Jupyter**,
    no como `.md` (diferencia clave frente a LP2, que usa
    `docs/lp2/sesiones/S0X_*.md`). No existe una carpeta `sesiones/`: los
    notebooks están sueltos directo en `docs/`.
  - `docs/index.md` — resumen de unidades y sesiones con tabla de
    evidencia por sesión (el equivalente más cercano al `index.md` de
    LP2, aunque menos granular: no detalla endpoint/entidad porque U1/U2
    no tienen código de referencia en este repo — ver más abajo).
  - `docs/productos.md` — qué producto/evidencia corresponde a cada
    unidad y qué carpeta de código (si la hay) lo respalda.
  - `docs/proyecto-sello/index.md` — brief, cronograma, rúbrica y guion de
    sustentación del Proyecto Sello (el producto de la Unidad III).
  - `docs/graalvm21_instalacion.md` — instalación opcional de GraalVM para
    compilar el producto final como ejecutable nativo (la instalación de
    Java 21 en sí vive en la sección 3.1 de `docs/S01_Algoritmos_Datos.md`).
  - **No existen** `docs/adr/` ni `docs/plan-trabajo.md` en FP: no hay
    decisiones de arquitectura registradas como ADR ni una hoja de ruta
    viva con estado de avance por sesión (ver "Fuera de alcance").
- **Publicación**: `mkdocs.yml` define la navegación del libro digital;
  `.github/workflows/deploy.yml` corre `mkdocs gh-deploy --force` en cada
  push a `main` (instala `mkdocs`, `mkdocs-material`, `mkdocs-jupyter`,
  `pymdown-extensions` con Python 3.12 — es el build de la documentación,
  no del CLI).
- **Skills**: `.claude/skills/` (`fp-sesion`, scoped a este repo — no hay
  subcarpetas por asignatura porque `market-cli` no es un monorepo).

## Relación entre `market-cli-final` y `pymarket-cli-final`

No son alternativas equivalentes entre las que el estudiante elige, ni es
"la solución de un estudiante": **ambas son implementaciones de
referencia del docente** del mismo caso institucional (gestión de
productos e inventario básico), con roles explícitamente distintos y
documentados de forma consistente en tres lugares (`README.md` raíz,
`docs/index.md`, `docs/productos.md`):

- **`pymarket-cli-final` (Python) es la implementación vigente.** Respalda
  el Proyecto Sello tal como se enseña hoy (2026-2): las 16
  guías de sesión (`docs/S01...S16*.ipynb`) están escritas en Python 3, y
  `docs/productos.md` la cita como evidencia de la Unidad III.
- **`market-cli-final` (Java 21) es material reservado para una
  transición futura**, todavía no activa: el propio `README.md` raíz dice
  que "la adaptación a Java 21 se realizará posteriormente", y
  `docs/productos.md` la describe literalmente como "futura transición en
  `market-cli-final`". Existe hoy como ancla de esa migración (junto con
  `docs/Anexo_Transicion_Java_21.ipynb` y las guías de instalación de
  Java), no como el material que la cohorte actual debe seguir.
- Ninguna de las dos es "lo que el estudiante debe entregar" en su propio
  Proyecto Sello: el sílabo aclara que "el ejemplo institucional trabaja
  con productos e inventario básico, pero cada equipo puede resolver otro
  problema real y acotado" (`docs/productos.md`). Son el ejemplo de
  referencia contra el que se compara alcance y estructura, no una
  plantilla para clonar.

Consecuencia práctica: si se pide "avanza FP" sin más contexto, se avanza
`pymarket-cli-final` (la vigente), nunca `market-cli-final`, salvo que se
pida explícitamente trabajar la transición a Java.

## Arquitectura y convenciones de código

Ambas implementaciones comparten la misma forma, no un framework:

- Un solo archivo (`App.java` / `app.py`), sin paquetes ni módulos
  internos, sin capas tipo controller/service/repository (no aplica: es
  un CLI de consola con menú numerado dentro de un `while`, sin
  framework).
- Estado en memoria como colecciones simples: en Java, `List<Producto>` /
  `List<Movimiento>` con clases `Producto`/`Movimiento` y `HashMap` +
  matriz para índices y resúmenes por categoría; en Python, `list[dict]`
  con `dict` en vez de `HashMap` y listas anidadas en vez de matriz —
  mismo rol conceptual, vocabulario propio de cada lenguaje.
- Persistencia manual a CSV (`java.nio.file` en Java, módulo `csv` en
  Python), sin ORM: se carga todo a memoria al iniciar
  (`cargarDatos`/función equivalente) y se reemplaza el archivo completo
  al guardar (`guardarDatos`) — nunca CRUD directo sobre el CSV.
- Nombres de función/método en español: snake_case en Python
  (`registrar_producto`, `leer_entero`) y camelCase en Java
  (`registrarProducto`, `leerTexto`), reflejando el mismo menú numerado
  1-13 en ambas versiones.
- Sin pruebas automatizadas de proyecto ni CI que las ejecute (el
  `deploy.yml` solo publica documentación, no compila ni corre el CLI).

## Cómo avanzar sesión a sesión

A diferencia de LP2, este repo **no contiene código de referencia para
todas las sesiones**: `docs/productos.md` es explícito en que "los
portafolios de las unidades I y II... no tienen una aplicación de
referencia independiente dentro del repositorio" — ese trabajo vive en
las entregas del estudiante, fuera de `market-cli`. Solo la Unidad III
(S12-S16, Proyecto Sello) tiene código real en este repo, y ya está en
estado "final": no hay checkpoints S12/S13/S14 separados dentro de
`market-cli-final`/`pymarket-cli-final`, es un único archivo consolidado
por implementación.

1. Usar el skill `fp-sesion` (o seguir su procedimiento a mano): confirmar
   primero que la sesión pedida cae en S12-S16 (única franja con código
   en este repo). Para S1-S11 no hay incremento de código que hacer aquí
   — remitir al portafolio del estudiante, fuera de este repo.
2. Leer el alcance de esa sesión en `docs/proyecto-sello/index.md` (tabla
   "Alineamiento por sesiones de la Unidad III") y en `docs/index.md` /
   `docs/productos.md` para el detalle de unidad.
3. Decidir explícitamente sobre cuál de las dos implementaciones se
   trabaja (por defecto `pymarket-cli-final`, la vigente — ver sección
   anterior) y leer el archivo completo antes de tocarlo: son 400-560
   líneas en un solo archivo, sin forma de ver "solo lo de una sesión"
   por separado.
4. Verificar ejecutando el programa manualmente — no hay test
   automatizado que lo haga (ver skill `fp-sesion`, sección
   Verificación).
5. No existe `docs/plan-trabajo.md` en FP: si se quiere registrar estado
   de avance por sesión, decirlo explícitamente antes de crear ese
   archivo — no asumir que debe existir solo porque existe en LP2.

## Fuera de alcance salvo pedido explícito

- No modificar `docs/S0X_*.ipynb`, `docs/proyecto-sello/index.md`,
  `docs/productos.md` ni los sílabos (`docs/silabo_fp_2026_1.md`,
  `docs/silabo_fp_2026_2.md`) — son contenido pedagógico publicado del
  curso, igual que en LP2.
- No adelantar alcance de sesiones futuras (p. ej. no meter árboles/grafos
  de S14 en un pedido de S12).
- No convertir `market-cli-final` (Java) en el foco de trabajo activo sin
  que se pida explícitamente la transición — la implementación vigente es
  `pymarket-cli-final` (Python).
- No crear `docs/adr/` ni `docs/plan-trabajo.md` "porque LP2 los tiene":
  FP hoy no usa ese patrón; proponerlo es válido, pero no crearlo por
  iniciativa propia sin pedido explícito.
