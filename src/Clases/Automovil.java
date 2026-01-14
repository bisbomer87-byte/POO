package Clases;

//Creacion de una clase
class Automovil {

    //Crear atributos para una clase
    String marca = "Honda";
    String Modelo = "CRV";
    int anio = 2024;
    int cant_ruedas = 4;
    boolean camara = true;






    public static void main(String[] args) {
        //instanciar ua clase / crear un objeto
        Automovil auto1 = new Automovil();

        //Consultar valores de los objetos
        System.out.println("Marca: " + auto1.marca);
        System.out.println("Modelo: " + auto1.Modelo);
        System.out.println("Año: " + auto1.anio);
        System.out.println("Ruedas: " + auto1.cant_ruedas);
        System.out.println("Camara: " + auto1.camara);

    }
}
