import java.util.HashMap;
import java.util.Map;

public class Ej8Botin {
    public static void main(String[] args) {
        int participantes = 2;
        int[] billetes = {10, 20, 50, 200, 500};
        Map<Integer, String> cantidades = new HashMap<>();


        for (int i = 0; i < billetes.length; i++) {
            int participante = i % participantes;
            cantidades.put(participante, cantidades.getOrDefault(participante, "") + billetes[i] + " ");

        }
        System.out.println("Cantidades: " + cantidades);

    }
}
