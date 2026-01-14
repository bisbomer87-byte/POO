package Polimorfismo;

public class Animal {

    void sonido(){
        System.out.println("Sonido de animal");
    }
}

class Perro extends Animal{
    void sonido(){
        System.out.println("El perro ladra");
    }
}

class Gato extends Animal{
    void sonido(){
        System.out.println("El gato maulla");
    }
}