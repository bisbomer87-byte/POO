package Clases;

class Alumnos {
    String nombre, asignatura;
    int nota;

    //constructor por defecto
    public Alumnos(){
        nombre = "Miguel";
        asignatura = "Matematicas";
        nota = 80;

    }
    String CambiaDatos(int nuevaNota){
        nota = nuevaNota;
        return "Nueva nota: " + nota;
    }
    void DimeDatos(){
        System.out.println("Nombre: " + nombre + "\n" + "Asignatura: " + "\n" + "Nota: " + nota);
    }

    
    public static void main(String[] args) {
        Alumnos persona1 = new Alumnos();
        persona1.CambiaDatos(95);
        persona1.DimeDatos();


    }
}
