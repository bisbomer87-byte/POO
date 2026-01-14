package Clases;

class Metodos_parametros {

    int Sumar (int a, int b){
        return a + b;
    }

    int Restar (int a, int b){
        return a - b;
    }

    int Multiplicar (int a, int b, int c){
        return a * b * c;
    }

    double Dividir (int a, int b){
        if (b!= 0){
            return a / b;
        }else{
            System.out.println("No se puede diviir entre 0");
        }
        return 0;

    }

    double Potencia(double base, double exponente){
        return Math.pow(base, exponente);
    }

    public static void main(String[] args) {
        Metodos_parametros operacion = new Metodos_parametros();
        System.out.println("Suma: " + operacion.Sumar(50, 40));
        System.out.println("Resta: " + operacion.Restar(20, 10));
        System.out.println("Multiplicacion: " + operacion.Multiplicar(3, 2, 8));
        System.out.println("Division: " + operacion.Dividir(10, 0));
        System.out.println("Potencia: " + operacion.Potencia(8, 3));

    }
}
