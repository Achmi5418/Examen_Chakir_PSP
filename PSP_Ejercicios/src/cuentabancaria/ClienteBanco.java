package cuentabancaria;

import java.util.concurrent.ThreadLocalRandom;

/*
  Tarea de un cliente del banco que realiza cinco operaciones aleatorias sobre una cuenta compartida.

  En cada operación elige al azar ingresar o retirar una cantidad entre 100 y 400 euros.
  Espera 200 ms entre operaciones.
 */
public class ClienteBanco implements Runnable {

    /* Número total de operaciones que realiza cada cliente */
    private static final int NUMERO_OPERACIONES = 5;

    /* Valor minimo de cada operación */
    private static final int CANTIDAD_MINIMA = 100;

    /* Valor maximo de cada operacion */
    private static final int CANTIDAD_MAXIMA = 400;

    /* Espera entre operaciones, en milisegundos */
    private static final long ESPERA_MS = 200;

    /* La cuenta compartida */
    private final CuentaBancaria cuenta;

    /* Se crea el cliente que opera en la cuenta */
    public ClienteBanco(CuentaBancaria cuenta) {
        this.cuenta = cuenta;
    }

    /* Realiza las cinco operaciones esperando entre medias */
    @Override
    public void run() {
        for (int operacion = 0; operacion < NUMERO_OPERACIONES; operacion++) {
            if (operacion > 0) {
                esperar();
            }
            realizarOperacionAleatoria();
        }
    }

    /* Elige y ejecuta una operacion al azar entre ingresar o retirar una cantidad entre 100 y 400 euros */
    private void realizarOperacionAleatoria() {
        double cantidad = ThreadLocalRandom.current().nextInt(CANTIDAD_MINIMA, CANTIDAD_MAXIMA + 1);
        boolean ingresar = ThreadLocalRandom.current().nextBoolean();

        if (ingresar) {
            cuenta.ingresar(cantidad);
        } else {
            cuenta.retirar(cantidad);
        }
    }

    /* Pausa el hilo el tiempo indicado entre operaciones */
    private void esperar() {
        try {
            Thread.sleep(ESPERA_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
