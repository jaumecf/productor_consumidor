package org.example;

class Consumidor extends Thread {
    private final Buffer buffer;
    private int id;

    public Consumidor(Buffer b, int id) { this.buffer = b; this.id = id;}

    public void run() {
        for (int i = 1; i <= 10; i++) {
            try {
                buffer.llegir(id);
                Thread.sleep(400);
            } catch (InterruptedException e) {}
        }
    }
}