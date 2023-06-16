package Reto1.Principal;
import Reto1.Salud.Persona;
public class Inicio {
    public static void main(String[] args) {
        // Instanciar la clase o crear el objeto
        Persona individuos = new Persona();
        // Invocar o llamar un metodo
        individuos.pedirDatos();
        individuos.mostrarPersona();
        individuos.calcularImc();
        individuos.mayorEdad();    
    }
}