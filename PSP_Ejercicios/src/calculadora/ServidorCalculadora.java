package calculadora;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Optional;

/*
  Escucha en el puerto 6000 y atiende a los clientes uno a uno. Cada petición es una línea
  con el formato (OPERACION NUM1 NUM2), donde OPERACION puede ser (SUMA),
  (RESTA), (MULT) o (DIV). La línea (FIN) termina la sesión del cliente
  con la respuesta (BYE).
 */
public class ServidorCalculadora {

    /* Puerto TCP  */
    public static final int PUERTO = 6000;

    /* Comando para termina la sesión  */
    private static final String FIN = "FIN";

    /* Respuesta enviada cuando termina su sesión */
    private static final String RESPUESTA_FIN = "BYE";

    /* Mensaje de error cuando es 0 */
    private static final String ERROR_DIVISION = "ERROR: División por cero";

    /* Mensaje de error cuando la petición no tiene tres partes */
    private static final String ERROR_FORMATO = "ERROR: formato no válido";

    /* Mensaje de error cuando algún número no es válido */
    private static final String ERROR_NUMERO = "ERROR: número no válido";

    /* Mensaje de error cuando la operación no está admitida */
    private static final String ERROR_OPERACION = "ERROR: operación no válida";

    /* Arranca el servidor y atiende clientes de forma indefinida */
    public static void main(String[] args) {
        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("[SERVIDOR] Calculadora escuchando en el puerto " + PUERTO);
            while (!servidor.isClosed()) {
                atenderSiguienteCliente(servidor);
            }
        } catch (IOException e) {
            System.err.println("[SERVIDOR] No se pudo abrir el puerto " + PUERTO + ": " + e.getMessage());
        }
    }

    /* Acepta un cliente y atiende su sesión. Un error con un cliente no detiene el servidor */
    private static void atenderSiguienteCliente(ServerSocket servidor) {
        try (Socket cliente = servidor.accept()) {
            System.out.println("[SERVIDOR] Cliente conectado desde " + cliente.getInetAddress().getHostAddress());
            atenderSesion(cliente);
            System.out.println("[SERVIDOR] Cliente desconectado.");
        } catch (IOException e) {
            System.err.println("[SERVIDOR] Error de E/S con el cliente: " + e.getMessage());
        }
    }

    /*
      Lee peticiones del cliente y envía una respuesta por cada una, hasta recibir FIN o el cierre de la conexión.

      @param cliente socket de servicio del cliente.
      @throws IOException si falla la lectura o la escritura en la conexión.
     */
    private static void atenderSesion(Socket cliente) throws IOException {
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(cliente.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(cliente.getOutputStream(), StandardCharsets.UTF_8), true)) {

            Optional<String> peticion = leerPeticion(in);
            while (peticion.isPresent() && !esFin(peticion.get())) {
                out.println(calcular(peticion.get()));
                peticion = leerPeticion(in);
            }

            if (peticion.isPresent()) {
                out.println(RESPUESTA_FIN);
            }
        }
    }

    /*
      Lee una línea de la conexión, sin espacios exteriores.

      @param in flujo de lectura del cliente.
      @return línea recibida, o vacío si el cliente ha cerrado la conexión.
      @throws IOException si falla la lectura.
     */
    private static Optional<String> leerPeticion(BufferedReader in) throws IOException {
        return Optional.ofNullable(in.readLine()).map(String::trim);
    }

    /*
      Indica si la petición es el comando de fin de sesión.

      @param peticion línea recibida del cliente.
      @return {@code true} si la petición es FIN, sin distinguir mayúsculas.
     */
    private static boolean esFin(String peticion) {
        return peticion.equalsIgnoreCase(FIN);
    }

    /*
      Calcula el resultado de una petición con formato {@code OPERACION NUM1 NUM2}.

      @param peticion línea recibida del cliente.
      @return resultado de la operación, o un mensaje de error.
     */
    private static String calcular(String peticion) {
        String[] partes = peticion.split("\\s+");
        String respuesta;

        if (partes.length == 3) {
            respuesta = calcularOperacion(partes[0].toUpperCase(Locale.ROOT), partes[1], partes[2]);
        } else {
            respuesta = ERROR_FORMATO;
        }

        return respuesta;
    }

    /*
      Convierte los textos en números y ejecuta la operación indicada.

      @param operacion nombre de la operación.
      @param texto1 primer número
      @param texto2 segundo número.
      @return resultado de la operación, o un mensaje de error.
     */
    private static String calcularOperacion(String operacion, String texto1, String texto2) {
        String resultado;

        try {
            double num1 = Double.parseDouble(texto1);
            double num2 = Double.parseDouble(texto2);
            resultado = resolver(operacion, num1, num2);
        } catch (NumberFormatException e) {
            resultado = ERROR_NUMERO;
        }

        return resultado;
    }

    /* Resuelve la operación con dos números ya convertidos */
    private static String resolver(String operacion, double num1, double num2) {
        return switch (operacion) {
            case "SUMA" -> String.valueOf(num1 + num2);
            case "RESTA" -> String.valueOf(num1 - num2);
            case "MULT" -> String.valueOf(num1 * num2);
            case "DIV" -> dividir(num1, num2);
            default -> ERROR_OPERACION;
        };
    }

    /* Divide dos números comprobando antes que el divisor no sea cero */
    private static String dividir(double dividendo, double divisor) {
        boolean divisorCero = divisor == 0;
        String resultado;

        if (divisorCero) {
            resultado = ERROR_DIVISION;
        } else {
            resultado = String.valueOf(dividendo / divisor);
        }

        return resultado;
    }
}
