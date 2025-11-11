package main.java;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionMain {
    public static void main(String[] args) throws Exception {
        Class<?> clasePersona = Persona.class;

        System.out.println("=== Constructores de Persona ===");
        Constructor<?>[] constructores = clasePersona.getDeclaredConstructors();
        for (Constructor<?> c : constructores) {
            System.out.println(c);
        }

        System.out.println("\n=== Instanciando objeto con Reflection ===");
        Constructor<?> constructor = clasePersona.getConstructor(String.class, int.class);
        Object personaObj = constructor.newInstance("Maxi", 21);

        System.out.println("\n=== Modificando atributo 'nombre' ===");
        Field nombreField = clasePersona.getDeclaredField("nombre");
        nombreField.setAccessible(true);
        nombreField.set(personaObj, "Maximiliano");

        System.out.println("\n=== Invocando método mostrarInfo() ===");
        Method mostrarInfo = clasePersona.getMethod("mostrarInfo");
        mostrarInfo.invoke(personaObj);

        System.out.println("\n=== Modificando visibilidad de saludar() ===");
        Method saludar = clasePersona.getDeclaredMethod("saludar");
        saludar.setAccessible(true);
        System.out.println(saludar.invoke(personaObj));
    }
}
