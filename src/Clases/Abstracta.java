package Clases;

//definicion de clase abstracta
    abstract class Animal{

    //metodo no tiene implementacion
    public abstract void Hacersonido();

    // metodo concreto
    public void Dormir(){
        System.out.println("este animal duerme");
    }
}


    class Perro extends Animal{
        @Override
        public void Hacersonido() {
            System.out.println("El perro ladra");
        }
    }

class Gato extends Animal{
    @Override
    public void Hacersonido() {
        System.out.println("El gato maulla");
    }
}



public class Abstracta {

    public static void main(String[] args) {
        Animal animal1 = new Perro();
        Animal animal2 = new Gato();

        animal1.Dormir();
        animal1.Hacersonido();
        animal2.Dormir();
        animal2.Hacersonido();

    }
}
