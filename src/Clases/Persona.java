package Clases;

class Persona {
    String nombre = "Bismark";
    int edad = 38;
    double peso = 82;
    boolean soltero = true;

    //Crear metodo Get
    String DimeNombre(){
        return nombre + " esta aprendiendo Java";
    }

    int DimeEdad(){
        return edad;
    }

    //Crear metodo set
    void DimePeso(){

        if (peso > 70 && edad > 30){
            System.out.println(nombre + " Debe hacer ejercicio");
        }else {
            System.out.println(nombre + " Estas en tu peso correcto");
        }
        if (soltero){
            System.out.println("Necesita una novia");
        }else {
            System.out.println("Cuida a tu pareja");
        }
    }


    public static void main(String[] args) {
        Persona persona1 = new Persona();
        System.out.println("Nombre: " + persona1.nombre);
        System.out.println(persona1.DimeNombre() + "\n" + "Edad: " + persona1.DimeEdad());
        persona1.DimePeso();

    }
}
