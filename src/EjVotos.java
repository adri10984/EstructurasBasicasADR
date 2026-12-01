import java.util.*;

public class EjVotos {
    public static void main(String[] args) {
        List<String> votos = new ArrayList<>(List.of("Laura", "pablo", " LAURA", "Iván", "Pablo ", "laura", "iván", "Nerea", "pablo", "Laura"));
        Map<String, Integer> votosPorCont = new HashMap<>();
        //El for-each utiliza una variable voto que va tomando el valor de cada elemento.
        for(String voto : votos) {
            voto = voto.toUpperCase(); // Todos a mayusculas de manera individual
            voto = voto.trim(); //Elimina espacios
            votosPorCont.put(voto, votosPorCont.getOrDefault(voto, 0) + 1); // Cuenta cada voto
        }
        System.out.println(votosPorCont);

        String ganador = "";
        int votosMax = 0;

        // Recorremos el HashMap con entrySet() para acceder a cada candidato (getKey)
        for (Map.Entry<String, Integer> entry : votosPorCont.entrySet()) {
            // Y sus votos (getValue()). Si supera el máximo anterior, actualizamos
            if (entry.getValue() > votosMax) {
                // tanto el número máximo de votos como el nombre del ganador.
                votosMax = entry.getValue();
                ganador = entry.getKey();
            }
        }
        System.out.println("El ganador/a es: " + ganador);

    }
}
