package InformacionUsuario;

import java.util.Scanner; // Scanner para leer datos

public class Mainestudiante {
    public static void main(String[] args) {
        // Scanner parar
        Scanner scanner = new Scanner(System.in);

        // Pedir nombre completo
        System.out.print("Ingresa tu nombre completo: ");
        String nombre = scanner.nextLine();

        // Pedir edad
        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine(); // Limpiar el salto de línea pendiente

        // Pedir ciudad de nacimiento
        System.out.print("Ingresa tu ciudad de nacimiento: ");
        String ciudad = scanner.nextLine();

        // Pedir promedio académico
        System.out.print("Ingresa tu promedio académico: ");
        double promedio = scanner.nextDouble();

        // Crea a un estudiante con esos datos
        Estudiante estudiante = new Estudiante(nombre, edad, ciudad, promedio);

        // muestra los datos del estudiante
        System.out.println("\n Datos del Estudiante ");
        System.out.println("Nombre completo: " + estudiante.getNombreCompleto());
        System.out.println("Edad: " + estudiante.getEdad());
        System.out.println("Ciudad de nacimiento: " + estudiante.getCiudadNacimiento());
        System.out.printf("Promedio académico: %.2f%n", estudiante.getPromedio());


        scanner.close();
    }
}
