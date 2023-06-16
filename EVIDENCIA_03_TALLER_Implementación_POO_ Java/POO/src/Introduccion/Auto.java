package Introduccion;
import java.util.*;
public class Auto extends Vehiculo {
    // Atributos
    private String marca;
    private double velocidad;
    private int ruedas;

    public double getVelocidad() {
        return velocidad;
    }

    public String getMarca() {
        return marca;
    }



    public void setMarca(String marca) {
        this.marca = marca;
    }



    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }



    public int getRuedas() {
        return ruedas;
    }


    public void setRuedas(int ruedas) {
        this.ruedas = ruedas;
    }

    public Auto ( ) {

    }

    public void registrarAuto (){
        Scanner capturar = new Scanner(System.in);
        System.out.println("Ingrese la marca de su coche ");
        marca = capturar.nextLine();
        System.out.println("Ingrese la velocidad de su coche ");
        velocidad = capturar.nextDouble();
        System.out.println("Ingrese la cantidad de ruedas de su coche");
        ruedas = capturar.nextInt();
    }

    public void mostrarAuto() {
        System.out.println("Los datos de su coche son: \n 1. Marca: " + getMarca() + "\n 2.VELOCidad: " + getVelocidad() + "\n 3.Ruedas: " + getRuedas());
    }

}