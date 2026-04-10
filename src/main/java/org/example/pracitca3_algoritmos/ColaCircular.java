package org.example.pracitca3_algoritmos;

public class ColaCircular<T> {
    private T[] cola;
    private int inicio;
    private int fin;
    private int max;
    private int size;          // número actual de elementos

    public ColaCircular(int max) {
        this.max = max;
        this.cola = (T[]) new Object[max];
        this.inicio = 0;
        this.fin = 0;
        this.size = 0;
    }

    public ColaCircular() {
        this(10);
    }

    public void insertar(T obj) {
        if (size == max) {
            System.out.println("desbordamiento");
            return;
        }
        cola[fin] = obj;
        fin = (fin + 1) % max;
        size++;
    }

    public T eliminar() {
        if (size == 0) {
            System.out.println("subdesbordamiento");
            return null;
        }
        T obj = cola[inicio];
        cola[inicio] = null;
        inicio = (inicio + 1) % max;
        size--;
        return obj;
    }

    public T verUltimo() {
        if (size == 0) return null;
        int lastIndex = (fin - 1 + max) % max;
        return cola[lastIndex];
    }

    public boolean colaLlena() {
        return size == max;
    }

    public boolean colaVacia() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int index = inicio;
        for (int i = 0; i < size; i++) {
            sb.append(cola[index]);
            index = (index + 1) % max;
        }
        return sb.toString();
    }

    // Devuelve solo los elementos reales, en orden FIFO
    public Object[] toArray() {
        Object[] result = new Object[size];
        int index = inicio;
        for (int i = 0; i < size; i++) {
            result[i] = cola[index];
            index = (index + 1) % max;
        }
        return result;
    }
}