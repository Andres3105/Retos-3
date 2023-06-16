package Reto4;

import java.util.*;
public class Ejecucion {
    public static void main(String[] args) {
        int opcion;
        String respuesta;
        Scanner capturar = new Scanner(System.in);
        Rectangulo r = new Rectangulo();
        Trapecio t = new Trapecio();
        Hexagono h = new Hexagono();
        Pentagono p = new Pentagono();
        do {
            System.out.println("--------------------------------------------------------------------------");
            System.out.println("|    ¡Bienvenido! Usted podrá elergir entre las figuras disponibles      |");
            System.out.println("--------------------------------------------------------------------------");
            System.out.println("| 1. Rectangulo | 2. Trapecio | 3. Hexagono | 4. Pentagono | 5. Salir |");
            System.out.println("-----------------------------------------------------------------------");
            opcion = capturar.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("--------------------------------");
                    System.out.println("|    1. Area del rectangulo    | \n|  2. Perimetro del rectangulo |");
                    System.out.println("--------------------------------");
                    opcion = capturar.nextInt();
                    if (opcion==1) {
                        r.areaRectangulo();
                        r.calcularArea();
                        r.mostrarArea();
                    } else {
                        r.perimetroRectangulo();
                        r.calcularPerimetro();
                        r.mostrarPerimetro();
                    }
                        break;
                case 2:
                    System.out.println("------------------------------");
                    System.out.println("|    1. Area del Trapecio    | \n|  2. Perimetro del Trapecio |");
                    System.out.println("------------------------------");
                    opcion = capturar.nextInt();
                    if (opcion==1) {
                        t.areaTrapecio();
                        t.calcularArea();
                        t.mostrarArea();
                    } else {
                        t.perimetroTrapecio();
                        t.calcularPerimetro();
                        t.mostrarPerimetro();
                    }
                        break;
                case 3:
                    System.out.println("-----------------------------");
                    System.out.println("|    1. Area del Hexagono   | \n| 2. Perimetro del Hexagono |");
                    System.out.println("-----------------------------");
                    opcion = capturar.nextInt();
                    if (opcion==1) {
                        h.areaHexagono();
                        h.calcularArea();
                        h.mostrarArea();
                    } else {
                        h.perimetroHexagono();
                        h.calcularPerimetro();
                        h.mostrarPerimetro();
                    }
                        break;
                case 4:
                    System.out.println("-------------------------------");
                    System.out.println("|    1. Area del Pentagono    | \n|  2. Perimetro del Pentagono |");
                    System.out.println("-------------------------------");
                    opcion = capturar.nextInt();
                    if (opcion==1) {
                        p.areaPentagono();
                        p.calcularArea();
                        p.mostrarArea();
                    } else {
                        p.perimetroPentagono();
                        p.calcularPerimetro();
                        p.mostrarPerimetro();
                    }
                        break;
                case 5:
                    respuesta = "No";
                    continue;
                default:
                    System.out.println("¡Opción invalida! Ingrese una opción valida");
                        break;
            }
            System.out.println("¿Desea seleccionar otra figura?");
            capturar.nextLine();
            respuesta = capturar.nextLine();
        } while (respuesta.equalsIgnoreCase("Si"));
        System.out.println("¡Programa finalizado por el usuario!");
        capturar.close();
    }
}