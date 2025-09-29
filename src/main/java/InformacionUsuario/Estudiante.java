package InformacionUsuario;

public class Estudiante {
    // Atributos del estudiante
    private String nombreCompleto;
    private int edad;
    private String ciudadNacimiento;
    private double promedio;

    // Constructor para inicializar los atributos
    public Estudiante(String nombreCompleto, int edad, String ciudadNacimiento, double promedio) {
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
        this.ciudadNacimiento = ciudadNacimiento;
        this.promedio = promedio;
    }

    // Métodos para obtener los datos
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public int getEdad() {
        return edad;
    }

    public String getCiudadNacimiento() {
        return ciudadNacimiento;
    }

    public double getPromedio() {
        return promedio;
    }
}
