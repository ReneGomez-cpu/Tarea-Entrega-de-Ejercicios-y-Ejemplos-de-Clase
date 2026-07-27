//Leyendo datos del usuario
import java.util.Scanner;
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cómo te llamas? ");
        String nombre = sc.nextLine();
        System.out.print("\n¿Qué edad tienes? ");
        int edad = sc.nextInt();
        System.out.println("\nHola " + nombre);
    }
}
