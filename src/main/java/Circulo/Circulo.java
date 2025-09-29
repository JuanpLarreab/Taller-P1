package Circulo;

public class Circulo {
    // Atributo para almacenar el radio del círculo
    private double radio;

    // Constructor que recibe el radio
    public Circulo(double radio) {
        this.radio = radio;
    }

    // Método para calcular el área del círculo
    public double calcularArea() {
        return Math.PI * radio * radio; // Fórmula del área: π × radio²
    }
}

