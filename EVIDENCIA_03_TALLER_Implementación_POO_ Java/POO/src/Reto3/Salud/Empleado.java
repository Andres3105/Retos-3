package Reto3.Salud;
public class Empleado extends Persona {
    private String cargo;
    private double valorhora;
    private int horastrabajadas;
    private String departamento;

    public Empleado(){
    }

    public Empleado(String tipoDoc, int documento, String nombre, String apellido, String cargo, int horastrabajadas, double valorhora){
        super(tipoDoc, documento, nombre, apellido);
        this.cargo = cargo;
        this.horastrabajadas = horastrabajadas;
        this.valorhora = valorhora;
    }

    public void calcularHonorarios(String tipoDoc, int documento, String nombre, String apellido, String cargo, int horastrabajadas, double valorhora) {
        double reteica = (((valorhora*horastrabajadas)*0.966)/100);
        double honorarios = (valorhora*horastrabajadas)-reteica;
        System.out.println("Tipo Documento: " + tipoDoc + "\n" + "Numero de documento: " + documento + "\n"  + "Nombre: " + nombre + "\n" + "Apellido :" + apellido + "\n" + "Cargo: " + cargo + "\n" + "Horas trabajas: " + horastrabajadas + "\n" + "Valor de la hora: " + valorhora + "\n" + "Total a pagar: " + honorarios);
    }
}