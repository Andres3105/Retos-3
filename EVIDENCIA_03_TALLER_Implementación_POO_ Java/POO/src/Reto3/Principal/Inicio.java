package Reto3.Principal;

import Reto3.Salud.Persona;
import Reto3.Salud.Empleado;
public class Inicio {
    public static void main(String[] args) {
        Persona persona = new Persona();
        Empleado empleado = new Empleado();
        System.out.println("Estos son sus datos ingresados: ");
        empleado.calcularHonorarios("TI", 1028480216, "Andres", "Bohorquez", "Administrador", 50, 5000);
    }
}