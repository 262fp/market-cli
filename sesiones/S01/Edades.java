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
