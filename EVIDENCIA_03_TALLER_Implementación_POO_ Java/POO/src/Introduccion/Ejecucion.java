package Introduccion;

import java.util.Scanner;

public class Ejecucion {
    public static void main(String[] args) {
        Scanner capturar = new Scanner(System.in);        
        // Instanciar la clase o crear el objeto
        // Vehiculo Volkswagen = new Vehiculo();
        // Invocar o llamar un metodo
        // Volkswagen.registrarVehiculo();
        // Volkswagen.mostrarAuto();
        // Volkswagen.calcularEdad(2000);
        // // Mostrar lo que almaceno Modelo
        // System.out.println(Volkswagen.getIdMarca());
        // // Asignar un valor a un atributo
        // System.out.println("Ingrese el id de su marca");
        // int idMarca = capturar.nextInt();
        // Volkswagen.setIdMarca(idMarca);

        //------------------------------------------------------------//
        // Instanciar la clase o crear el objeto
        // Calculadora operaciones = new Calculadora();
        // Calculadora operaciones2 = new Calculadora(0,0);
        // // Invocar o llamar un metodo
        // System.out.println("El resultado de la suma es " + operaciones.sumar(0, 0));
        // System.out.println("El resultado de la resta es " + operaciones.restar(0, 0));
        // System.out.println("El resultado de la multiplicacion es " + operaciones.multiplicar(0, 0));
        // System.out.println("El resultado de la division es " + operaciones.dividir(0, 0));
        // System.out.println(operaciones2);

        //-------------------------------------------------------------//

        // Auto coche = new Auto();
        // coche.registrarVehiculo();
        // coche.registrarAuto();
        // coche.mostrarVehiculo();
        // coche.mostrarAuto();
        // // Mostrar lo que almaceno velocidad
        // System.out.println(coche.getVelocidad());
        // // Asignar un valor a un atributo
        // System.out.println("Ingrese la cantidad de ruedas de su coche");
        // int ruedas = capturar.nextInt();
        // coche.setRuedas(ruedas);

        //-------------------------------------------------------------//

        // Instanciar clase
        Caraysello j1 = new Caraysello();
        // Invocar los metodos
        j1.iniciar();
        j1.jugar();
        j1.finalizar();
    }
}