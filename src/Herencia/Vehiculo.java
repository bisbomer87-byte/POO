package Herencia;

//Super clase
public class Vehiculo {
    //atributos comunes
    String marca, modelo;
    int anio;

    //Metodo constructor
    public Vehiculo(String marca, String modelo, int anio){
        //inicializando atributos
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    //Metodos
    public void Dameinfo(){
        System.out.println("Marca: " + marca + "\n" + "Modelo: " + modelo + "\n" + "Año: " + anio);
    }
}

//Clase que hereda
class Carro extends Vehiculo{
    int ruedas;
    //Pasando los atributos requeridos para la herencia
    public Carro(String marca, String modelo, int anio){
        //Requiriendo herencia de la Super clase
        super(marca, modelo, anio);
        this.ruedas = 4;


    }
    public void Dameinfo(){
    System.out.println("informacion del carro");
        System.out.println("Ruedas: " + ruedas);
        super.Dameinfo();

    }
}

class Moto extends Vehiculo {
    int ruedas;

    public Moto(String marca, String modelo, int anio) {
        super(marca, modelo,anio);
        this.ruedas = 2;
    }
    public void Dameinfo(){
        super.Dameinfo();
        System.out.println("ruedas: " + ruedas);
    }
}