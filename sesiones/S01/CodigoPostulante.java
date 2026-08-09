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
