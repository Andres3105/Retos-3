package Reto3.Salud;
import java.util.*;
public class Persona {
    private String tipoDoc;
    private int documento;
    private String nombre;
    private String apellido;
    private double peso;
    private double estatura;
    private int edad;
    private String sexo;
    Scanner capturar = new Scanner(System.in);

    public Persona(){
    }

    public Persona(String tipoDoc, int documento, String nombre, String apellido){
        this.tipoDoc = tipoDoc;
        this.documento = documento;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getTipoDoc() {
        return tipoDoc;
    }

    public void setTipoDoc(String tipoDoc) {
        this.tipoDoc = tipoDoc;
    }

    public int getDocumento() {
        return documento;
    }

    public void setDocumento(int documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getEstatura() {
        return estatura;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void pedirDatos(){
        System.out.println("¡Buenos dias! Por favor rellene los datos que se le van a solicitar :)");
        System.out.println("Tipo de documento: ");
        tipoDoc = capturar.nextLine();
        System.out.println("Numero de documento de identidad: ");
        documento = capturar.nextInt();
        capturar.nextLine();
        System.out.println("Nombre: ");
        nombre = capturar.nextLine();
        System.out.println("Apellido: ");
        apellido = capturar.nextLine();
        System.out.println("Peso: ");
        peso = capturar.nextDouble();
        System.out.println("Estatura: ");
        estatura = capturar.nextDouble();
        System.out.println("Edad: ");
        edad = capturar.nextInt();
        capturar.nextLine();
        System.out.println("Sexo (Masculino) o (Femenino): ");
        sexo = capturar.nextLine();
    }

    public void mostrarPersona(){
        System.out.println("Su tipo de documento ingresado es " + tipoDoc);
        System.out.println("Su documento de identidad ingresado es " + documento);
        System.out.println("Su nombre ingresado es " + nombre);
        System.out.println("Su apellido ingresado es " + apellido);
        System.out.println("Su peso ingresado es " + peso + " kg");
        System.out.println("Su estatura ingresada es " + estatura + " m");
        System.out.println("Su edad ingresada es " + edad + " años");
        System.out.println("Su sexo ingresado es " + sexo);
    }
    public void calcularImc(){
        double imc;
        estatura = Math.pow(estatura,2);
        imc= (peso/estatura);
        if (imc<20) {
            System.out.println("Su indice de masa corporal es de " + imc + " por lo que el peso esta por debajo de lo ideal");
        } else if (imc>=20 && imc<=25){
            System.out.println("Su indice de masa corporal es de " + imc + " por lo que el peso es ideal");
        } else {
            System.out.println("Su indice de masa corporal es de " + imc + " por lo cual tiene sobrepeso");
        }
    }

    public void mayorEdad(){
        if (edad>=18) {
            System.out.println("Su edad es de " + edad + " años " + "por lo cual usted es mayor de edad");
        } else if (edad>=0 && edad<=17) {
            System.out.println("Su edad es de " + edad + " años " + " por lo cual usted es menor de edad");
        } else {
            System.out.println("Su edad es de " + edad + " años " + " ¡Por favor! ¡Ingrese una edad valida!");
        }
    }
}

