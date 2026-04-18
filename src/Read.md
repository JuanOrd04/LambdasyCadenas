# Proyecto: Manipulación de Datos con Lambdas y Cadenas

### Descripción
Este proyecto consiste en la implementación de 10 métodos estáticos distribuidos en dos clases de utilidad (`ConNumeros` y `ConCadenas`). [cite_start]El objetivo es practicar el uso de expresiones lambdas, el método `replaceAll()`, `removeIf()`, y el procesamiento de colecciones (List, Set, Map)
### [cite_start]Lista de Métodos
1. [cite_start]**multiplicarElementos**: Usa `replaceAll` para multiplicar una lista de números por un factor[cite: 10].
2. [cite_start]**filtrarCadenas**: Elimina palabras que inician con una letra específica o son más cortas que N[cite: 12].
3. [cite_start]**convertirAMayusculas**: Transforma una lista de palabras a mayúsculas usando `map()`[cite: 14].
4. [cite_start]**obtenerCuadradosParesUnicos**: Filtra pares, calcula su cuadrado y los guarda en un `HashSet`[cite: 16].
5. [cite_start]**generarMapaLongitudes**: Crea un mapa donde la clave es la palabra y el valor su longitud[cite: 19].
6. [cite_start]**imprimirCatalogoConDescuento**: Muestra productos con un 10% de descuento usando `forEach`[cite: 22].
7. [cite_start]**contarFrecuencias**: Construye un mapa de frecuencias usando el método `merge()`[cite: 26].
8. [cite_start]**filtrarPorFrecuencia**: Filtra un mapa para obtener palabras con una frecuencia mínima[cite: 28].
9. [cite_start]**procesarFraseLarga**: Divide una frase, filtra por tamaño y elimina duplicados con un `Set`[cite: 30].
10. [cite_start]**limitarFrecuencias**: Usa `replaceAll` en un mapa para que ningún valor supere un límite N[cite: 32].

### [cite_start]Instrucciones de Compilación y Ejecución
1. Clona el repositorio.
2. Abre una terminal en la carpeta `src`.
3. Compila los archivos:

ejemplos de compilacion

1. Multiplicar por 10:
   Antes: [1, 2, 3, 4, 5]
   Despues: [10, 20, 30, 40, 50]

2. Borrar si empieza con 'a' o mide menos de 3:
   Antes: [uabc, ing, java, a, it]
   Despues: [uabc, ing, java]