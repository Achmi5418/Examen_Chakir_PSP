package relevos;

/*
  Corredor de la carrera de relevos.

  Espera su turno con {@code wait()}, corre durante un segundo
  y al terminar, avanza el turno y avisa a los demás corredores>
 */
public class Corredor implements Runnable {

    /* Es Tiempo que tarda el corredor en recorrer su tramo en ms */
    private static final long DURACION_TRAMO_MS = 1000;

    /* El dorsal del corredor que tengo en Testigo (1, 2 o 3) */
    private final Integer dorsal;

    /* Testigo compartido con el resto de corredores */
    private final Testigo testigo;

    /*
      Crea un corredor con su dorsal y el testigo compartido

      @param dorsal es el del corredor
      @param testigo es el compartido por la carrera
     */
    public Corredor(Integer dorsal, Testigo testigo) {
        this.dorsal = dorsal;
        this.testigo = testigo;
    }

    /* Ejecuta el tramo del corredor: espera su turno, corre y entrega el testigo */
    @Override
    public void run() {
        try {
            esperarTurno();
            correr();
            entregarTestigo();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /*
      Espera mientras el turno del testigo no coincida con su dorsal.
      @throws InterruptedException si el hilo es interrumpido mientras espera.
     */
    private void esperarTurno() throws InterruptedException {
        synchronized (testigo) {
            while (testigo.getTurno() != dorsal) {
                testigo.wait();
            }
        }
    }

    /*
      Muestra que el corredor está corriendo y espera el tiempo del tramo.
      @throws InterruptedException si el hilo es interrumpido mientras duerme.
     */
    private void correr() throws InterruptedException {
        System.out.println("Corredor " + dorsal + " corriendo...");
        Thread.sleep(DURACION_TRAMO_MS);
    }

    /* Avanza el turno del testigo y despierta a los demás corredores */

    private void entregarTestigo() {
        System.out.println("Corredor " + dorsal + " entrega el testigo.");
        synchronized (testigo) {
            testigo.avanzarTurno();
            testigo.notifyAll();
        }
    }
}
