package Listas;

import java.util.ArrayList;

public class Genericas {
    public static void main(String[] args) {
        ArrayList Objetos = new ArrayList();

        Objetos.add("Hola");
        Objetos.add(458);
        Objetos.add(80.50);
        Objetos.add(true);

        for (Object f: Objetos){
            System.out.println(f);
        }
    }
}
