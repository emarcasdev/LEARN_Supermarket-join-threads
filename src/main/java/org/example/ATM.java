package org.example;

import java.util.*;
import java.util.concurrent.CountDownLatch;

public class ATM extends Thread{
    // Nombre del cajero automático
    private final String name;
    // Lista de los clientes que están en la cola
    private final List<Client> lineOfClients;
    // Todos los hilos esperaran hasta el start.countDown()
    private final CountDownLatch start;

    // Momento en nanosegundos en que el cajero empieza a atender
    private long startInNano;
    // Momento en nanosegundos en que el cajero termina a atender
    private long finishInNano;

    // Constructor para crear el cajero automático
    public ATM(String name, List<Client> lineOfClients, CountDownLatch start) {
        this.name = name;
        this.lineOfClients = lineOfClients;
        this.start = start;
    }

    @Override
    public void run() {
        System.out.println("-> El cajero automático " + name + " tiene " + lineOfClients.size() + " clientes en cola.");

        try {
            // Asegurar que empiezan al mismo tiempo
            start.await();
            // Empieza a cronometrar cuando empieza el cajero
            startInNano = System.nanoTime();

            // El cajero automático atiende uno por uno
            for (int i = 0; i < lineOfClients.size(); i++) {
                Client client = lineOfClients.get(i);
                System.out.println("--> El cajero automático " + name + " está libre, pasa el cliente " + client.getNameClient() + ".");

                // Enviar el nombre del cajero usado al cliente
                client.setNameATM(name);

                // El cliente pasa al cajero y realiza la compra
                client.start();

                // Esperar a que el cliente termine para poder pasar al siguiente
                client.join();

                System.out.println("--> El cajero automático " + name + " termino con el cliente " + client.getNameClient() + ".");
            }

            // Termina de cronometrar cuando haya atendido a todos los clientes
            finishInNano = System.nanoTime();
            System.out.println("-> El cajero automático " + name + " terminó con todos los clientes en " + getDurationInNano() + " nanosegundos.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Obtener el nombre del cajero automático
    public String getNameATM() {
        return name;
    }

    // Calcular y obtener la duraración en nanosegundos desde que empezo hasta que termino
    public long getDurationInNano() {
        return finishInNano - startInNano;
    }
}
