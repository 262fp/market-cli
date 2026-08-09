# S1 - Algoritmos y Datos

## 1. Introducción

Tiempo: 1h 30min (40 min de contexto y propósito + 50 min de presentación del curso y del sílabo).

### 1.1 Contexto

Antes de escribir código hay que comprender el problema, identificar los datos necesarios y diseñar un algoritmo. Esta sesión instala Java 21, ejecuta el primer programa y construye las primeras fichas de datos (entidad, variables, tipos) usando el modelo Entrada-Proceso-Salida.

Al ser la primera sesión del curso, no hay trabajo de una sesión anterior que revisar; en su lugar, los 50 min adicionales de esta sección se usan para la presentación del curso y del sílabo (docente, evaluación, cronograma de unidades, Proyecto Sello como cierre del semestre). Desde S2, este mismo bloque de tiempo se dedica a revisar el trabajo autónomo de la sesión anterior.

### 1.2 Índice

1. Algoritmos y su estructura básica.
2. Representación de algoritmos: lenguaje natural, pseudocódigo, diagrama de flujo.
3. Datos, tipos de datos y variables en Java.
4. Constantes y metodología para resolver problemas.

### 1.3 Propósito de aprendizaje

Al concluir la clase, estarás en condiciones de:

- **Representar y desarrollar** algoritmos básicos que capturen, procesen y muestren datos, usando el modelo Entrada-Proceso-Salida, variables y tipos de datos correctos en Java 21.

### 1.4 Producto de sesión

Programa Java ejecutable que captura, procesa y muestra los datos estructurados de una entidad inicial (postulante o producto), usando variables con nombres y tipos adecuados, y una segunda versión con datos ingresados por teclado.

### 1.5 Metodología

| Fase | Actividades | Orientaciones | Material |
|---|---|---|---|
| Revisión previa individual | Instalar y verificar Java 21 LTS. | Trabajo individual, antes de clase; traer evidencia de `java --version` funcionando. | Guía de instalación Java 21 (3.1). |
| Clase presencial | Explicación guiada de conceptos (algoritmo, EPS, tipos de datos, variables) y desarrollo de los tres ejercicios guiados. | Trabajo individual en la propia laptop, siguiendo al docente paso a paso; consulta inmediata ante errores de compilación. | Enunciados de los ejercicios, editor de código, terminal. |
| Evaluación formativa | Verificación en clase de la compilación y ejecución de los tres programas; inicio de la plantilla de evidencia individual. | La evidencia se completa y sustenta de forma individual, fuera del aula, según los criterios mínimos de la sección 4.2. | Plantilla de evidencia individual (4.1), rúbrica de evaluación (5.4). |

### 1.6 Motivación de la sesión

#### 1.6.1 Caso: la primera ficha de un dato real

Cualquier programa que gestione información real —una persona, un producto, un préstamo— necesita antes que nada representar correctamente **un solo dato**: qué variables necesita, de qué tipo es cada una, y cómo se captura, procesa y muestra. Hoy construimos la ficha más simple posible de un dato del mundo real, con variables y tipos correctos.

Preguntas para los estudiantes:

1. ¿Por qué un programa necesita distinguir entre texto, número entero y número decimal?
2. ¿Qué diferencia hay entre escribir un valor directo en el código y pedirlo por teclado?
3. ¿Qué pasa si intentas sumar un número que en realidad quedó guardado como texto?
4. ¿Qué otro dato del mundo real, además de un postulante o un producto, podrías representar con variables?

### 1.7 Ubicación en el curso

- Unidad: U1 - Estructuras secuenciales y condicionales.
- Producto de unidad: Portafolio de Soluciones Algorítmicas: de la secuencia a la toma de decisiones.
- Producto del curso: Proyecto Sello - solución CLI funcional para un problema real y acotado (Unidad III).
- Avance del producto en esta sesión: primeras fichas de datos con variables y tipos correctos; base conceptual para todo el portafolio.

Roadmap del producto de la unidad:

```mermaid
flowchart TB
    S1["S1<br/>Algoritmos, EPS,<br/>variables y tipos"]
    S2["S2<br/>Programación<br/>secuencial"]
    S3["S3<br/>Programación<br/>condicional"]
    S4["S4<br/>Funciones y TDD"]
    S5["S5<br/>Evaluación U1"]

    S1 --> S2 --> S3 --> S4 --> S5

    classDef today fill:#ffe08a,stroke:#9a6b00,stroke-width:2px,color:#111;
    class S1 today;
```

## 2. Explica

Tiempo: 50 min.

### 2.1 Algoritmos

Un **algoritmo** es un conjunto ordenado y finito de pasos que permite resolver un problema.

**Características:**

- **Preciso:** cada instrucción debe ser clara.
- **Definido:** con la misma entrada produce el mismo resultado.
- **Finito:** termina después de una cantidad limitada de pasos.
- **Ordenado:** sigue una secuencia lógica.

**Error frecuente**: escribir pasos ambiguos ("procesar los datos") en vez de instrucciones concretas y verificables ("sumar numero1 y numero2").

### 2.2 Estructura básica: Entrada-Proceso-Salida

Todo algoritmo organiza la solución en tres partes:

```mermaid
flowchart LR
    E[/Entrada/] --> P[Proceso] --> S[/Salida/]
```

- **Entrada:** datos que recibe (escritos en el código o ingresados por teclado).
- **Proceso:** operaciones o transformaciones que realiza.
- **Salida:** resultado que muestra.

La Entrada tiene dos formas concretas en un programa: un valor **escrito directamente en el código** (queda fijo cada vez que se ejecuta) o un valor **pedido al usuario durante la ejecución** (cambia en cada corrida). Para pedir datos por teclado se usa la clase `Scanner` de la librería estándar (se ve en la práctica, sección 3.4). El Ejercicio 1 (3.5) trabaja con la primera forma; los Ejercicios 2 y 3 (3.6, 3.7), con la segunda.

### 2.3 Representación de algoritmos

Representar un algoritmo ayuda a ordenar la solución antes de programarla.

**Lenguaje natural:**

1. Leer dos números.
2. Sumar los números.
3. Mostrar el resultado.

**Pseudocódigo:**

```text
Inicio
Leer numero1
Leer numero2
suma <- numero1 + numero2
Escribir suma
Fin
```

**Diagrama de flujo:**

```mermaid
flowchart TD
inicio([Inicio]) --> entrada[/Leer dos numeros/]
entrada --> proceso[Sumar los numeros]
proceso --> salida[/Mostrar la suma/]
salida --> fin([Fin])
```

**Error frecuente**: saltar directo al código sin pasar por pseudocódigo — dificulta detectar errores de lógica antes de escribir Java.

### 2.4 Datos y tipos de datos en Java

Un dato es una representación de información que puede almacenarse y procesarse. En Java, el tipo se declara explícitamente y el compilador lo verifica antes de ejecutar el programa.

| Dato | Tipo Java | Ejemplos |
|---|---|---|
| Entero | `int` | `5`, `-10`, `200` |
| Real (decimal) | `double` | `3.14`, `25.8`, `-7.5` |
| Carácter | `char` | `'A'`, `'7'`, `'#'` |
| Cadena | `String` | `"Carlos"`, `"Lima"` |
| Lógico o booleano | `boolean` | `true`, `false` |

**Criterio de uso**: se elige el tipo según la información — `int` para cantidades enteras, `double` para montos o promedios, `String` para texto, `boolean` para condiciones.

**Error frecuente**: declarar todo como `String` (incluidos números) — impide operar aritméticamente sin convertir, y oculta errores que el compilador detectaría con el tipo correcto.

### 2.5 Variables y constantes

Una **variable** es un espacio de memoria identificado por un nombre, con un tipo fijo y un valor que puede cambiar. En Java se declara con el tipo antes del nombre:

```java
int edad;
double sueldo;
String nombre;

edad = 20;
sueldo = 1500.50;
nombre = "Juan";
```

O declarando y asignando en un solo paso:

```java
int edad = 20;
double sueldo = 1500.50;
String nombre = "Juan";
```

**Reglas para nombrar variables**: son adecuados nombres como `edad`, `promedio`, `totalVentas` y `notaFinal` (convención `camelCase` en Java: la primera palabra en minúscula y cada palabra siguiente inicia en mayúscula, sin espacios ni guiones). No son adecuados `1edad`, `total ventas` ni `@numero`.

Una **constante** es un valor que no debe cambiar durante la ejecución. En Java se declara con `final`, y por convención su nombre va en mayúsculas:

```java
final double PI = 3.1416;
final String INSTITUCION = "Universidad Peruana Unión";
```

**Error frecuente**: reasignar una variable declarada `final` — el compilador lo rechaza; si un valor cambia durante la ejecución, no debe ser `final`.

### 2.6 Metodología para resolver problemas

1. Comprender el problema: ¿qué se pide?
2. Identificar entradas: ¿qué datos necesito?
3. Diseñar el proceso: ¿qué operaciones o decisiones realizaré?
4. Definir salidas: ¿qué debe mostrar el programa?
5. Diseñar pruebas: ¿con qué casos comprobaré que funciona?
6. Escribir, compilar, ejecutar y corregir el código.

En cada ejercicio de este curso se aplican estos pasos antes de programar.

## 3. Aplica: actividad práctica guiada

Tiempo: 3h 20min (4 horas académicas de 50 min, en laboratorio).

Hoja de ruta de la sesión práctica:

- **3.1** Instalar y verificar Java 21 LTS.
- **3.2** Instalar VS Code (editor recomendado).
- **3.3** Compilar y ejecutar el primer programa.
- **3.4** Leer datos por teclado con `Scanner`.
- **3.5** Ejercicio 1: ficha de postulante con variables.
- **3.6** Ejercicio 2: ficha de producto con datos por teclado.
- **3.7** Ejercicio 3: código de postulante con formato exacto.

### 3.1 Instalar y verificar Java 21 LTS

**Producto del paso:** entorno de desarrollo configurado con Java 21.

Se recomienda Eclipse Temurin 21, una distribución OpenJDK de soporte
prolongado, instalada con el gestor de paquetes nativo de cada sistema
operativo (evita instaladores manuales y mantiene el JDK actualizable).

**Windows** — PowerShell como usuario normal:

```powershell
winget install --id EclipseAdoptium.Temurin.21.JDK --exact
```

**macOS** (Homebrew no viene preinstalado en ningún Mac; una vez instalado,
el comando de Temurin es el mismo para Intel y para Apple Silicon
M1/M2/M3/M4 — Homebrew detecta la arquitectura automáticamente):

```bash
# 1. Instalar Homebrew (si no lo tiene)
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"

# 2. Solo en Apple Silicon (M1/M2/M3/M4): agregar Homebrew al PATH.
#    Se instala en /opt/homebrew (no en /usr/local como en Intel), y el
#    propio instalador lo pide como paso obligatorio, no opcional.
echo 'eval "$(/opt/homebrew/bin/brew shellenv)"' >> ~/.zprofile
eval "$(/opt/homebrew/bin/brew shellenv)"

# 3. Instalar Temurin 21
brew install --cask temurin@21
```

**Linux (Ubuntu/Debian)** — repositorio oficial de Adoptium vía `apt`:

```bash
sudo apt install -y wget apt-transport-https gpg
wget -qO - https://packages.adoptium.net/artifactory/api/gpg/key/public | gpg --dearmor | sudo tee /etc/apt/trusted.gpg.d/adoptium.gpg > /dev/null
echo "deb https://packages.adoptium.net/artifactory/deb $(awk -F= '/^VERSION_CODENAME/{print$2}' /etc/os-release) main" | sudo tee /etc/apt/sources.list.d/adoptium.list
sudo apt update
sudo apt install -y temurin-21-jdk
```

**Linux (Fedora/RHEL)** — repositorio oficial de Adoptium vía `dnf`:

```bash
sudo tee /etc/yum.repos.d/adoptium.repo > /dev/null <<'EOF'
[Adoptium]
name=Adoptium
baseurl=https://packages.adoptium.net/artifactory/rpm/$(. /etc/os-release; echo $ID)/$releasever/$basearch
enabled=1
gpgcheck=1
gpgkey=https://packages.adoptium.net/artifactory/api/gpg/key/public
EOF
sudo dnf install -y temurin-21-jdk
```

Al finalizar, cierre y vuelva a abrir la terminal. Verifique la instalación:

```powershell
java --version
javac --version
```

Las dos comprobaciones deben mostrar Java 21.

Evidencia requerida:

```text
java --version  -> 21
javac --version -> 21
```

**Error frecuente**: si aparece una versión anterior (por ejemplo Java 17), hay otro JDK primero en el `Path`. En Windows: `where java` y `where javac` muestran cuál se está usando; configure `JAVA_HOME` con la ruta del JDK 21 y priorícelo en `Path`, luego abra una terminal nueva.

### 3.2 Instalar VS Code (editor recomendado)

**Producto del paso:** editor de código configurado con soporte de Java.

El curso usa **VS Code** como editor por defecto. No es obligatorio para la Unidad I —un editor de texto simple y la terminal alcanzan—, pero facilita el resto del curso.

**Windows** — PowerShell como usuario normal, con `winget` (viene instalado en Windows 10/11):

```powershell
winget install -e --id Microsoft.VisualStudioCode
```

**macOS** (con Homebrew, ya instalado en el paso 3.1):

```bash
brew install --cask visual-studio-code
```

**Linux (Ubuntu/Debian)** — con `snap` (viene instalado en Ubuntu):

```bash
sudo snap install --classic code
```

En cualquier sistema también puede descargarse el instalador desde <https://code.visualstudio.com/download>.

Al finalizar, instale la extensión de Java desde la terminal:

```bash
code --install-extension vscjava.vscode-java-pack
```

Verifique la instalación:

```bash
code --version
```

### 3.3 Compilar y ejecutar el primer programa

**Producto del paso:** confirmar que el ciclo escribir → compilar → ejecutar funciona, antes de sumarle variables y tipos de datos.

Java se **compila** primero (`javac`, genera un archivo `.class` con bytecode) y luego se **ejecuta** con la máquina virtual (`java`). El compilar/ejecutar de este paso se hace desde la terminal (o desde la terminal integrada de VS Code, instalado en el paso anterior) — no se necesita un proyecto Maven para esto en toda la Unidad I.

Crea un archivo `HolaMundo.java`:

```java
public class HolaMundo {
    public static void main(String[] args) {
        System.out.println("Hola Mundo");
    }
}
```

**Error frecuente**: el nombre del archivo (`HolaMundo.java`) debe coincidir exactamente con el nombre de la clase pública (`public class HolaMundo`) — si no coinciden, `javac` rechaza la compilación.

Compila y ejecuta:

```bash
javac HolaMundo.java
java HolaMundo
```

Debe imprimir `Hola Mundo` en la terminal. Si este paso falla, el problema está en la instalación de Java o en el nombre del archivo — más simple de diagnosticar aquí, sin variables ni tipos de datos todavía de por medio.

### 3.4 Leer datos por teclado con `Scanner`

**Producto del paso:** confirmar que se puede pedir un dato al usuario, convertirlo al tipo correcto y operarlo — la segunda forma de Entrada descrita en 2.2.

Para pedir datos por teclado se usa la clase `Scanner` de la librería estándar:

```java
import java.util.Scanner;

public class Edades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Edad: ");
        String edadTexto = sc.nextLine();
        System.out.println("Tipo antes de convertir: String (texto), no se puede sumar directamente");

        int edad = Integer.parseInt(edadTexto);
        System.out.println("Edad el proximo anio: " + (edad + 1));

        sc.close();
    }
}
```

**Error frecuente**: intentar sumar `edadTexto + 1` sin convertir — en Java esto concatena el texto "1" en vez de sumar (por ejemplo, `"16" + 1` da `"161"`, no `17`). El dato ingresado por teclado siempre llega como `String`; hay que convertirlo con `Integer.parseInt()` (para `int`) o `Double.parseDouble()` (para `double`) antes de operarlo numéricamente.

### 3.5 Ejercicio 1: Ficha de postulante con variables

**Producto del paso:** programa Java que construye una ficha usando variables y constantes.

**Problema:** construir una ficha de postulante, almacenando los datos en variables y usando constantes para los datos institucionales.

**Resolución guiada:**

1. **Comprender**: se necesita separar los datos de la salida y usar tipos de datos distintos.
2. **Entradas**: datos escritos en el programa y guardados en variables: texto, entero, decimal y lógico.
3. **Procesos**:
   - declarar constantes con `final` y nombres en mayúsculas para datos fijos.
   - declarar variables con nombres claros para los datos del postulante.
   - asignar un valor a cada variable según su tipo.
   - mostrar los valores con `System.out.println()`.
4. **Salidas**: ficha de postulante construida a partir de variables.
5. **Pruebas**:
   - caso normal: ejecuta el programa y comprueba que la ficha use los valores de las variables.
   - caso de variación: cambia `postulante`, `edad` o `promedio` y vuelve a compilar/ejecutar.
   - caso de nombres: revisa si las variables describen claramente el dato que guardan.
6. **Código**:

```java
public class FichaPostulante {
    public static void main(String[] args) {
        final String INSTITUCION = "Universidad Peruana Union";
        String carrera = "Ingenieria de Sistemas";
        String postulante = "Jarib Sullon";
        int edad = 16;
        double promedio = 18.5;
        boolean admitido = true;

        System.out.println("--- Ficha de postulante ---");
        System.out.println("Institucion: " + INSTITUCION);
        System.out.println("Carrera: " + carrera);
        System.out.println("Postulante: " + postulante);
        System.out.println("Edad: " + edad);
        System.out.println("Promedio: " + promedio);
        System.out.println("Admitido: " + admitido);
    }
}
```

### 3.6 Ejercicio 2: Ficha de producto con datos ingresados por teclado

**Producto del paso:** programa Java que lee datos por teclado, los convierte y calcula un resultado.

**Problema:** solicitar por teclado los datos de un producto y calcular el precio total. Convertir cantidad y precio al tipo adecuado.

**Resolución guiada:**

1. **Comprender**: el usuario ingresará los datos durante la ejecución; el programa debe convertirlos y calcular un resultado.
2. **Entradas**: nombre del producto, categoría, cantidad y precio unitario.
3. **Procesos**:
   - leer texto con `Scanner.nextLine()`.
   - convertir la cantidad con `Integer.parseInt()` porque es un número entero.
   - convertir el precio con `Double.parseDouble()` porque puede tener decimales.
   - calcular el precio total multiplicando cantidad por precio unitario.
   - mostrar una ficha ordenada con los datos y el resultado.
4. **Salidas**: ficha de producto con precio total calculado.
5. **Pruebas**:
   - caso normal: ingresa datos completos, una cantidad entera y un precio decimal.
   - caso de variación: prueba con otro producto y otra cantidad.
   - caso excepcional: si escribes texto en la cantidad, `Integer.parseInt()` lanza `NumberFormatException` y el programa termina — ese caso se usa más adelante para hablar de validación y manejo de excepciones.
6. **Código**:

```java
import java.util.Scanner;

public class FichaProducto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();
        System.out.print("Categoria: ");
        String categoria = sc.nextLine();
        System.out.print("Cantidad: ");
        int cantidad = Integer.parseInt(sc.nextLine());
        System.out.print("Precio unitario: ");
        double precio = Double.parseDouble(sc.nextLine());

        double total = cantidad * precio;

        System.out.println("--- Ficha de producto ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Categoria: " + categoria);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: " + precio);
        System.out.println("Total: " + total);

        sc.close();
    }
}
```

### 3.7 Ejercicio 3: Código de postulante con formato exacto

**Producto del paso:** programa Java que construye una salida con formato exacto, concatenando texto.

**Problema:** leer el nombre del postulante, el año de postulación, el semestre y el puesto de ingreso. Mostrar una ficha con esos datos y un código formado por el año, el semestre, un guion y el puesto.

**Entrada:**

- Nombre del postulante como texto.
- Año de postulación como texto numérico.
- Semestre como texto numérico.
- Puesto de ingreso como texto de cuatro dígitos.

**Salida esperada:**

```text
POSTULANTE: Ana
ANIO: 2026
SEMESTRE: 1
PUESTO: 0415
CODIGO: 20261-0415
```

**Resolución guiada:**

1. **Comprender**: el programa debe leer datos y mostrarlos con formato exacto.
2. **Entradas**: `postulante`, `anio`, `semestre` y `puesto`, todos como `String` (no se convierten a número porque el puesto conserva ceros a la izquierda, algo que `int` no puede representar).
3. **Procesos**:
   - leer cada dato con `Scanner.nextLine()`.
   - conservar el puesto con cuatro dígitos, por ejemplo `"0415"`.
   - construir el código concatenando `anio`, `semestre`, `"-"` y `puesto` con el operador `+`.
4. **Salidas**: datos del postulante y código de registro.
5. **Pruebas**: usa el ejemplo y luego cambia nombre, año, semestre y puesto.
6. **Código**:

```java
import java.util.Scanner;

public class CodigoPostulante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Postulante: ");
        String postulante = sc.nextLine();
        System.out.print("Anio: ");
        String anio = sc.nextLine();
        System.out.print("Semestre: ");
        String semestre = sc.nextLine();
        System.out.print("Puesto: ");
        String puesto = sc.nextLine();

        String codigo = anio + semestre + "-" + puesto;

        System.out.println("POSTULANTE: " + postulante);
        System.out.println("ANIO: " + anio);
        System.out.println("SEMESTRE: " + semestre);
        System.out.println("PUESTO: " + puesto);
        System.out.println("CODIGO: " + codigo);

        sc.close();
    }
}
```

**Error frecuente**: convertir `puesto` a `int` para "limpiar" el dato — al hacerlo, `"0415"` se convierte en `415` y el código final queda mal formado (`20261-415` en vez de `20261-0415`). Un dato con ceros a la izquierda que nunca se opera aritméticamente debe quedarse como `String`.

## 4. Crea: actividad autónoma

Tiempo: 2h fuera del aula.

Cada estudiante documenta, en Java, tres fichas adicionales a las trabajadas en clase.

### 4.1 Plantilla de evidencia individual

Entrega un PDF con el siguiente nombre:

```text
S01_FP_ApellidoNombre.pdf
```

#### 4.1.1 Datos del estudiante

- Nombre:
- Sesión: S01 - Algoritmos y Datos
- Link de GitHub:

#### 4.1.2 Trabajo autónomo realizado

Completa y evidencia estas tareas:

1. Ficha de un versículo bíblico favorito, con variables declaradas directamente en el código: libro (`String`), capítulo (`int`), versículo (`int`) y texto (`String`).
2. Ficha de tu mascota favorita (o una imaginaria), con datos ingresados por teclado: nombre (`String`), especie (`String`), edad (`int`) y peso (`double`).
3. Un ejercicio nuevo con una entidad de tu elección (un dato real que te interese representar), desarrollado en dos versiones: primero como ficha simple con variables, luego con datos ingresados por teclado. **Este tercer ejercicio es el producto de la sesión.**

#### 4.1.3 Evidencia técnica

Incluye, por cada uno de los tres programas:

- Código fuente completo (`.java`).
- Captura de la compilación sin errores (`javac`).
- Captura de la ejecución con datos de prueba (`java`).

#### 4.1.4 Error o hallazgo

Describe un error de compilación o de conversión de tipos que hayas enfrentado y cómo lo resolviste.

#### 4.1.5 Reflexión técnica breve

Responde en 5 a 8 líneas:

```text
¿Qué diferencia encontraste entre programar con tipos explícitos en Java
y lo que conoces de otros lenguajes sin tipos declarados? ¿Qué ventaja o
dificultad te generó tener que declarar el tipo de cada variable?
```

### 4.2 Criterios mínimos de aceptación

La evidencia individual se considera completa si:

- El archivo respeta el nombre solicitado.
- El entorno utiliza Java 21 (`java --version` en la evidencia).
- Los tres programas compilan sin errores y ejecutan correctamente.
- Las variables tienen nombres claros y el tipo correcto para el dato que guardan.
- Las constantes usan `final` y mayúsculas.
- La entidad del ejercicio 3 está bien definida y justificada por el propio estudiante.

## 5. Cierre evaluativo

Tiempo: 10 min.

### 5.1 Resultados esperados

Al finalizar la sesión, el estudiante debe demostrar que:

- Instala y verifica Java 21 LTS de forma reproducible.
- Compila y ejecuta un programa Java desde la terminal (`javac` / `java`).
- Declara variables con el tipo correcto según el dato (`int`, `double`, `String`, `boolean`).
- Declara constantes con `final`.
- Lee datos por teclado con `Scanner` y los convierte al tipo correcto antes de operarlos.
- Aplica el modelo Entrada-Proceso-Salida para representar y resolver un problema simple.

### 5.2 Evidencia del producto de sesión

Cada estudiante entrega un PDF individual siguiendo la plantilla de la sección 4.1.

Nombre del archivo:

```text
S01_FP_ApellidoNombre.pdf
```

### 5.3 Preguntas de defensa y reflexión

1. ¿Qué diferencia hay entre declarar una variable y asignarle un valor?
2. ¿Por qué un dato ingresado por `Scanner` siempre llega como `String`, aunque represente un número?
3. ¿Qué pasa si intentas sumar dos valores `String` en vez de convertirlos primero?
4. ¿Cuándo conviene usar `final` y cuándo una variable normal?
5. ¿Por qué el código de postulante debe conservar el puesto como `String` y no como `int`?

### 5.4 Rúbrica de evaluación

| Dimensión | Peso | 3 - Logro destacado | 2 - Logro | 1 - Proceso | 0 - Inicio | Puntuación obtenida |
|---|---:|---|---|---|---|---:|
| 1. Instalación y ejecución | 2 | Java 21 verificado y programas compilan/ejecutan sin errores. | Java 21 instalado, ejecución con detalles menores. | Instalación o ejecución incompleta. | Los programas no compilan. | |
| 2. Tipos de datos y variables | 2 | Tipos correctos en todos los casos, nombres claros, constantes bien usadas. | Tipos y nombres correctos con detalles menores. | Uso parcial o inconsistente de tipos. | No declara tipos ni variables correctamente. | |
| 3. Entrada por teclado y conversión | 2 | `Scanner` y conversión de tipos aplicados correctamente en todos los ejercicios. | Aplicado con detalles menores. | Conversión incompleta o con errores. | No usa `Scanner` ni convierte tipos. | |
| 4. Entidad propia | 2 | Entidad clara, bien justificada, ambas versiones completas. | Entidad coherente, alguna versión incompleta. | Entidad poco clara o versiones muy básicas. | No presenta producto propio. | |
| 5. Orden y reflexión | 1 | Evidencia ordenada y reflexión técnica clara. | Evidencia suficiente y reflexión comprensible. | Evidencia incompleta o reflexión superficial. | Evidencia desordenada o sin reflexión. | |

Puntuación acumulada = suma de (`Peso` * `Puntuación obtenida`) = ____.

Nota final = (`Puntuación acumulada` / 27) * 20 = ____.
