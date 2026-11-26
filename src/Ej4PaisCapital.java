import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Ej4PaisCapital {
    public static void main(String[] args) {
        Map<String, String> paises = new HashMap<>();
        paises.put("España", "Madrid");
        paises.put("Francia", "Paris");
        paises.put("Japón", "Tokio");
        paises.put("Alemania", "Berlín");
        paises.put("Italia", "Roma");
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el nombre de un pais: ");
        String pais = sc.nextLine();
        System.out.println(paises.getOrDefault(pais, "No existe el país " + pais));
    }
}
