package Clases;

public class MetodosVarArgs {
    //muy util cuando no se sabe cuantos parametros se va a utilizar dentro de un metodo
    public void ImprimeNumeros(String mensaje, int...numeros){
        System.out.println(mensaje);
        for (int f : numeros){
            System.out.println(f);
        }
    }


    public static void main(String[] args) {
        MetodosVarArgs valores = new MetodosVarArgs();
        valores.ImprimeNumeros("Valores", 12, 4, 55, 6, 7889);

    }
}
