package org.example;

public class ColaCircularEnteros {
    private int[] datos;
    private int frente;
    private int fin;
    private int tamano;
    private int capacidad;

    public ColaCircularEnteros(int capacidad) {
        this.capacidad = capacidad;
        datos = new int[capacidad];
        frente = 0;
        fin = -1;
        tamano = 0;
    }

    public boolean encolar(int valor) {
        if (tamano == capacidad) return false; // Cola llena
        fin = (fin + 1) % capacidad;
        datos[fin] = valor;
        tamano++;
        return true;
    }

    public Integer desencolar() {
        if (tamano == 0) return null; // Cola vacía
        int valor = datos[frente];
        frente = (frente + 1) % capacidad;
        tamano--;
        return valor;
    }

    public Integer peek() {
        if (tamano == 0) return null;
        return datos[frente];
    }

    public boolean isEmpty() {
        return tamano == 0;
    }

    public boolean isFull() {
        return tamano == capacidad;
    }
}
