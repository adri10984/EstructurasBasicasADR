import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ej2Altura {
    static List<Double> alturas = new ArrayList<>();
    public static void main(String[] args) {
        int cuantas = numeroAlumnos();
        leerAlturas(cuantas);
        System.out.println("Alturas: " + alturas);
        System.out.println("la media de altura es: " + calcularMedia(alturas));
        System.out.println("Alumnos altos hay: " + calcularAlumnosAlturaSuperior(alturas));
        System.out.println("Alumnos bajos hay: " +  calcularAlumnosAlturaInferior(alturas));
    }
    public static int numeroAlumnos(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el numero de alumnos");
        return sc.nextInt();
    }
    public static void leerAlturas(int cuantas){
        System.out.println("Ingrese la altura de los alumnos");
        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < cuantas; i++){
            alturas.add(sc.nextDouble());

        }
    }
    public static double calcularMedia(List<Double> alturas){
        double media = 0;
        for(int i = 0; i < alturas.size(); i++){
            media += alturas.get(i);
        }
        media = media / alturas.size();
        return media;
    }
    public static int calcularAlumnosAlturaSuperior(List<Double> alturas){
        int alumnosAltos = 0;
        for(int i = 0; i < alturas.size(); i++){
            if (alturas.get(i) > calcularMedia(alturas)){
                alumnosAltos++;
            }
        }
        return alumnosAltos;
    }
    public static int calcularAlumnosAlturaInferior(List<Double> alturas){
        int alumnosBajos = 0;
        for(int i = 0; i < alturas.size(); i++){
            if (alturas.get(i) < calcularMedia(alturas)){
                alumnosBajos++;
            }
        }
        return alumnosBajos;
    }
}
