package Listas;

import java.util.Collections;
import java.util.LinkedList;

public class ListasEnlazadas {
    public static void main(String[] args) {
        LinkedList<String> Frutas = new LinkedList<>();

        //agregar elementos
        Frutas.add("Manzanas");
        Frutas.add("Peras");
        Frutas.add("Uvas");
        Frutas.add("Melones");
        Frutas.add("Bananas");
        Frutas.add("Papayas");

        System.out.println("Lista de frutas: " + Frutas);
        System.out.println("===================================");
        System.out.println("Lista de frutas: ");

        //bucle for each
        for (Object f: Frutas){
            System.out.println(f);
        }

        System.out.println("===================================");
        //agregar valor a una posicion especifica
        Frutas.add(3, "Kiwis");
        for (Object f: Frutas){
            System.out.println(f);
        }

        System.out.println("===================================");
        //remover valor de una posicion especifica
        Frutas.remove(3);
        for (Object f: Frutas){
            System.out.println(f);
        }

        System.out.println("===================================");
        //sustituir valor de una posicion especifica
        Frutas.set(3, "Sandias");
        for (Object f: Frutas){
            System.out.println(f);
        }

        System.out.println("===================================");
        //Ordenar lista de frutas alfabeticamente
        Collections.sort(Frutas);
        for (Object f: Frutas){
            System.out.println(f);
        }

        System.out.println("===================================");
        //ordenar alfabeticamente pero al reves
        Collections.reverse(Frutas);
        for (Object f: Frutas){
            System.out.println(f);
        }

        //ver tamaño de mi lista enlazada
        System.out.println("Tamaño de lista: " + Frutas.size());

    }
}
