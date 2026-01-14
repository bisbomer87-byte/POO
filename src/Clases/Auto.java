package Clases;
import Clases.Alumnos;

import java.util.*;

//Sobrecarga de metodos constructores
class Auto {
    String marca, modelo;
    int anio;
    Scanner entrada = new Scanner(System.in);

    //Metodo 1 sin parametros
    public Auto(){
        marca = "Toyota";
        modelo = "Corolla";
        anio = 2024;
    }

    //Metodo 2 con parametros
    public Auto(String marca){
        this.marca = marca;
        this.modelo = "Accord";
        this.anio = 1998;

    }
    void MostrarInfo(){
        System.out.println("Marca: " + marca + "\n" + "Modelo: " + modelo + "\n" + "Año: " + anio);
    }




    public static void main(String[] args) {
        Auto auto1 = new Auto();
        Auto auto2 = new Auto("Honda");
        auto1.MostrarInfo();
        auto2.MostrarInfo();
        Alumnos alumno1 = new Alumnos();
        alumno1.nombre = "Manuel";
        System.out.println("Nombre: " + alumno1.nombre);

    }
}
