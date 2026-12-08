# Guía de apoyo: de algoritmo a código

## Imprime tu primer saludo

### Pseudocódigo

```text
Inicio
    Mostrar "Hola mundo"
Fin
```

### Código en Java

```java
public class HolaMundo {
    public static void main(String[] args) {
        System.out.println("Hola Mundo");
    }
}
```

```text
Hola Mundo
```

## Ejercicio: Calcular el promedio de tres notas

### 1. Problema

Se necesita calcular el promedio de tres notas de un estudiante.

### 2. Entrada

- Leer nota1
- Leer nota2
- Leer nota3

### 3. Proceso

- Hacer promedio = (nota1 + nota2 + nota3) / 3.

### 4. Salida

- Mostrar "El promedio es:", promedio.

### 5. Código en Java

```java
import java.util.Scanner;

public class PromedioNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la primera nota: ");
        double nota1 = Double.parseDouble(sc.nextLine());

        System.out.print("Ingrese la segunda nota: ");
        double nota2 = Double.parseDouble(sc.nextLine());

        System.out.print("Ingrese la tercera nota: ");
        double nota3 = Double.parseDouble(sc.nextLine());

        double promedio = (nota1 + nota2 + nota3) / 3;

        System.out.println("El promedio es: " + promedio);
    }
}
```

```text
Ingrese la primera nota: 16
Ingrese la segunda nota: 18
Ingrese la tercera nota: 17
El promedio es: 17.0
```

## Arquitectura para resolver ejercicios de programación

```text
            Problema
               |
               v
Entrada  →  Proceso  →  Salida
               |
               v
            Código
```

## Idea clave

Antes de escribir código, primero debemos entender qué datos entran, qué proceso se realiza y qué resultado debe salir.

## Ejercicio: Encontrar el mayor de tres números

### 1. Problema

Se necesita encontrar cuál es el número mayor entre tres números ingresados por el usuario.

### 2. Entrada

- numero1
- numero2
- numero3

### 3. Proceso

- Leer numero1, numero2 y numero3.
- Asignar a mayor el valor de numero1.
- Si numero2 es mayor que mayor, entonces mayor toma el valor de numero2.
- Si numero3 es mayor que mayor, entonces mayor toma el valor de numero3.

### 4. Salida

- Mostrar "El número mayor es:", mayor.

### 5. Código en Java

```java
import java.util.Scanner;

public class MayorDeTres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // pedimos al usuario que ingrese los tres números
        System.out.print("Introduce el primer número: ");
        int numero1 = Integer.parseInt(sc.nextLine());

        System.out.print("Introduce el segundo número: ");
        int numero2 = Integer.parseInt(sc.nextLine());

        System.out.print("Introduce el tercer número: ");
        int numero3 = Integer.parseInt(sc.nextLine());

        // inicializamos "mayor" con el primer número
        // y comparamos con los otros para encontrar el verdadero mayor
        int mayor = numero1;

        if (numero2 > mayor) {
            mayor = numero2;
        }

        if (numero3 > mayor) {
            mayor = numero3;
        }

        System.out.println("El número mayor es: " + mayor);
    }
}
```

```text
Introduce el primer número: 4
Introduce el segundo número: 2
Introduce el tercer número: 7
El número mayor es: 7
```
