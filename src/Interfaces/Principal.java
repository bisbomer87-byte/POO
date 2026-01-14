package Interfaces;

//definicion de una interfaz
interface Animal{
    String nombre = "Willy";
    int peso = 2000;

    void Sonido();//los metodos instanciados dentro de una interfaz son abstractos no pueden tener un cuerpo solamente una definicion
    void Moverse();//los metodos instanciados dentro de una interfaz son abstractos
}

interface Animal2{
    String nombre2 = "Speedy";
    int peso = 2000;

    void Sonido();
    void Moverse();
}

class Ballena implements Animal{
    @Override
    public void Sonido() {//los valores tomados automaticamente por una interfaz se vuelven automaticamente final
        System.out.println("Nombre: " + nombre);
        System.out.println("La ballena canta");

    }

    @Override
    public void Moverse() {
        System.out.println("La ballena nada");

    }
}

class Delfin implements Animal2{
    @Override
    public void Sonido() {
        System.out.println("Nombre2: " + nombre2);
        System.out.println("El delfin canta tambien");

    }

    @Override
    public void Moverse() {
        System.out.println("El delfin nada mas rapido que la ballena");

    }
}


public class Principal {
public static void main(String[] args) {
    Ballena animal1 = new Ballena();
    animal1.Sonido();
    animal1.Moverse();
    Delfin animal2 = new Delfin();
    animal2.Sonido();
    animal2.Moverse();

    }
}
