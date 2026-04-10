package org.example.pracitca3_algoritmos;

public class ColaCircular<T> {

    private T[] cola;
    private int inicio;
    private int fin;

    public ColaCircular(int capacidad) {
        cola = (T[]) new Object[capacidad];
        inicio = -1;
        fin = -1;
    }

    public ColaCircular() {
        cola = (T[]) new Object[5];
        inicio = -1;
        fin = -1;
    }

    public void insertarCircular(T dato){
        if ((fin == cola.length - 1 && inicio == 0) || (fin + 1 == inicio)) {
            System.out.println("Desbordamiento");
            return;
        }

        if (inicio == -1) {
            inicio = 0;
            fin = 0;
        } else {
            if (fin == cola.length - 1) {
                fin = 0;
            } else {
                fin++;
            }
        }

        cola[fin] = dato;
    }

    public T eliminarCircular(){
        T dato = null;

        if (inicio == -1) {
            System.out.println("Subdesbordamiento");
            return null;
        }

        dato = cola[inicio];

        if (inicio == fin) {
            inicio = -1;
            fin = -1;
        } else {
            if (inicio == cola.length - 1) {
                inicio = 0;
            } else {
                inicio++;
            }
        }

        return dato;
    }

    // ✅ ahora usa lógica correcta sin tamano
    public boolean colaLlena() {
        return (fin == cola.length - 1 && inicio == 0) || (fin + 1 == inicio);
    }

    public boolean colaVacia() {
        return inicio == -1;
    }

    public int getTamano() {
        if (inicio == -1) {
            return 0;
        }

        if (fin >= inicio) {
            return fin - inicio + 1;
        } else {
            return (cola.length - inicio) + (fin + 1);
        }
    }

    @Override
    public String toString() {
        if (colaVacia()) return "";

        StringBuilder sb = new StringBuilder();
        int index = inicio;
        int count = getTamano();

        for (int i = 0; i < count; i++) {
            sb.append(cola[index]).append(" ");
            index = (index + 1) % cola.length;
        }

        return sb.toString();
    }

    public Object[] toArray() {
        int size = getTamano();
        Object[] result = new Object[size];

        int index = inicio;
        for (int i = 0; i < size; i++) {
            result[i] = cola[index];
            index = (index + 1) % cola.length;
        }

        return result;
    }
}