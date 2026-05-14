import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class App {

    public static void main(String[] args) {
        String[][] matriz = {
                {"Java", "Python", "Java"},
                {"C++", "Java", "Go"},
                {"Java", "Rust", "Java"}
        };
        String terminoBusqueda = "Java";

        System.out.println("Iniciando búsqueda concurrente del término: \"" + terminoBusqueda + "\"");

        ExecutorService executor = Executors.newFixedThreadPool(matriz.length);
        List<Future<Integer>> resultadosParciales = new ArrayList<>();

        try {
            for (int i = 0; i < matriz.length; i++) {
                final int filaIndex = i;
                final String[] fila = matriz[i];

                Callable<Integer> tarea = () -> {
                    int contador = 0;
                    for (String palabra : fila) {
                        if (palabra != null && palabra.equalsIgnoreCase(terminoBusqueda)) {
                            contador++;
                        }
                    }
                    System.out.println("Hilo-" + filaIndex + " finalizado. Encontrados: " + contador);
                    return contador;
                };

                resultadosParciales.add(executor.submit(tarea));
            }

            int resultadoTotal = 0;
            for (Future<Integer> futuro : resultadosParciales) {
                try {
                    resultadoTotal += futuro.get();
                } catch (InterruptedException | ExecutionException e) {
                    System.err.println("Error al obtener resultado del hilo: " + e.getMessage());
                }
            }

            System.out.println("Resultado Total: La palabra \"" + terminoBusqueda + "\" aparece " + resultadoTotal + " veces.");

        } finally {
            executor.shutdown();
        }
    }
}