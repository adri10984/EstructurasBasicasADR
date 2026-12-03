import java.io.*;
import java.util.*;

public class Ej11CountCountries {
    public static void main(String[] args) throws IOException {

        //Devuelve el mapa entero
        System.out.println(countCountries());

        //Devuelve el valor del elemento que queremos, si no existe devuelve 0
        System.out.println(countCountries().getOrDefault("Alemania", 0));
    }
    public static Map<String, Integer> countCountries() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("resources/Colfuturo-Seleccionados.csv"));
        String line;
        String[] datos;
        String pais;

        // Clave: país. Valor: cantidad de alumnos.
        Map<String, Integer> paises = new HashMap<>();

        // Saltamos la primera línea (encabezados).
        reader.readLine();

        // Leemos cada línea hasta llegar al final del archivo.
        while ((line = reader.readLine())!=null) {

            //Trabajar con line
            datos = line.split(",");
            pais = datos[6];

            // Consultamos el contador anterior y sumamos 1.
            paises.put(pais, paises.getOrDefault(pais, 0) + 1);
        }
        reader.close();
        return paises;
    }
}
