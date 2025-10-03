package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.print("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }

        // Pila de enteros
        PilaEnteros pila = new PilaEnteros();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        System.out.println("Pila pop: " + pila.pop()); // 30
        System.out.println("Pila peek: " + pila.peek()); // 20

        // Cola de cadenas
        ColaCadenas colaCadenas = new ColaCadenas();
        colaCadenas.encolar("uno");
        colaCadenas.encolar("dos");
        colaCadenas.encolar("tres");
        System.out.println("ColaCadenas desencolar: " + colaCadenas.desencolar()); // uno
        System.out.println("ColaCadenas peek: " + colaCadenas.peek()); // dos

        // Cola circular de enteros
        ColaCircularEnteros colaCircular = new ColaCircularEnteros(3);
        colaCircular.encolar(100);
        colaCircular.encolar(200);
    }
}