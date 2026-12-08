# market-cli-final

Producto final Java del curso de Fundamentos de Programacion.

> **Material reservado para la transicion futura a Java, todavia no
> activo.** La implementacion vigente que respalda el Proyecto
> Sello tal como se ensena hoy es `pymarket-cli-final`
> (Python) — ver el `README.md` raiz de `market-cli/`. Las 16 guias de
> sesion (`docs/S01...S16*.ipynb`) estan escritas en Python 3, no en
> Java: este codigo no esta alineado a las guias vigentes y no debe
> tratarse como el material que la cohorte actual debe seguir, salvo
> que se pida explicitamente trabajar la transicion a Java.

Esta version consolida U1 y U2 e incorpora procesamiento algoritmico avanzado con mapas, matrices, reportes y exportacion simple a archivos.

## Producto final

Aplicacion CLI completa para la gestion de inventario basico con productos, movimientos, persistencia, consultas y reportes.

## Capacidades incluidas

- CRUD persistente de productos.
- Registro de movimientos de entrada y salida de stock.
- Validaciones de datos y reglas de negocio.
- Busqueda y ordenacion.
- `HashMap` para indices y agregaciones por categoria.
- Matriz para resumen tabular de categorias.
- Reporte por terminal.
- Exportacion CSV.
- Reporte de texto imprimible.

## Prerrequisitos

- **JDK 21 o superior** (ver la sección 3.1 de `docs/sesiones/S01_Algoritmos_Datos.md`
  para instalarlo, o `docs/graalvm21_instalacion.md` para compilarlo como
  ejecutable nativo, opcional).
- No hay `pom.xml` ni `build.gradle`: se compila y corre directo con
  `javac`/`java`, sin build tool ni dependencias externas.

## Compilar y ejecutar

```bash
javac App.java
java App
```

Los `.class` ya versionados en el repo (`App.class`,
`App$Producto.class`, `App$Movimiento.class`,
`App$ResumenCategoria.class`) se regeneran al compilar; no hace falta
borrarlos a mano antes de recompilar.

Los datos se guardan en:

```text
data/productos.csv
data/movimientos.csv
reportes/reporte_inventario.txt
reportes/productos_exportados.csv
```

## Flujo sugerido de demo

1. Registrar productos.
2. Registrar entradas y salidas de stock.
3. Buscar y ordenar productos.
4. Mostrar consultas por categoria.
5. Generar reporte por terminal.
6. Exportar CSV y reporte de texto.
7. Cerrar y volver a ejecutar para comprobar persistencia.

## Como verificar

No hay suite de pruebas automatizada (no hay JUnit configurado en esta
carpeta). La primera verificacion es que `javac App.java` compile sin
errores de tipos/sintaxis; luego:

1. Ejecutar el "Flujo sugerido de demo" de arriba de punta a punta.
2. Probar tambien casos invalidos (entrada vacia, codigo duplicado,
   stock insuficiente, cantidad negativa, etc.).
3. Confirmar persistencia: cerrar el programa y volver a ejecutarlo para
   comprobar que `data/productos.csv` y `data/movimientos.csv` recargan
   la instantanea guardada.

Como este codigo no respalda ninguna sesion vigente, esta verificacion
solo aplica si alguien esta probando explicitamente la transicion a
Java — no forma parte de la evidencia esperada del Proyecto Sello
actual (esa evidencia se genera con `pymarket-cli-final`).
