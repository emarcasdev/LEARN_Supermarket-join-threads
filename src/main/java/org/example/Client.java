package org.example;

import java.util.*;

public class Client extends Thread {
    // Nombre del cliente
    private final String name;
    // Nombre del cajero automático que atiende al cliente
    private String ATM;
    // Creamos un generador aleatorio para la cantidad de productos y las pausas
    private Random random = new Random();

    // Constructor para crear el cliente
    public Client(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(">> El cliente " + name + " puso sus productos en la caja del cajero automático " + ATM + ".");

        // El cliente puede comprar 1 o 5 productos
        final int products = random.nextInt(5) + 1;

        // El cliente pasa los productos uno a uno por el cajero
        for (int i = 0; i < products; i++) {
            try {
                // Pausa aleatoria porque no todos los productos se pasan igual de rapido
                Thread.sleep(200 + random.nextInt(301));
                System.out.println(">>> El cliente " + name + " paso " + (i + 1) + "/" + products + " por el cajero automático " + ATM + ".");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println(">> El cliente " + name + " realizo el pago de su compra correctamente en el cajero automático " + ATM + ".");
    }

    // Asignar el nombre del cajero automático que atiende al cliente
    public void setNameATM(String ATM) {
        this.ATM = ATM;
    }

    // Obtener el nombre del cliente
    public String getNameClient() {
        return name;
    }
}
