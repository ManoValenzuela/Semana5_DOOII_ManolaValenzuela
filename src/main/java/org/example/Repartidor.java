package org.example;

import java.util.Random;

public class Repartidor implements Runnable {
    private final String nombre;
    private final ZonaDeCarga zona;
    private final Random random = new Random();

    public Repartidor(String nombre, ZonaDeCarga zona) {
        this.nombre = nombre;
        this.zona = zona;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            Pedido p = zona.retirarPedido();
            if (p == null) return; // zona cerrada y sin pedidos (o interrupción)

            System.out.println("\n[Repartidor - " + nombre + "] Retirando pedido #" + p.getId() + "...");
            p.setEstado(EstadoPedido.EN_REPARTO);
            System.out.println("[Repartidor - " + nombre + "] Estado: " + p.getEstado());
            System.out.println("[Repartidor - " + nombre + "] Entregando pedido #" + p.getId() + "...");

            try {
                Thread.sleep(1000 + random.nextInt(2000)); // simula entrega
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            p.setEstado(EstadoPedido.ENTREGADO);
            System.out.println("[Repartidor - " + nombre + "] Estado: " + p.getEstado());
        }
    }
}