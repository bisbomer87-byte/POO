package Listas;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class ListaEnteros {
    public static void main(String[] args) {
        ArrayList<Integer> valores = new ArrayList<>();

        //agregar elementos
        valores.add(12);
        valores.add(14);
        valores.add(20);
        valores.add(8);
        valores.add(90);
        valores.add(550);

        //recorrer la lista con un bucle for each
        for (Object f: valores){
            System.out.println("valor: " + f);
        }

        //agregar valor en posicion especifica
        valores.add(2, 13);

        //sustituir valor en una posicion especifica
        valores.set(2, 15);

        System.out.println("elementos: " + valores);

        //ordenar una lista de menor a mayor
        Collections.sort(valores);
        System.out.println("Lista ordenada, menor a mayor: " + valores);

        //ordenar una lista de mayor a menor
        Collections.reverse(valores);
        System.out.println("Lista ordenada, mayor a menor: " + valores);

        System.out.println("Tamaño de mi lista: " + valores.size() + " elementos");

        //ver elemento por posicion
        System.out.println("Elemento 1: " + valores.get(3));

        //ver elemento 1
        System.out.println("Ver elemento 1: " + valores.getFirst());

        //ver ultimo elemento
        System.out.println("ver ultimo elemento: " + valores.getLast());

        valores.remove(2);//remover un elemento
        System.out.println("elementos: " + valores);
        valores.removeFirst();//remover primer elemento
        System.out.println("elementos: " + valores);
        valores.removeLast();//remover ultimo elemento
        System.out.println("elementos: " + valores);

        //buscar valor especifico
        System.out.println("La lista tiene 20? " + valores.contains(600));

        //ver indice de un elemento
        System.out.println("Indice del numero 20: " + valores.indexOf(20));
    }
}
