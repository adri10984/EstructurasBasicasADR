import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ej5Telefonos {
    public static void main(String[] args) {
        Map<String, String> telefonos = new HashMap<>();
        telefonos.put("Adrian", "677212090");
        telefonos.put("Claudio", "677212091");
        telefonos.put("Ferran", "677212092");
        telefonos.put("Roman", "677212093");
        telefonos.put("Pedro", "677212094");
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el nombre de un contacto: ");
        String contacto = sc.nextLine();
        System.out.println(telefonos.getOrDefault(contacto, "No existe el contacto"));
    }
}
