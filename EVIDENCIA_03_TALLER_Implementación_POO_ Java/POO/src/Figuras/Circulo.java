package Figuras;
import java.util.*;

public class Circulo {
    private int radio;

    public Circulo() {
    }

    public int getRadio() {
        return radio;
    }

    public void setRadio(int radio) {
        this.radio = radio;
    }

    public void registrarDatos(){
        Scanner capturar = new Scanner(System.in);
        System.out.println("Ingrese el radio ");
        radio = capturar.nextInt();
    }

    public void calcularArea(){
        double area = Math.PI*Math.pow(radio,2);;
        System.out.println("El area del triangulo es " + area);
    }
}