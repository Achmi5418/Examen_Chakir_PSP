package relevos;

import java.util.ArrayList;
import java.util.List;

/* Lanza la carrera de relevos con tres corredores que comparten un mismo (Testigo) */
public class Main {

    /* Corredores que hay */
    private static final int NUMERO_CORREDORES = 3;

    /*
      Crea los corredores, los empieza y espera a que todos terminen.

      @throws InterruptedException por si el hilo principal es interrumpido mientras espera.
     */
    public static void main(String[] args) throws InterruptedException {
        Testigo testigo = new Testigo();
        List<Thread> hilos = new ArrayList<>();

        for (int dorsal = 1; dorsal <= NUMERO_CORREDORES; dorsal++) {
            hilos.add(new Thread(new Corredor(dorsal, testigo)));
        }

        for (Thread hilo : hilos) {
            hilo.start();
        }

        for (Thread hilo : hilos) {
            hilo.join();
        }
    }
}
