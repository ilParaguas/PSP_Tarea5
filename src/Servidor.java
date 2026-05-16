
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;

public class Servidor extends Thread {

    static final int puerto = 8066;
    private Socket skCliente;

    /**
     * Constructor vacío
     */
    public Servidor() {

    }

    /**
     * Constructor con parámetros
     *
     * @param skCliente Socket con el que se conecta el cliente
     */
    public Servidor(Socket skCliente) {
        this.skCliente = skCliente;
    }

    @Override
    public void run() {
        String peticion, html;
        try {
            // Procesar la petición del cliente según el protocolo HTTP.

            // Flujo de entrada
            InputStreamReader sr = new InputStreamReader(this.skCliente.getInputStream());
            BufferedReader br = new BufferedReader(sr);

            // Flujo de salida
            PrintWriter pw = new PrintWriter(this.skCliente.getOutputStream(), true);
            peticion = br.readLine();

            peticion = peticion.replaceAll(" ", "");

            // Sólo se atienden peticiones GET
            if (peticion.startsWith("GET")) {

                // Extrae la subcadena entre GET y HTTP/1.1
                peticion = peticion.substring(3, peticion.lastIndexOf("HTTP"));

                // Enviar la respuesta correspondiente.
                if (peticion.length() == 0 || peticion.equals("/")) {
                    html = Paginas.BIENVENIDA;
                    pw.println(Mensajes.OK);
                } else if (peticion.equals("/curiosidad")) {
                    html = Paginas.curiosidadAleatoria();
                    pw.println(Mensajes.OK);
                } else if (peticion.equals("/contacto")) {
                    html = Paginas.CONTACTO;
                    pw.println(Mensajes.OK);
                } else {
                    html = Paginas.ERROR_404;
                    pw.println(Mensajes.NOT_FOUND);
                }
                pw.println("Content-Length: " + (html.length()));
                pw.println("\n");
                pw.println(html);

                // Cerrar el socket del cliente
                this.skCliente.close();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void main(String[] args) {

        // Crear un objeto ServerSocket asociado al puerto 8066 (HTTP).
        try (ServerSocket skServidor = new ServerSocket(puerto)) {
            while (true) {

                // Esperar conexiones de clientes.
                Socket skCliente;
                skCliente = skServidor.accept();
                // Aceptar la conexión del cliente.
                new Servidor(skCliente).start();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
