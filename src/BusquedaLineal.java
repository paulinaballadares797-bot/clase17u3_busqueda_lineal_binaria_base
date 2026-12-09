public class BusquedaLineal {

    // TODO 1: Implementar búsqueda lineal contando comparaciones y midiendo tiempo con System.nanoTime().
    // Recorre datos[0..datos.length-1]. Si encuentra objetivo, retorna ResultadoBusqueda(i, comparaciones, tiempo).
    // Si no encuentra objetivo, retorna ResultadoBusqueda(-1, comparaciones, tiempo).
    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        int comparaciones = 0;
        long inicio = System.nanoTime();

        for (int i = 0; i < datos.length; i++) {
            comparaciones++;
            if (datos[i] == objetivo) {
                long tiempo = System.nanoTime() - inicio;
                return new ResultadoBusqueda(i, comparaciones, tiempo);
            }
        }

        long tiempo = System.nanoTime() - inicio;
        return new ResultadoBusqueda(-1, comparaciones, tiempo);
    }
}
