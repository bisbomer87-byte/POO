package Listas;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetElementos {
    public static void main(String[] args) {

        //Set<String> Lenguajes = new HashSet<>();//mostrados al azar
        //Set<String> Lenguajes = new LinkedHashSet<>();//mostrados en el orden que fueron insertados
        Set<String> Lenguajes = new TreeSet<>();//lanza un nullPointerException(no acepta nulls). los ordena alfabeticamente
        Lenguajes.add("Java");
        Lenguajes.add("Python");
        Lenguajes.add("C#");
        Lenguajes.add("JavaScript");
        Lenguajes.add("Java");
        Lenguajes.add("A");

        System.out.println(Lenguajes);

    }
}
