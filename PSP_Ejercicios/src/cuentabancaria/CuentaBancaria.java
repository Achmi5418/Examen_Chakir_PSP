package cuentabancaria;

import java.util.Locale;

/*
  Cuenta bancaria compartida por varios clientes que operan en hilos distintos

  Los métodos que cambian el saldo son {@code synchronized} para que cada operación se complete de forma indivisible
  Un retiro nunca deja el saldo por debajo de cero
 */
public class CuentaBancaria {

    /* Saldo con el que se crea la cuenta */
    private static final double SALDO_INICIAL = 1000.0;

    /* Locale español, para mostrar las cantidades con coma decimal */
    private static final Locale LOCALE_ESPANOL = Locale.of("es", "ES");

    /* Saldo actual de la cuenta, en euros */
    private Double saldo;

    /* Crea una cuenta con el saldo inicial de 1.000 € */
    public CuentaBancaria() {
        this.saldo = SALDO_INICIAL;
    }

    /* Ingresa una cantidad en la cuenta y muestra el saldo resultante. */

    public synchronized void ingresar(double cantidad) {
        saldo = saldo + cantidad;
        mostrarOperacion("ingresa", cantidad);
    }

    /*
      Retira una cantidad de la cuenta si hay saldo suficiente
      Si el saldo no alcanza, no se modifica la cuenta y se muestra un mensaje de error

      @param cantidad cantidad a retirar, en euros
      @return {@code true} si la retirada se realizó, {@code false} si el saldo era insuficiente
     */
    public synchronized boolean retirar(double cantidad) {
        boolean saldoSuficiente = saldo >= cantidad;

        if (saldoSuficiente) {
            saldo = saldo - cantidad;
            mostrarOperacion("retira", cantidad);
        } else {
            mostrarSaldoInsuficiente(cantidad);
        }

        return saldoSuficiente;
    }

    /*
      Devuelve el saldo actual formateado con dos decimales y el símbolo del euro

      @return saldo actual, por ejemplo {@code 793,00 €}
     */
    public synchronized String obtenerSaldoFormateado() {
        return formatearEuros(saldo);
    }

    /*
      Muestra una operación realizada por el hilo actual y el saldo resultante

      @param accion texto de la operación, {@code ingresa} o {@code retira}
      @param cantidad cantidad de la operación, en euros.
     */
    private void mostrarOperacion(String accion, double cantidad) {
        System.out.println(Thread.currentThread().getName() + " " + accion + " "
                + formatearEuros(cantidad) + " | Saldo actual: " + formatearEuros(saldo));
    }

    /*
      Muestra el mensaje de saldo insuficiente para el hilo actual

      @param cantidad cantidad que se intentaba retirar, en euros
     */
    private void mostrarSaldoInsuficiente(double cantidad) {
        System.out.println("Saldo insuficiente para " + Thread.currentThread().getName()
                + " (intento de retirar " + formatearEuros(cantidad) + ")");
    }

    /* Formatea una cantidad como euros con dos decimales */
    private static String formatearEuros(double cantidad) {
        return String.format(LOCALE_ESPANOL, "%.2f €", cantidad);
    }
}
