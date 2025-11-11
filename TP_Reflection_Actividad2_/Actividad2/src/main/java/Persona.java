package main.java;

public class Persona {
    private String nombre;
    private int edad;

    public Persona() {
        this.nombre = "Sin nombre";
        this.edad = 0;
    }

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

<<<<<<< HEAD
    private String saludar() {
=======
    public String saludar() {
>>>>>>> c768e64d221c2dad277bb8201d0262c687bc7c90
        return "Hola, soy " + nombre + " y tengo " + edad + " años.";
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad);
    }
}
