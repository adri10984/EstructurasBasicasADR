import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Ej1Coches {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Añade marcas de coches");
        String marca;
        List<String> coches = new ArrayList<>();

        do {
            marca = sc.nextLine();
            coches.add(marca);
        } while (!marca.isEmpty());

        Collections.sort(coches);

        for (String coche : coches) {
            System.out.println(coche);
        }
    }
}
