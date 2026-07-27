//Mi primer método propio
import java.util.Scanner;
public class Ejercicio7 {
    static boolean esMayorDeEdad(int edad) {
        return edad >= 18;
    }
    static void saludar() {
        System.out.println("¡Bienvenido a Programación III!");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        saludar();
        System.out.print("Introduce tu edad: ");
        int edad = sc.nextInt();
        System.out.println(esMayorDeEdad(edad));
        sc.close();
}
}

