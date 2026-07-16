package ruben.dev;

import java.time.LocalDate;

public class Persona {

    private String nombre;
    private String apellido;
    private String documento;
    private int anioNacimiento;

    public Persona(String nombre, String apellido, String documento, int anioNacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        this.anioNacimiento = anioNacimiento;


    }

    public String getNombre() {
        return nombre;
    }
    public String getApellido() {
        return apellido;
    }
    
    public String getDocument() {
        return documento;
    }

    public int getAnioNacimiento() {
        return anioNacimiento;
    }

    public int getEdad() {
    LocalDate fechaActual = LocalDate.now();
    int anioActual = fechaActual.getYear();
    return anioActual - anioNacimiento;    
    }
}

