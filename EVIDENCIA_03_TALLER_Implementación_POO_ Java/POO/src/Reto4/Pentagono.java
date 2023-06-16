package Reto4;

import java.util.*;
public class Pentagono extends Figuras{
    private double apotema;
    private double lado;

    public Pentagono() {
    }

    // public Pentagono(double apotema, double lado){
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

    public void perimetroPentagono(){
        Scanner capturar = new Scanner(System.in);
        System.out.println("Perimetro pentagono");
        System.out.println("Ingrese un lado del pentagono: ");
        lado = capturar.nextDouble();
    }

    double perimetro;
    public void calcularPerimetro(){
        perimetro = lado * 5;
    }

    public void mostrarPerimetro(){
        System.out.println("El perimetro del pentagono es " + perimetro + " cm");
    }

    public void areaPentagono(){
        Scanner capturar = new Scanner(System.in);
        System.out.println("Area pentagono");
        System.out.println("Ingrese el perimetro del pentagono:");
        perimetro = capturar.nextDouble();
        System.out.println("Ingrese el apotema del pentagono: ");
        apotema = capturar.nextDouble();
    }

    double area;
    public void calcularArea(){
        area = perimetro*apotema/2;
    }

    public void mostrarArea(){
        System.out.println("El area del pentagono es " + area + " cm²");
    }
}