import java.util.*;
import java.util.stream.Collectors;

public class ConNumeros {

    // Método para multiplicar todo lo de la lista por un número (el factor)
    public static void multiplicarElementos(ArrayList<Integer> numeros, int factor) {
        // Por si mandan la lista vacía o nula, que no truene
        if (numeros == null) return;

        // Usamos replaceAll con una lambda para cambiar cada valor por el nuevo
        numeros.replaceAll(n -> n * factor);
    }

    // Método para sacar los cuadrados de los pares sin que se repitan
    public static HashSet<Integer> obtenerCuadradosParesUnicos(ArrayList<Integer> numeros) {
        // Validamos que la lista exista
        if (numeros == null) return new HashSet<>();

        // Usamos streams para filtrar, elevar al cuadrado y guardar en un HashSet
        return numeros.stream()
                .filter(n -> n % 2 == 0)      // Primero checamos si es par
                .map(n -> n * n)              // Lo elevamos al cuadrado
                .collect(Collectors.toCollection(HashSet::new)); // Lo mandamos al set para quitar duplicados
    }

    // Método para que ningún número en el mapa pase de un límite (el tope)
    public static void limitarFrecuencias(HashMap<String, Integer> mapa, int tope) {
        // Siempre checar que el mapa no sea nulo
        if (mapa == null) return;

        // Recorremos el mapa y si el valor es mayor al tope, lo dejamos en el tope
        mapa.replaceAll((palabra, frecuencia) -> frecuencia > tope ? tope : frecuencia);
    }
}