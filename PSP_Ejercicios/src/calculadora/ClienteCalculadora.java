package calculadora;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.Scanner;

/* Lee operaciones del teclado con el formato (OPERACION NUM1 NUM2), las envía al
   servidor y muestra cada respuesta. El comando (FIN) termina la sesión.
 */
public class ClienteCalculadora {

    /* Host donde se ejecuta el servidor */
    private static final String HOST = "localhost";

    /* Puerto TCP donde escucha el servidor */
    private static final int PUERTO = ServidorCalculadora.PUERTO;

    /* Comando para termina */
    private static final String FIN = "FIN";

    /* Texto que se muestra cuando el servidor cierra la conexión */
    private static final String SERVIDOR_DESCONECTADO = "Servidor desconectado";

    /* Conecta con el servidor y envía las operaciones introducidas por teclado */

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PUERTO);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
             Scanner teclado = new Scanner(System.in, StandardCharsets.UTF_8)) {

            System.out.println("Conectado a la calculadora en " + HOST + ":" + PUERTO);
            mantenerSesion(teclado, in, out);
        } catch (UnknownHostException e) {
            System.err.println("Host desconocido: " + HOST);
        } catch (ConnectException e) {
            System.err.println("No se pudo conectar con el servidor en " + HOST + ":" + PUERTO);
        } catch (IOException e) {
            System.err.println("Error de comunicación: " + e.getMessage());
        }
    }

    /* Envía operaciones al servidor y muestra sus respuestas hasta enviar FIN o perder la conexión */
    private static void mantenerSesion(Scanner teclado, BufferedReader in, PrintWriter out) throws IOException {
        boolean sesionActiva = true;

        while (sesionActiva) {
            System.out.print("Operación (OPERACION NUM1 NUM2, o FIN para terminar): ");
            String operacion = teclado.nextLine().trim();
            out.println(operacion);

            Optional<String> respuesta = Optional.ofNullable(in.readLine());
            System.out.println("Resultado: " + respuesta.orElse(SERVIDOR_DESCONECTADO));

            sesionActiva = !esFin(operacion) && respuesta.isPresent();
        }
    }

    /* Indica si la línea introducida es el comando de fin de sesión */
    private static boolean esFin(String linea) {
        return linea.equalsIgnoreCase(FIN);
    }
}
