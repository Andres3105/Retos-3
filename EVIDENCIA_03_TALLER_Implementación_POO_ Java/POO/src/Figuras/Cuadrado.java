package Figuras;

import java.util.*;

public class Cuadrado extends Figura {
    private int lado;

    public Cuadrado(){
    }

    public Cuadrado(int lado){
        super();
        this.lado = lado;
    }

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }

    public void registrarDatos(){
        Scanner capturar = new Scanner(System.in);
        System.out.println("Ingrese el lado");
        lado = capturar.nextInt();
    }

    public void calcularArea(){
        float area=lado*lado;
        System.out.println("El area del cuadrado es " + area);
    }
}
