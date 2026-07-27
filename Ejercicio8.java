//Mi primera ArrayList
import java.util.ArrayList;
public class Ejercicio8 {
    public static void main(String[] args) {
        ArrayList<String> materias = new ArrayList<>();
        materias.add("Programación III");
        materias.add("Matematica IV");
        materias.add("Quimica");
        for (int i = 0; i < materias.size(); i++) {
            System.out.println(materias.get(i));
        }
    }
}