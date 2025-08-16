import java.util.Scanner;

public class Actividad1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Hola, por favor ingresa el nombre del estudiante: ");
        String nombre = scanner.nextLine();

        System.out.print("Por favor ingresa la primera calificación: ");
        int nota1 = scanner.nextInt();

        System.out.print("Por favor ingresa la segunda calificación: ");
        int nota2 = scanner.nextInt();

        System.out.print("Por favor ingresa la tercera calificación: ");
        int nota3 = scanner.nextInt();

        double promedio = (nota1 + nota2 + nota3) / 3.0;

        System.out.println("Los resultados son: ");
        System.out.println("Estudiante: " + nombre);
        System.out.println("Promedio: " + promedio);

        scanner.close();
    }
}
