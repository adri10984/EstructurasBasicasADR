import java.util.*;

public class EjVotos {
    public static void main(String[] args) {
        List<String> votos = new ArrayList<>(List.of("Laura", "pablo", " LAURA", "Iván", "Pablo ", "laura", "iván", "Nerea", "pablo", "Laura"));
        Map<String, Integer> votosPorCont = new HashMap<>();
        for(String voto : votos) {
            voto = voto.toUpperCase();
            voto = voto.trim();
            votosPorCont.put(voto, votosPorCont.getOrDefault(voto, 0) + 1);
        }
        System.out.println(votosPorCont);


    }
}
