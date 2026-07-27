//Arreglo de calificaciones
public class Ejercicio6 {
    public static void main(String[] args) {
        int[] calificaciones = {8, 6, 10, 7, 9};
        int suma = 0;
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println(calificaciones[i]);
            suma += calificaciones[i];
        }
        double promedio = (double) suma / calificaciones.length;
        System.out.println("Promedio: " + promedio);
    }
}
