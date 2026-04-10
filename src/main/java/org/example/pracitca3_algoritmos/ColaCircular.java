package org.example.pracitca3_algoritmos;

public class ColaCircular<T> {
    private T[] cola;
    private int inicio;
    private int fin;
    private int max;
    private int tamano;

    public ColaCircular(int max) {
        this.max = max;
        this.cola = (T[]) new Object[max];
        this.inicio = 0;
        this.fin = 0;
        this.tamano = 0;
    }

    public ColaCircular() {
        this(10);
    }

    public void insertar(T obj) {
        if (colaLlena()) {
            System.out.println("Desbordamiento");
            return;
        }
        cola[fin] = obj;
        fin = (fin + 1) % max;
        tamano++;
    }

    public T eliminar() {
        if (colaVacia()) {
            System.out.println("Subdesbordamiento");
            return null;
        }
        T obj = cola[inicio];
        cola[inicio] = null;
        inicio = (inicio + 1) % max;
        tamano--;
        return obj;
    }

    public T verUltimo() {
        if (tamano == 0) return null;
        int lastIndex = (fin - 1 + max) % max;
        return cola[lastIndex];
    }

    public boolean colaLlena() {
        return tamano == max;
    }

    public boolean colaVacia() {
        return tamano == 0;
    }

    public int getTamano() {
        return tamano;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int index = inicio;
        for (int i = 0; i < tamano; i++) {
            sb.append(cola[index]);
            index = (index + 1) % max;
        }
        return sb.toString();
    }

    public Object[] toArray() {
        Object[] result = new Object[tamano];
        int index = inicio;
        for (int i = 0; i < tamano; i++) {
            result[i] = cola[index];
            index = (index + 1) % max;
        }
        return result;
    }
}