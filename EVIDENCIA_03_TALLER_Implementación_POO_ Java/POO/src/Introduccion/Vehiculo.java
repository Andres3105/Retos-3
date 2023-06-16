package Introduccion;
import java.util.*;
public class Vehiculo {
    //Atributos
    //Modificador de acceso privado
    private int idMarca;
    // Modificador de acceso por default
    private String nombre;
    // Modificador de accceso publico
    private int modelo;
    // Modificador de acceso por default
    private String paisdeOrigen;
    
    Scanner capturar = new Scanner(System.in);

    public int getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(int idMarca) {
        this.idMarca = idMarca;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getModelo() {
        return modelo;
    }

    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    public String getPaisdeOrigen() {
        return paisdeOrigen;
    }

    public void setPaisdeOrigen(String paisdeOrigen) {
        this.paisdeOrigen = paisdeOrigen;
    }

    // Metodo constructor vacio
    public Vehiculo() {

    }

    public void registrarVehiculo (){
        System.out.println("Ingrese el id de su marca");
        idMarca = capturar.nextInt();
        capturar.nextLine();
        System.out.println("Ingrese el tipo de su vehiculo");
        nombre = capturar.nextLine();
        System.out.println("Ingrese el modelo de su vehiculo");
        modelo = capturar.nextInt();
        capturar.nextLine();
        System.out.println("Ingrese el pais de origen de su marca");
        paisdeOrigen = capturar.nextLine();
    }

    public void mostrarVehiculo (){
        System.out.println("El id de su marca es: "+idMarca);
        System.out.println("El nombre de su marca es: "+nombre);
        System.out.println("El modelo de su marca es: "+modelo);
        System.out.println("El pais de origen de su marca es: "+paisdeOrigen);
    }

    //Calcular Edad
    public void calcularEdad (int añoNaci){
        int edad=0;
        Scanner capturar = new Scanner(System.in);
        System.out.println("Ingrese el año actual");
        int año = capturar.nextInt();
        edad=año-añoNaci;
        System.out.println("Tu edad es " + edad + " años");
    }
}