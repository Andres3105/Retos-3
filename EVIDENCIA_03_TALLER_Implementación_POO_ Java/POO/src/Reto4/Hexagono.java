package Reto4;

import java.util.*;
public class Hexagono extends Figuras{
    private double apotema;
    private double lado;

    public Hexagono() {
    }

    // public Hexagono(double apotema, double lado){
    //     this.apotema = apotema;
    //     this.lado = lado;
    // }

    public double getApotema() {
        return apotema;
    }

    public void setApotema(double apotema) {
        this.apotema = apotema;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    public void perimetroHexagono(){
        Scanner capturar = new Scanner(System.in);
        System.out.println("Perimetro hexagono");
        System.out.println("Ingrese un lado del hexagono: ");
        lado = capturar.nextDouble();
    }

    double perimetro=0;
    public void calcularPerimetro(){
        perimetro = lado * 6;
    }

    public void mostrarPerimetro(){
        System.out.println("El perimetro del hexagono es " + perimetro + " cm");
    }

    public void areaHexagono(){
        Scanner capturar = new Scanner(System.in);
        System.out.println("Area hexagono");
        System.out.println("Ingrese el perimetro del hexagono:");
        perimetro = capturar.nextDouble();
        System.out.println("Ingrese el apotema del hexagono: ");
        apotema = capturar.nextDouble();
    }

    double area=0;
    public void calcularArea(){
        area = perimetro*apotema/2;
    }

    public void mostrarArea(){
        System.out.println("El area del hexagono es " + area + " cm²");
    }
}