package Herencia;
import Herencia.*;

public class Principal {

    public static void main(String[] args) {
        Carro micarro = new Carro("Toyota", "Corolla", 2024);
        micarro.Dameinfo();
        System.out.println("====================================================");
        System.out.println("Datos de la moto");
        Moto mimoto = new Moto("Kawasaki", "E500", 2013);
        mimoto.Dameinfo();
    }

}
