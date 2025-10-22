package org.example;

import java.util.*;
import java.util.concurrent.CountDownLatch;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        // Evitar que un hilo empiece antes que otro
        CountDownLatch start = new CountDownLatch(1);

        // Creamos las colas de 4 clientes para cada cajero
        List<Client> fileOfATM1 = new ArrayList<>();
        fileOfATM1.add(new Client("David"));
        fileOfATM1.add(new Client("Ángel"));
        fileOfATM1.add(new Client("Iván"));
        fileOfATM1.add(new Client("Agustín"));

        List<Client> fileOfATM2 = new ArrayList<>();
        fileOfATM2.add(new Client("Birham"));
        fileOfATM2.add(new Client("Adriano"));
        fileOfATM2.add(new Client("Diego"));
        fileOfATM2.add(new Client("Daniel"));

        // Creamos los dos cajeros
        ATM ATM1 = new ATM("1", fileOfATM1, start);
        ATM ATM2 = new ATM("2", fileOfATM2, start);

        // Iniciamos los cajeros
        ATM1.start();
        ATM2.start();

        // Abrimos las cajeros al mismo tiempo (Para que no empiece uno antes que el otro)
        System.out.println("Los cajeros automáticos 1 y 2 ya están disponibles");
        start.countDown();

        // Esperamos a que terminen los dos cajeros
        ATM1.join();
        ATM2.join();

        // Mostaramos un resumen para ver que cajero termino antes
        List<ATM> ATMs = new ArrayList<>();
        ATMs.add(ATM1);
        ATMs.add(ATM2);
        ATMs.sort(Comparator.comparingLong(ATM::getDurationInNano));

        System.out.println("\n##### RESUMEN #####");
        for (int i = 0; i < ATMs.size(); i++) {
            System.out.println("#" + (i + 1) + ". El cajero automático " + ATMs.get(i).getNameATM() + " atendio a sus 4 clientes en " + ATMs.get(i).getDurationInNano() + " nanosegundos.");
        }
    }
}