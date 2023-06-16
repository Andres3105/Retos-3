package Reto2.Principal;
import java.util.Scanner;

import Reto2.Salud.Persona;
public class Inicio {
    public static void main(String[] args) {
        Scanner capturar = new Scanner(System.in);
        Persona individuos = new Persona();
        individuos.pedirDatos();
        individuos.mostrarPersona();
        double peso = individuos.getPeso();
        double altura = individuos.getEstatura();
        String imc = individuos.calcularImc(peso, altura);
        if (imc.equalsIgnoreCase("PESOBAJO")) {
            System.out.println("El imc es "+ individuos.getImc() + " por lo cual usted tiene " + individuos.calcularImc(0, 0));
        } else if (imc.equalsIgnoreCase("PESOIDEAL")) {
            System.out.println("El imc es "+ individuos.getImc() + " por lo cual usted tiene " + individuos.calcularImc(0, 0));
        } else {
            System.out.println("El imc es "+ individuos.getImc() + " por lo cual usted tiene " + individuos.calcularImc(0, 0));
        }
        individuos.mayorEdad();
        capturar.close();  
    }
}