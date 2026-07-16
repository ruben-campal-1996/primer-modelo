package ruben.dev;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.beans.Transient;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class PersonaTest {

    @Test
    void shouldRecordTheName() {
        // Arrange (Preparar)
        Persona persona = new Persona("Juan", "Pérez", "12345678A", 2000);
        // Act (Actuar)
        String nombre = persona.getNombre();
        // Assert (Verificar)
        assertEquals("Juan", nombre);
    }

    @Test
    void shouldRecordTheSurname() {
        Persona persona = new Persona("Juan", "Pérez", "12345678A", 2000);
        String apellido = persona.getApellido();       
        assertEquals("Pérez", apellido);
    }
    
    @Test
    void shouldRecordDni() {
        Persona persona = new Persona("Juan", "Pérez", "12345678A", 2000);        
        String documento = persona.getDocument();        
        assertEquals("12345678A", documento);
    }
    
    @Test
    void shouldReturnBirthYear() {
        Persona persona = new Persona("Juan", "Pérez", "12345678A", 2000);
        int anioNacimiento = persona.getAnioNacimiento();
        assertEquals(2000, anioNacimiento);
    }
    
    @Test
    void shouldReturnAge() {
        Persona persona = new Persona("Juan", "Pérez", "12345678A", 2000);
        int edad = LocalDate.now().getYear() - 2000;
        assertEquals(edad, persona.getEdad());  
    }

}