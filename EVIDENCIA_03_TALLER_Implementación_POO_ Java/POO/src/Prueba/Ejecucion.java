package Prueba;
// import Introduccion.Auto;
import Introduccion.Calculadora;
public class Ejecucion {
    public static void main(String[] args) {
        // // Instanciar la clase o crear el objeto
        // Auto Volkswagen = new Auto();
        // // Invocar o llamar un metodo
        // Volkswagen.registrarAuto();
        // Volkswagen.mostrarAuto();

        // Instanciar la clase o crear el objeto
        Calculadora operaciones = new Calculadora();
        Calculadora operaciones2 = new Calculadora(0,0);
        // Invocar o llamar un metodo
        System.out.println("El resultado de la suma es " + operaciones.sumar(0, 0));
        System.out.println("El resultado de la resta es " + operaciones.restar(0, 0));
        System.out.println("El resultado de la multiplicacion es " + operaciones.multiplicar(0, 0));
        System.out.println("El resultado de la division es " + operaciones.dividir(0, 0));
        System.out.println(operaciones2);
    }
}