package org.example;

import java.util.LinkedList;

public class ColaCadenas {
    private LinkedList<String> cola;

    public ColaCadenas() {
        cola = new LinkedList<>();
    }

    public void encolar(String valor) {
        cola.addLast(valor);
    }

    public String desencolar() {
        return cola.pollFirst();
    }

    public String peek() {
        return cola.peekFirst();
    }

    public boolean isEmpty() {
        return cola.isEmpty();
    }
}

