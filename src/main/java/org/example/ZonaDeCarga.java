package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class ZonaDeCarga {
    private final Queue<Pedido> pedidos = new LinkedList<>();
    private boolean cerrada = false;

    public synchronized void agregarPedido(Pedido p) {
        if (cerrada) {
            throw new IllegalStateException("ZonaDeCarga está cerrada. No se pueden agregar más pedidos.");
        }
        pedidos.add(p);
        System.out.println("Pedido #" + p.getId() + " agregado. Destino: " + p.getDireccionEntrega());
        notifyAll(); // despierta repartidores esperando
    }

    public synchronized void cerrar() {
        cerrada = true;
        notifyAll(); // despierta a los que estén esperando para que salgan
    }

    public synchronized Pedido retirarPedido() {
        while (pedidos.isEmpty() && !cerrada) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }
        // Si está cerrada y vacía, devuelve null para que el repartidor termine
        return pedidos.poll();
    }

    public synchronized boolean estaVacia() {
        return pedidos.isEmpty();
    }
}