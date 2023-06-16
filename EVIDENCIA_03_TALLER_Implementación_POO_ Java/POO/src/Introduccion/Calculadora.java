package Introduccion;
import java.util.*;
public class Calculadora {
    
    Scanner capturar = new Scanner(System.in);

    private double num1;
    private double num2;
    
    public Calculadora() {
    }

    public Calculadora(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    //Metodos accesores
    
    public double getNum1() {
        return num1;
    }

    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public double getNum2() {
        return num2;
    }

    public void setNum2(double num2) {
        this.num2 = num2;
    }

    public double sumar (double num1, double num2){
        double sum = 0;
        System.out.println("Ingrese un numero");
        num1 = capturar.nextDouble();
        System.out.println("Ingrese un numero");
        num2 = capturar.nextDouble();
        sum=num1+num2;
        return sum;
    }

    public double restar (double num1, double num2){
        double rest = 0;
        System.out.println("Ingrese un numero");
        num1 = capturar.nextDouble();
        System.out.println("Ingrese un numero");
        num2 = capturar.nextDouble();
        rest=num1-num2;
        return rest;
    }

    public double multiplicar (double num1, double num2){
        double multi = 0;
        System.out.println("Ingrese un numero");
        num1 = capturar.nextDouble();
        System.out.println("Ingrese un numero");
        num2 = capturar.nextDouble();
        multi=num1*num2;
        return multi;
    }

    public double dividir (double num1, double num2){
        double divi = 0;
        System.out.println("Ingrese un numero");
        num1 = capturar.nextDouble();
        System.out.println("Ingrese un numero");
        num2 = capturar.nextDouble();
        divi=num1/num2;
        return divi;
    }
}