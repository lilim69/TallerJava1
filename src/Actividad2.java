import java.util.Scanner;

public class Actividad2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Hola, por favor ingresa tu nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Por favor ingresa tu edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        System.out.print("Por favor ingresa tu nacionalidad: ");
        String nacionalidad = scanner.nextLine();

        System.out.print("Por favor ingresa tu ocupación: ");
        String ocupacion = scanner.nextLine();

        System.out.print("Por favor ingresa tu salario mensual: ");
        double salarioMensual = scanner.nextDouble();

        int anioActual = 2025;
        int anioNacimiento = anioActual - edad;

        System.out.println("PERFIL DEL USUARIO");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Nacionalidad: " + nacionalidad);
        System.out.println("Ocupación: " + ocupacion);
        System.out.println("Salario mensual: $" + salarioMensual);
        System.out.println("Año de nacimiento: " + anioNacimiento);

        scanner.close();
    }
}

