
public class ListaOrdenada<T extends Comparable<T>> {

    private Object[] elementos;  // array interno
    private int tamanio;
    private static final int CAPACIDAD_INICIAL = 16;

    public ListaOrdenada() {
        this.elementos = new Object[CAPACIDAD_INICIAL];
        this.tamanio = 0;
    }

    public void insertar(T elemento) {
        if (tamanio == elementos.length) {
            ampliarCapacidad();
        }


        int posicion = 0;
        while (posicion < tamanio && obtener(posicion).compareTo(elemento) <= 0) {
            posicion++;
        }


        for (int i = tamanio; i > posicion; i--) {
            elementos[i] = elementos[i - 1];
        }

        elementos[posicion] = elemento;
        tamanio++;
    }


    public boolean eliminar(T elemento) {
        for (int i = 0; i < tamanio; i++) {
            if (obtener(i).compareTo(elemento) == 0 && obtener(i).equals(elemento)) {
                // Desplazamos elementos a la izquierda
                for (int j = i; j < tamanio - 1; j++) {
                    elementos[j] = elementos[j + 1];
                }
                elementos[tamanio - 1] = null;
                tamanio--;
                return true;
            }
        }
        return false;
    }


    @SuppressWarnings("unchecked")
    public T obtener(int indice) {
        if (indice < 0 || indice >= tamanio) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        }
        return (T) elementos[indice];
    }


    public int getTamanio() {
        return tamanio;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }


    private void ampliarCapacidad() {
        Object[] nuevo = new Object[elementos.length * 2];
        for (int i = 0; i < tamanio; i++) {
            nuevo[i] = elementos[i];
        }
        elementos = nuevo;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamanio; i++) {
            sb.append(elementos[i]);
            if (i < tamanio - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}