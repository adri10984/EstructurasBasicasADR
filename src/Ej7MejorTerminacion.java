import java.util.*;

public class Ej7MejorTerminacion {
    public static void main(String[] args) {

        String[] boletos = {"00004", "03847", "39804"};
        Map<Character, Integer> terminaciones = new HashMap<>();
        //Esto recorre el array asignando cada valor dentro de él a la variable voleto
        for (String boleto : boletos) {

            // .put crea la clave que sería la ult posición del string
            terminaciones.put(boleto.charAt(boleto.length() - 1),
                    terminaciones.getOrDefault(boleto.charAt(boleto.length() - 1), 0) + 1);
        }
        System.out.println(terminaciones);
    }
}
