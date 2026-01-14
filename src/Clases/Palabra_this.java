package Clases;

class Palabra_this {

    String nombre  = "Kristine";

    String DimeNombre(String nombre){
        this.nombre = nombre;
        return nombre;
    }

    void  MuestraNombre(){
        System.out.println("Nombre: " + nombre);
    }

    public static void main(String[] args) {
        Palabra_this persona = new Palabra_this();
        persona.DimeNombre("Bismark");
        persona.MuestraNombre();

    }
}
