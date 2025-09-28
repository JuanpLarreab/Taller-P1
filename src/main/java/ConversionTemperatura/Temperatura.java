package ConversionTemperatura;

public class TemperaturaOperacion {
}
public class Temperatura {
    // Atributo para guardar la temperatura en Celsius
    private double celsius;

    // Constructor que recibe la temperatura en Celsius
    public Temperatura(double celsius) {
        this.celsius = celsius;
    }

    // Método para convertir Celsius a Fahrenheit
    public double convertirAFahrenheit() {
        return (celsius * 9 / 5) + 32; // Fórmula de conversión
    }

    // Método para obtener la temperatura original en Celsius
    public double getCelsius() {
        return celsius;
    }
}
