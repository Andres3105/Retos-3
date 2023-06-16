package Figuras;
public class Ejecucion {
    public static void main(String[] args) {
        Cuadrado cu = new Cuadrado();
        cu.registrarDatos();
        cu.calcularArea();

        Triangulo t = new Triangulo();
        t.registrarDatos();
        t.calcularArea();

        Rectangulo r = new Rectangulo();
        r.registrarDatos();
        r.calcularArea();

        Circulo ci = new Circulo();
        ci.registrarDatos();
        ci.calcularArea();
    }
}
