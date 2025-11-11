package main.java;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionActividad2 {
    public static void main(String[] args) throws Exception {
        Class<?> clasePersona = Persona.class;

        System.out.println("=== Constructores de Persona ===");
        for (Constructor<?> c : clasePersona.getDeclaredConstructors()) {
            System.out.println(c);
        }

        System.out.println("\n=== Instanciando con Reflection ===");
        Constructor<?> cons = clasePersona.getConstructor(String.class, int.class);
        Object persona = cons.newInstance("Maxi", 22);

        System.out.println("\n=== Modificando 'edad' a 23 ===");
        Field edadField = clasePersona.getDeclaredField("edad");
        edadField.setAccessible(true);
        edadField.set(persona, 23);

        System.out.println("\n=== Invocando método mostrarInfo() ===");
        Method mostrar = clasePersona.getMethod("mostrarInfo");
        mostrar.invoke(persona);

        System.out.println("\n=== Invocando método privado saludar() ===");
        Method saludar = clasePersona.getDeclaredMethod("saludar");
        saludar.setAccessible(true);
        System.out.println(saludar.invoke(persona));
    }
}
