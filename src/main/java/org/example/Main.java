package org.example;

import java.util.LinkedList;
import java.util.Queue;

class Buffer {
    private final Queue<Integer> cua = new LinkedList<>();
    private final int CAPACITAT = 5;

    public synchronized void afegir(int valor) throws InterruptedException {
        if (cua.size() == CAPACITAT) {
            System.out.println("Productor en espera");
            wait();
        }
        // Es pot modificar la part del productor com es vulgui
        // Per exemple afegint de cop 5 elements o bé afegint d'un en un.
        // També es podria utilitzar més d'un productor
        for (int i = 0; i < CAPACITAT; i++) cua.add(valor);
        System.out.println("Productor ha afegit: " + valor);
        notifyAll();
    }

    public synchronized int llegir(int id) throws InterruptedException {
        if (cua.isEmpty()) {
            System.out.println("Consumidor "+ id +" en espera");
            wait();
        }
        int valor = cua.poll();
        System.out.println("Consumidor "+ id +" ha llegit: " + valor);
        notifyAll();
        return valor;
    }
}


public class Main {
    public static void main(String[] args) {
        Buffer b = new Buffer();
        Thread productor = new Productor(b);
        Thread consumidor_1 = new Consumidor(b,1);
        Thread consumidor_2 = new Consumidor(b,2);
        productor.start();
        consumidor_1.start();
        consumidor_2.start();
    }
}
