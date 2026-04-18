import java.util.*;
import java.util.stream.Collectors;

public class ConCadenas {

    // Método para borrar palabras que empiezan con una letra o son muy cortas
    public static void filtrarCadenas(ArrayList<String> lista, char letra, int n) {
        if (lista == null) return;
        // Usamos removeIf para quitar lo que no cumpla la condición
        lista.removeIf(s -> s.startsWith(String.valueOf(letra)) || s.length() < n);
    }

    // Para pasar toda la lista a mayúsculas usando Streams
    public static ArrayList<String> convertirAMayusculas(ArrayList<String> lista) {
        if (lista == null) return new ArrayList<>();
        return lista.stream()
                .map(String::toUpperCase) // Pasamos cada palabra a MAYÚSCULAS
                .collect(Collectors.toCollection(ArrayList::new)); // Guardamos en lista nueva
    }

    // Creamos un mapa donde la clave es la palabra y el valor es cuántas letras tiene
    public static HashMap<String, Integer> generarMapaLongitudes(ArrayList<String> palabras) {
        if (palabras == null) return new HashMap<>();
        return palabras.stream()
                .collect(Collectors.toMap(
                        p -> p, // La palabra es la llave
                        String::length, // El largo es el valor
                        (existente, reemplazo) -> existente, // Por si hay repetidas, dejamos la primera
                        HashMap::new));
    }

    // Imprimimos los productos pero aplicando un 10% de descuento
    public static void imprimirCatalogoConDescuento(HashMap<String, Double> inventario) {
        if (inventario == null) return;
        // Usamos forEach para recorrer llave y valor al mismo tiempo
        inventario.forEach((prod, precio) ->
                System.out.println("Producto: " + prod + " | Precio c/desc: $" + (precio * 0.9)));
    }

    // Contamos cuántas veces sale cada palabra usando merge
    public static HashMap<String, Integer> contarFrecuencias(ArrayList<String> palabras) {
        HashMap<String, Integer> mapa = new HashMap<>();
        if (palabras != null) {
            // Si la palabra ya esta le sumamos 1, si no, inicia en 1
            palabras.forEach(p -> mapa.merge(p, 1, Integer::sum));
        }
        return mapa;
    }

    // Filtramos el mapa para sacar solo las palabras que se repiten mucho
    public static ArrayList<String> filtrarPorFrecuencia(HashMap<String, Integer> mapa, int min) {
        if (mapa == null) return new ArrayList<>();
        return mapa.entrySet().stream()
                .filter(entry -> entry.getValue() >= min) // Filtramos por la cantidad de veces que sale
                .map(Map.Entry::getKey) // Solo nos quedamos con la pura palabra
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // Limpiamos una frase: quitamos cortas, pasamos a minúsculas y quitamos duplicados
    public static HashSet<String> procesarFraseLarga(String frase, int n) {
        if (frase == null || frase.isEmpty()) return new HashSet<>();
        // Partimos la frase por espacios y procesamos con streams
        return Arrays.stream(frase.split(" "))
                .filter(p -> p.length() >= n) // Solo palabras de N letras o más
                .map(String::toLowerCase) // Todo a minúsculas para que sean iguales
                .collect(Collectors.toCollection(HashSet::new)); // El HashSet borra las repetidas solito
    }
}