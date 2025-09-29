package ConversionTemperatura;

import java.util.Scanner;

public class Maintemperatura {
    public static void main(String[] args) {
        // Crear el objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Pedir al usuario que ingrese la temperatura en Celsius
        System.out.print("Ingresa la temperatura en Celsius: ");
        double gradosCelsius = scanner.nextDouble();

        // Crear un objeto de la clase Temperatura con el valor ingresado
        Temperatura temperatura = new Temperatura(gradosCelsius);

        // Obtener la temperatura en Fahrenheit |
        double gradosFahrenheit = temperatura.convertirAFahrenheit();

        // Mostrar ambas temperaturas
        System.out.println("Temperatura en Celsius: " + temperatura.getCelsius() + " °C");
        System.out.println("Temperatura en Fahrenheit: " + gradosFahrenheit + " °F");

        // Cerrar el scanner
        scanner.close();
    }
}