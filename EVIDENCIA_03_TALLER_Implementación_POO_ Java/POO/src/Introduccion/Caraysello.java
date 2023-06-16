package Introduccion;

import java.util.*;

public class Caraysello implements Juego {
    //Atributos
    private int moneda;
    private String jugador;
    private int eleccion;

    public Caraysello(){
    }

    public Caraysello(int moneda, String jugador, int eleccion) {
        this.moneda = moneda;
        this.jugador = jugador;
        this.eleccion = eleccion;
    }

    Scanner entrada = new Scanner(System.in);

    public void iniciar(){
        System.out.println("Ingrese el nombre del jugador");
        jugador=entrada.next();
    }

    public void jugar(){
        System.out.println(jugador+" Realice su seleccion \n 1. Cara \n 2. Sello");
        eleccion = entrada.nextInt();
        moneda = (int)(Math.random()*2+1);
        System.out.println("Moneda girando");
    }

    public void finalizar(){
        if (moneda==1 && eleccion==1) {
            System.out.println("Cayo cara, Ganaste :) " + jugador);
        }
        if (moneda==2 && eleccion==2) {
            System.out.println("Cayo sello, Ganaste :) " + jugador);
        }
        if (moneda==1 && eleccion==2) {
            System.out.println("Cayo cara, Perdiste :( " + jugador);
        }
        if (moneda==2 && eleccion==1) {
            System.out.println("Cayo sello, Perdiste :( " + jugador);
        }
    }
}
