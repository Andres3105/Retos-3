package Reto1.Salud;
import java.util.*;;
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

    public void pedirDatos(){
        System.out.println("¡Buenos dias! Por favor rellene los datos que se le van a solicitar :)");
        System.out.println("Ingrese el tipo de documento");
        tipoDoc = capturar.nextLine();
        System.out.println("Ingrese su documento de identidad");
        documento = capturar.nextInt();
        capturar.nextLine();
        System.out.println("Ingrese su nombre");
        nombre = capturar.nextLine();
        System.out.println("Ingrese su apellido");
        apellido = capturar.nextLine();
        System.out.println("Ingrese su peso");
        peso = capturar.nextDouble();
        System.out.println("Ingrese su estatura");
        estatura = capturar.nextDouble();
        System.out.println("Ingrese su edad");
        edad = capturar.nextInt();
        capturar.nextLine();
        System.out.println("Ingrese su sexo");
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