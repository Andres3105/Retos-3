package Reto4;

import java.util.*;
public class Trapecio extends Figuras{
    private double baseMayor;
    private double baseMenor;
    private double altura;
    private double lado1;
    private double lado2;
    private double lado3;
    private double lado4;

    public Trapecio(){
    }

    // public Trapecio(double basemayor, double baseMenor, double altura, double lado1, double lado2, double lado3, double lado4){
    //     this.basemayor = basemayor;
    //     this.baseMenor = baseMenor;
    //     this.altura = altura;
    //     this.lado1 = lado1;
    //     this.lado2 = lado2;
    //     this.lado3 = lado3;
    //     this.lado4 = lado4;
    // }

    public double getBaseMayor() {
        return baseMayor;
    }

    public void setBaseMayor(double basemayor) {
        this.baseMayor = basemayor;
    }

    public double getBaseMenor() {
        return baseMenor;
    }

    public void setBaseMenor(double baseMenor) {
        this.baseMenor = baseMenor;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getLado1() {
        return lado1;
    }

    public void setLado1(double lado1) {
        this.lado1 = lado1;
    }

    public double getLado2() {
        return lado2;
    }

    public void setLado2(double lado2) {
        this.lado2 = lado2;
    }

    public double getLado3() {
        return lado3;
    }

    public void setLado3(double lado3) {
        this.lado3 = lado3;
    }

    public double getLado4() {
        return lado4;
    }

    public void setLado4(double lado4) {
        this.lado4 = lado4;
    }

    public void areaTrapecio(){
        Scanner capturar = new Scanner(System.in);
        System.out.println("Area Trapecio");
        System.out.println("Ingrese la base mayor del trapecio");
        baseMayor = capturar.nextInt();
        System.out.println("Ingrese la base menor del trapecio");
        baseMenor = capturar.nextInt();
        System.out.println("Ingrese la altura del trapecio");
        altura = capturar.nextInt();
    }
    double area;
    public void calcularArea(){
        area = (baseMayor + baseMenor) * altura / 2;
    }

    public void mostrarArea(){ 
        System.out.println("El area del trapecio es: " + area + " cm²");
    }

    public void perimetroTrapecio(){
        Scanner capturar = new Scanner(System.in);
        System.out.println("Perimetro Trapecio");
        System.out.println("Ingrese el lado 1: ");
        lado1 = capturar.nextDouble();
        System.out.println("Ingrese el lado 2: ");
        lado2 = capturar.nextDouble();
        System.out.println("Ingrese el lado 3: ");
        lado3 = capturar.nextDouble();
        System.out.println("Ingrese el lado 4: ");
        lado4 = capturar.nextDouble();
    }
    double perimetro=0;
    public void calcularPerimetro(){
        perimetro = lado1+lado2+lado3+lado4;
    }

    public void mostrarPerimetro(){
        System.out.println("El perimetro del trapecio es " + perimetro + " cm");
    }
}