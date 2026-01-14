package Polimorfismo;

public class Principal {
    public static void main(String[] args) {
        Animal mianimal = new Animal();
        mianimal.sonido();
        Perro perro1 = new Perro();
        perro1.sonido();
        Gato migato = new Gato();
        migato.sonido();
    }
}
