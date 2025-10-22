# Supermercado con `join()` usando hilos en Java

En este ejercicio tenemos 2 cajeros automáticos atendiendo a 4 clientes, aplicando **join()** para hacer que **cada cajero atienda a sus clientes uno a uno**, evitando así que puedan haber 2 o más clientes en un misma caja.

## Cómo funciona

* `Main` se crean las colas con 4 clientes para cada caja y **2 hilos** que representan a los cajeros autómaticos.
* Llama a `start()` en el `ATM` 1 y 2 para que su `run()` se ejecute **en paralelo**.
* Llama a `countDown()` para que **se ejecuten simultaneamente** y que ningun cajero tenga ventaja sobre el otro.
* Para **cada cajero**:
  * Se lanza el hilo que atiende al siguiente cliente con `start()`.
  * Se llama al **`join()`** sobre ese hilo antes de pasar al siguiente cliente, asegurando así un solo cliente por caja.
* Se muestra un breve resumen donde se muestra cual cajero termino primero y cual último usando `getDurationInNano()` para ordenarlos.

---

## Ejemplo de salida 

```
Los cajeros automáticos 1 y 2 ya están disponibles
-> El cajero automático 2 tiene 4 clientes en cola.
-> El cajero automático 1 tiene 4 clientes en cola.
--> El cajero automático 2 está libre, pasa el cliente Birham.
--> El cajero automático 1 está libre, pasa el cliente David.
>> El cliente Birham puso sus productos en la caja del cajero automático 2.
>> El cliente David puso sus productos en la caja del cajero automático 1.
>>> El cliente David paso 1/1 por el cajero automático 1.
>> El cliente David realizo el pago de su compra correctamente en el cajero automático 1.
--> El cajero automático 1 termino con el cliente David.
--> El cajero automático 1 está libre, pasa el cliente Ángel.
>> El cliente Ángel puso sus productos en la caja del cajero automático 1.
>>> El cliente Birham paso 1/4 por el cajero automático 2.
>>> El cliente Ángel paso 1/4 por el cajero automático 1.
>>> El cliente Birham paso 2/4 por el cajero automático 2.
>>> El cliente Ángel paso 2/4 por el cajero automático 1.
>>> El cliente Ángel paso 3/4 por el cajero automático 1.
>>> El cliente Birham paso 3/4 por el cajero automático 2.
>>> El cliente Ángel paso 4/4 por el cajero automático 1.
>> El cliente Ángel realizo el pago de su compra correctamente en el cajero automático 1.
--> El cajero automático 1 termino con el cliente Ángel.
--> El cajero automático 1 está libre, pasa el cliente Iván.
>> El cliente Iván puso sus productos en la caja del cajero automático 1.
>>> El cliente Birham paso 4/4 por el cajero automático 2.
>> El cliente Birham realizo el pago de su compra correctamente en el cajero automático 2.
--> El cajero automático 2 termino con el cliente Birham.
--> El cajero automático 2 está libre, pasa el cliente Adriano.
>> El cliente Adriano puso sus productos en la caja del cajero automático 2.
>>> El cliente Iván paso 1/3 por el cajero automático 1.
>>> El cliente Adriano paso 1/4 por el cajero automático 2.
>>> El cliente Iván paso 2/3 por el cajero automático 1.
>>> El cliente Adriano paso 2/4 por el cajero automático 2.
>>> El cliente Adriano paso 3/4 por el cajero automático 2.
>>> El cliente Iván paso 3/3 por el cajero automático 1.
>> El cliente Iván realizo el pago de su compra correctamente en el cajero automático 1.
--> El cajero automático 1 termino con el cliente Iván.
--> El cajero automático 1 está libre, pasa el cliente Agustín.
>> El cliente Agustín puso sus productos en la caja del cajero automático 1.
>>> El cliente Adriano paso 4/4 por el cajero automático 2.
>> El cliente Adriano realizo el pago de su compra correctamente en el cajero automático 2.
--> El cajero automático 2 termino con el cliente Adriano.
--> El cajero automático 2 está libre, pasa el cliente Diego.
>> El cliente Diego puso sus productos en la caja del cajero automático 2.
>>> El cliente Agustín paso 1/4 por el cajero automático 1.
>>> El cliente Diego paso 1/3 por el cajero automático 2.
>>> El cliente Agustín paso 2/4 por el cajero automático 1.
>>> El cliente Agustín paso 3/4 por el cajero automático 1.
>>> El cliente Diego paso 2/3 por el cajero automático 2.
>>> El cliente Agustín paso 4/4 por el cajero automático 1.
>> El cliente Agustín realizo el pago de su compra correctamente en el cajero automático 1.
--> El cajero automático 1 termino con el cliente Agustín.
-> El cajero automático 1 terminó con todos los clientes en 4300883844 nanosegundos.
>>> El cliente Diego paso 3/3 por el cajero automático 2.
>> El cliente Diego realizo el pago de su compra correctamente en el cajero automático 2.
--> El cajero automático 2 termino con el cliente Diego.
--> El cajero automático 2 está libre, pasa el cliente Daniel.
>> El cliente Daniel puso sus productos en la caja del cajero automático 2.
>>> El cliente Daniel paso 1/2 por el cajero automático 2.
>>> El cliente Daniel paso 2/2 por el cajero automático 2.
>> El cliente Daniel realizo el pago de su compra correctamente en el cajero automático 2.
--> El cajero automático 2 termino con el cliente Daniel.
-> El cajero automático 2 terminó con todos los clientes en 5096508651 nanosegundos.

##### RESUMEN #####
#1. El cajero automático 1 atendio a sus 4 clientes en 4300883844 nanosegundos.
#2. El cajero automático 2 atendio a sus 4 clientes en 5096508651 nanosegundos.
```
