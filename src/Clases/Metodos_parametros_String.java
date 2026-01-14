package Clases;

public class Metodos_parametros_String {

    void DameDatos(String nombre, int edad, double estatura){
        System.out.println("Nombre: " + nombre + "\n" + "Edad: " + edad + "\n" + "Estatura: " + estatura);
    }

    public static void main(String[] args) {
        Metodos_parametros_String persona = new Metodos_parametros_String();
        persona.DameDatos("Kristine", 33, 180.3);

    }
}
