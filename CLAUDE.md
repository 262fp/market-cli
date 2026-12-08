# FP - market-cli

Repositorio del curso **Fundamentos de Programación** (FP), UPeU 2026-2.
No es un monorepo: todo lo que hay bajo la raíz pertenece a FP.

## Lenguaje y ambientes

- El curso se implementa en **Java 21**. Las guías anteriores en Python 3
  se están migrando sesión a sesión (ver `docs/plan-trabajo.md`).
- No hay ambientes (local/producción), contenedores, base de datos ni
  build tool (Maven/Gradle): todo se compila y corre con `javac`/`java`.
- `.github/workflows/deploy.yml` solo publica la documentación con MkDocs
  (Python 3.12, `mkdocs-material`, `mkdocs-jupyter`, `pymdown-extensions`);
  no compila ni ejecuta el código del curso.

## Dónde está cada cosa

- `docs/silabo_fp_2026_2.md`: sílabo vigente (no editar salvo pedido
  explícito). `silabo_fp_2026_1.md` es el ciclo anterior y
  `silabo_fp_2026_2_respaldo_20260721.md` un respaldo; no confundirlos.
- `docs/sesiones/S0X_*.md`: guías de sesión ya migradas a Java 21 (hoy S01
  y S02), publicadas en la navegación de `mkdocs.yml` dentro de su unidad.
- `docs/S03_*.ipynb` … `docs/S16_*.ipynb`: cuadernos en Python de la
  versión anterior. Se publican en el menú marcados "(Python)" como
  referencia del alcance y los ejercicios; no se traducen literal al migrar.
- `docs/plan-trabajo.md`: rastreador vivo de la migración (estado por
  sesión y procedimiento). Actualizarlo al terminar cada sesión.
- `docs/index.md`: resumen de unidades y sesiones con evidencia por sesión.
- `docs/productos.md`: producto de cada unidad.
- `docs/proyecto-sello/index.md`: brief, cronograma y rúbrica del Proyecto
  Sello (producto de la Unidad III).
- Anexos: `docs/S00_Guia_algoritmo_a_codigo.md` (ya en Java) y
  `docs/graalvm21_instalacion.md` (ejecutable nativo, opcional).
- `sesiones/S0X/`: código resultante de seguir cada guía, con su
  `README.md` (archivos, cómo compilar y salida esperada).
- `market-cli-final/App.java`: implementación de referencia del Proyecto
  Sello (gestión de productos e inventario básico), un solo archivo con
  métodos `static`, menú numerado y persistencia en CSV bajo `data/`.
  Los `.class` y `data/` están en `.gitignore`.
- `overrides/main.html`: ajusta el `<title>` de las páginas del sitio.
- `.claude/skills/fp-sesion`: skill del repo.

## Cómo migrar una sesión

1. Leer el alcance de la sesión en `docs/silabo_fp_2026_2.md` y
   `docs/index.md`.
2. Leer el cuaderno `.ipynb` de esa sesión como referencia de ejercicios y
   progresión, reescribiendo los ejemplos en Java 21.
3. Usar `docs/sesiones/S01_Algoritmos_Datos.md` como plantilla de
   estructura y profundidad.
4. Si la sesión tiene código, dejarlo en `sesiones/S0X/` con su README y
   verificar que compila y produce la salida que indica la guía.
5. Publicar la guía en `mkdocs.yml` dentro de su unidad y marcarla como
   hecha en `docs/plan-trabajo.md`.

## Convenciones de código

- Un archivo por programa, sin paquetes ni frameworks; solo la biblioteca
  estándar de Java.
- Nombres en español y en camelCase (`registrarProducto`, `leerTexto`).
- Persistencia como instantánea completa: cargar todo a memoria al
  iniciar y reemplazar el CSV completo al guardar, nunca CRUD directo
  sobre el archivo.
- No adelantar alcance de sesiones futuras (p. ej. no usar arreglos antes
  de S6 ni árboles/grafos fuera de S14).

## Fuera de alcance salvo pedido explícito

- Modificar los sílabos o `docs/proyecto-sello/index.md`.
- Borrar los cuadernos `.ipynb`: se retiran recién al terminar de migrar
  toda su unidad.
