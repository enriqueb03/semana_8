package org.example;

import java.util.ArrayDeque;

public class PilaEnteros {
    private ArrayDeque<Integer> pila;

    public PilaEnteros() {
        pila = new ArrayDeque<>();
    }

    public void push(int valor) {
        pila.push(valor);
    }

    public int pop() {
        return pila.pop();
    }

    public int peek() {
        return pila.peek();
    }

    public boolean isEmpty() {
        return pila.isEmpty();
    }
}

