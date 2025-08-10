/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicajava;
import java.util.Scanner;

/**
 *
 * @author Marcos
 */
public class PracticaJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        System.out.println("Bienvenido al trabajo practico numero 1 de programacion 2.\n");
        Scanner input = new Scanner(System.in);
        /*
        //Creo el objeto saludo de la clase HelloWorld
        HelloWorld saludo = new HelloWorld();
        //invoco al objeto saludo y uso el metodo saludar
        saludo.saludar();
        
        // ACTIVIDAD 3
        String nombre = "Marcos";
        int edad = 25;
        double altura = 1.80;
        boolean estudiante = true;
        
        System.out.println("Output actividad 3:");
        System.out.println("Nombre: "+nombre+"\nEdad: "+edad+"\nAltura: "+altura+"\nEstudiante: "+ estudiante);
        
        // ACTIVIDAD 4
        System.out.println("\nComienzo actividad 4:");
        System.out.println("Ingrese su nombre: ");
        nombre = input.nextLine();
        System.out.println("\nIngrese su edad: ");
        edad = Integer.parseInt(input.nextLine());
        System.out.println("\nOutput Actividad 4:");
        System.out.println("Nombre: "+nombre+" Edad: "+edad);
        
        //ACTIVIDAD 5
        System.out.println("\nComienzo actividad 5:");
        */
        int n1, n2;
        /*
        //Solicito datos
        System.out.println("Ingrese un numero: ");
        n1 = Integer.parseInt(input.nextLine());
        System.out.println("Ingrese otro numero: ");
        n2 = Integer.parseInt(input.nextLine());
        //Trabajo con los datos
        //suma
        int suma = n1 + n2;
        //resta
        int resta = n1 - n2;
        //multiplicacion
        int producto = n1 * n2;
        //division
        double division = (double)n1 / n2;
        System.out.println("Suma: "+suma+"\nresta:"+resta+"\nproducto: "+producto+"\ndivision: "+division);
        
        // ACTIVIDAD 6
        System.out.println("\nComienzo actividad 6:");
        System.out.println("Nombre: Juan Pérez");
        System.out.println("Edad: 30 años");
        System.out.println("Dirección: \"Calle Falsa 123\"");
        */
        // ACTIVIDAD 7
          System.out.println("\nComienzo actividad 7:");
        int x = 10; // Línea 1  
        x = x + 5; // Línea 2  
        System.out.println(x); // Línea 3 
        // la linea 1, es una instruccion, Porque declara una variable x y le asigna el valor 10.
        // La linea 2, es una expresion, porque se realiza una operacion y luego asignacion de valor a x.
        
        // ACTIVIDAD 8
        System.out.println("\nComienzo actividad 8:");
        System.out.println("Ingrese un numero: ");
        int numero1 = Integer.parseInt(input.nextLine());

        System.out.println("Ingrese otro numero: ");
        int numero2 = Integer.parseInt(input.nextLine());
        int divisionEntero = numero1 / numero2;
        System.out.print(divisionEntero+"\n");
        
        // PROBAMOS EL MISMO CODIGO CON DOUBLE
        System.out.println("Ingrese un numero: ");
        double num1 = Integer.parseInt(input.nextLine());
        System.out.println("Ingrese otro numero: ");
        double num2 = Integer.parseInt(input.nextLine());
        
        double divEntero = num1 / num2;
        System.out.println(divEntero);
        // FIN ACTIVIDAD 8
        
        /*
        ACTIVIDAD 9
        public class ErrorEjemplo { 
        public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        System.out.print("Ingresa tu nombre: "); 
        String nombre = scanner.nextInt(); // ERROR 
        System.out.println("Hola, " + nombre); 
        } 
        }
        
        DETALLE DEL ERROR:
        - Se utiliza erroneamente scanner.nextInt.
        - Debe utilizarse scanner.nextLine();
        - linea correcta: String nombre = scanner.nextLine(); 
        */
        
        /*
        ACTIVIDAD 10
        int a = 5; 
        int b = 2; 
        int resultado = a / b; 
        System.out.println("Resultado: " + resultado);
        */
        // PRUEBA DE ESCRITORIO
        int a = 5; 
        int b = 2; 
        int resultado = a / b; 
        System.out.println("Resultado: " + resultado);
        /*
        ---------------------------------------------
        | Línea de código                       | a | b | resultado | Salida                |
        ---------------------------------------------
        | int a = 5;                             | 5 | - |    -      | -                    |
        | int b = 2;                             | 5 | 2 |    -      | -                    |
        | int resultado = a / b;                 | 5 | 2 |    2      | -                    |
        | System.out.println("Resultado: " + resultado); | 5 | 2 |    2      | Resultado: 2     |
        ---------------------------------------------
        */
        
    }
}
// ACTIVIDAD 2
//2. Creo la clase Helloworld;
class HelloWorld {   
    public void saludar(){
        System.out.println("Output actividad 2:");
        System.out.println("¡Hola, Java! \n");
    }
}



