import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TAREA LAMBDAS Y CADENAS ===\n");

        // 1. El Multiplicador
        ArrayList<Integer> nums1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        System.out.println("1. Multiplicador (se multiplica por 10):");
        System.out.println("   Antes: " + nums1);
        ConNumeros.multiplicarElementos(nums1, 10);
        System.out.println("   Después: " + nums1);

        // Caso Edge: Lista vacía
        ArrayList<Integer> vaciaNums = new ArrayList<>();
        ConNumeros.multiplicarElementos(vaciaNums, 10);
        System.out.println("   Caso Edge (Vacía): " + vaciaNums);


        // 2. El Filtro Selectivo
        ArrayList<String> palabras2 = new ArrayList<>(Arrays.asList("arbol", "casa", "avion", "sol", "a"));
        System.out.println("\n2. Filtro Selectivo (Empieza con 'a' o mas largo < 4):");
        System.out.println("   Antes: " + palabras2);
        ConCadenas.filtrarCadenas(palabras2, 'a', 4);
        System.out.println("   Después: " + palabras2);


        // 3. Conversor de Mayúsculas
        ArrayList<String> palabras3 = new ArrayList<>(Arrays.asList("carro", "telefono", "juego"));
        System.out.println("\n3. Conversor de Mayúsculas:");
        System.out.println("   Antes: " + palabras3);
        ArrayList<String> mayus = ConCadenas.convertirAMayusculas(palabras3);
        System.out.println("   Después: " + mayus);


        // 4. Cuadrados Únicos
        ArrayList<Integer> nums4 = new ArrayList<>(Arrays.asList(2, 4, 2, 6, 3, 5));
        System.out.println("\n4. Cuadrados de Pares Únicos:");
        System.out.println("   Entrada: " + nums4);
        HashSet<Integer> cuadrados = ConNumeros.obtenerCuadradosParesUnicos(nums4);
        System.out.println("   Resultado (HashSet): " + cuadrados);


        // 5. Mapa de Longitudes
        ArrayList<String> palabras5 = new ArrayList<>(Arrays.asList("mar", "oceano", "rio"));
        System.out.println("\n5. Mapa de Longitudes:");
        HashMap<String, Integer> mapaLong = ConCadenas.generarMapaLongitudes(palabras5);
        System.out.println("   Resultado: " + mapaLong);


        // 6. Modificador de Inventario
        HashMap<String, Double> inventario = new HashMap<>();
        inventario.put("Laptop", 1000.0);
        inventario.put("Mouse", 50.0);
        System.out.println("\n6. Modificador de Inventario (Catálogo con 10% desc):");
        ConCadenas.imprimirCatalogoConDescuento(inventario);


        // 7. Contador de Frecuencias
        ArrayList<String> palabras7 = new ArrayList<>(Arrays.asList("azul", "rojo", "azul", "verde", "rojo", "azul"));
        System.out.println("\n7. Contador de Frecuencias:");
        HashMap<String, Integer> frecuencias = ConCadenas.contarFrecuencias(palabras7);
        System.out.println("   Mapa generado: " + frecuencias);


        // 8. Clasificador de Palabras
        System.out.println("\n8. Clasificador (Filtro frecuencia >= 2):");
        ArrayList<String> frecuentes = ConCadenas.filtrarPorFrecuencia(frecuencias, 2);
        System.out.println("   Palabras que cumplen: " + frecuentes);


        // 9. Deduplicación de Palabras
        String frase = "hola mundo el dia de hoy voy a jugar en mi mundo";
        System.out.println("\n9. duplicación de frase (Largo >= 4):");
        System.out.println("   Frase: " + frase);
        HashSet<String> unicas = ConCadenas.procesarFraseLarga(frase, 4);
        System.out.println("   HashSet resultante: " + unicas);


        // 10. El Tope de Frecuencias
        HashMap<String, Integer> mapa10 = new HashMap<>();
        mapa10.put("error", 15);
        mapa10.put("warning", 3);
        mapa10.put("info", 20);
        System.out.println("\n10. Tope de Frecuencias (Máximo 10):");
        System.out.println("   Antes: " + mapa10);
        ConNumeros.limitarFrecuencias(mapa10, 10);
        System.out.println("   Después: " + mapa10);

    }
}