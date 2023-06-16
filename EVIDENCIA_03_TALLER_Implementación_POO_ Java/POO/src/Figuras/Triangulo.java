package Figuras;
import java.util.*;

public class Triangulo extends Figura {
    private int base;
    private int altura;

    public Triangulo(){
    }

    public int getBase() {
        return base;
    }

    public void setBase(int base) {
        this.base = base;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public void registrarDatos(){
        Scanner capturar = new Scanner(System.in);
        System.out.println("Ingrese la base ");
        base = capturar.nextInt();
        System.out.println("Ingrese la altura ");
        altura = capturar.nextInt();
    }

    public void calcularArea(){
        double area = base*altura/2;
        System.out.println("El area del triangulo es " + area);
    }
}