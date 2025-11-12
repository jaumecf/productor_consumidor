package org.example;

class Productor extends Thread {
    private final Buffer buffer;

    public Productor(Buffer b) { this.buffer = b; }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            try {
                buffer.afegir(i);
                Thread.sleep(200);
            } catch (InterruptedException e) {}
        }
    }
}