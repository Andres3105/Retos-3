package Reto5;

import java.util.*;
public class Ppt implements Juego{
    private String jugador;
    private int eleccion;
    private int maquina;

    public Ppt(){
    }

    public Ppt(String jugador, int eleccion, int maquina) {
        this.jugador = jugador;
        this.eleccion = eleccion;
        this.maquina = maquina;
    }

    Scanner capturar = new Scanner(System.in);

    public void iniciar(){
    System.out.println("Ingrese el nombre del jugador");
    jugador=capturar.next();
    }

    public void jugar(){
    System.out.println(jugador+" Realice su selección \n 1. Piedra \n 2. Papel \n 3. Tijeras");
    eleccion = capturar.nextInt();
    maquina = (int)(Math.random()*3);
    }

    public void finalizar(){
        switch (eleccion) {
            case 1:
                if(maquina==0){
                    System.out.println("La maquina eligio tijeras");
                    System.out.println("Usted eligio piedra");
                    System.out.println("Has ganado");
                } if(maquina==1){
                    System.out.println("La maquina eligio piedra");
                    System.out.println("Usted eligio piedra");
                    System.out.println("Has empatado");
                } if(maquina==2){
                    System.out.println("La maquina eligio papel");
                    System.out.println("Usted eligio piedra");
                    System.out.println("Has perdido");
                } 
            break;
            case 2:
                if(maquina==0){
                    System.out.println("La maquina eligio piedra");
                    System.out.println("Usted eligio papel");
                    System.out.println("Has ganado");
                } if(maquina==1){
                    System.out.println("La maquina eligio papel");
                    System.out.println("Usted eligio papel");
                    System.out.println("Has empatado");
                } if(maquina==2){
                    System.out.println("La maquina eligio tijeras");
                    System.out.println("Usted eligio papel");
                    System.out.println("Has perdido");
                            } 
            break;
            case 3:
                if(maquina==0){
                    System.out.println("La maquina eligio papel");
                    System.out.println("Usted eligio tijeras");
                    System.out.println("Has ganado");
                } if(maquina==1){
                    System.out.println("La maquina eligio tijeras");
                    System.out.println("Usted eligio tijeras");
                    System.out.println("Has empatado");
                } if(maquina==2){
                    System.out.println("La maquina eligio piedra");
                    System.out.println("Usted eligio tijeras");
                    System.out.println("Has perdido");
                } 
            break;
            default:
                System.out.println("Ingrese una opcion valida");
            break;
        }
    }
}