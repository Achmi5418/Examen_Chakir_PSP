package cuentabancaria;

import java.util.ArrayList;
import java.util.List;

/*
    Gestion de una cuenta bancaria compartida
    Lanza cuatro clientes que operan a la vez sobre la misma cuenta y muestra el saldo final
 */
public class Main {

    /* Pongo un numero de clientes para la cuenta  */
    private static final int NUMERO_CLIENTES = 4;

    /*
      Se crea la cuenta, arrancan los clientes, esperan a que todos terminen y muestra el saldo final

      @param args no se usan argumentos.
      @throws InterruptedException por si el hilo principal es interrumpido mientras espera
     */
    public static void main(String[] args) throws InterruptedException {
        CuentaBancaria cuenta = new CuentaBancaria();
        List<Thread> hilos = new ArrayList<>();

        for (int numero = 1; numero <= NUMERO_CLIENTES; numero++) {
            hilos.add(new Thread(new ClienteBanco(cuenta), "Cliente-" + numero));
        }

        for (Thread hilo : hilos) {
            hilo.start();
        }

        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println("Operaciones finalizadas. Saldo final: " + cuenta.obtenerSaldoFormateado());
    }
}
