public class BusquedaBinariaRecursiva {

    // TODO 3: Implementar búsqueda binaria recursiva llamando al método auxiliar buscarRecursivo.
    // Mide el tiempo con System.nanoTime() desde buscar() y acumula las comparaciones en contador[0].
    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        int[] contador = new int[1];
        long tiempoInicio = System.nanoTime();

        int indice = buscarRecursivo(datos, objetivo, 0, datos.length - 1, contador);

        long tiempo = System.nanoTime() - tiempoInicio;
        return new ResultadoBusqueda(indice, contador[0], tiempo);
    }

    @SuppressWarnings("unused")
    private int buscarRecursivo(int[] datos, int objetivo, int inicio, int fin, int[] contador) {
        if (inicio > fin) {
            return -1;
        }

        int medio = inicio + (fin - inicio) / 2;
        contador[0]++;

        if (datos[medio] == objetivo) {
            return medio;
        } else if (datos[medio] < objetivo) {
            return buscarRecursivo(datos, objetivo, medio + 1, fin, contador);
        } else {
            return buscarRecursivo(datos, objetivo, inicio, medio - 1, contador);
        }
    }
}


