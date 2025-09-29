package Circulo;

import java.util.Scanner;

public class Maincirculo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // se leen los datos del usuario

        // se ingresa el radio
        System.out.print("Ingrese el radio del círculo: ");
        double radio = scanner.nextDouble(); // se lee como decimal

        // se crea un circulo con el radio dado
        Circulo miCirculo = new Circulo(radio);

        // para el area se usa el método calcularArea()
        double area = miCirculo.calcularArea();

        // Mostramos el resultado con 2 decimales usando printf  %.2f para solo dos decimales
        System.out.printf("El área del círculo es: %.2f\n", area);

    }
}
